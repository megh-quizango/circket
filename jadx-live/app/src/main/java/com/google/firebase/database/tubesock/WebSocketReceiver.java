package com.google.firebase.database.tubesock;

import com.google.firebase.database.tubesock.MessageBuilderFactory;
import java.io.DataInputStream;
import java.io.IOException;
import java.net.SocketTimeoutException;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
class WebSocketReceiver {
    private MessageBuilderFactory.Builder pendingBuilder;
    private WebSocket websocket;
    private DataInputStream input = null;
    private WebSocketEventHandler eventHandler = null;
    private byte[] inputHeader = new byte[112];
    private volatile boolean stop = false;

    public WebSocketReceiver(WebSocket webSocket) {
        this.websocket = null;
        this.websocket = webSocket;
    }

    private void appendBytes(boolean z10, byte b, byte[] bArr) {
        if (b == 9) {
            if (!z10) {
                throw new WebSocketException("PING must not fragment across frames");
            }
            handlePing(bArr);
            return;
        }
        MessageBuilderFactory.Builder builder = this.pendingBuilder;
        if (builder != null && b != 0) {
            throw new WebSocketException("Failed to continue outstanding frame");
        }
        if (builder == null && b == 0) {
            throw new WebSocketException("Received continuing frame, but there's nothing to continue");
        }
        if (builder == null) {
            this.pendingBuilder = MessageBuilderFactory.builder(b);
        }
        if (!this.pendingBuilder.appendBytes(bArr)) {
            throw new WebSocketException("Failed to decode frame");
        }
        if (z10) {
            WebSocketMessage message = this.pendingBuilder.toMessage();
            this.pendingBuilder = null;
            if (message == null) {
                throw new WebSocketException("Failed to decode whole message");
            }
            this.eventHandler.onMessage(message);
        }
    }

    private void handleError(WebSocketException webSocketException) {
        stopit();
        this.websocket.handleReceiverError(webSocketException);
    }

    private void handlePing(byte[] bArr) {
        if (bArr.length > 125) {
            throw new WebSocketException("PING frame too long");
        }
        this.websocket.pong(bArr);
    }

    private long parseLong(byte[] bArr, int i10) {
        return (((long) bArr[i10]) << 56) + (((long) (bArr[i10 + 1] & 255)) << 48) + (((long) (bArr[i10 + 2] & 255)) << 40) + (((long) (bArr[i10 + 3] & 255)) << 32) + (((long) (bArr[i10 + 4] & 255)) << 24) + ((long) ((bArr[i10 + 5] & 255) << 16)) + ((long) ((bArr[i10 + 6] & 255) << 8)) + ((long) (bArr[i10 + 7] & 255));
    }

    private int read(byte[] bArr, int i10, int i11) throws IOException {
        this.input.readFully(bArr, i10, i11);
        return i11;
    }

    public boolean isRunning() {
        return !this.stop;
    }

    public void run() {
        int i10;
        byte[] bArr;
        byte b;
        boolean z10;
        long j10;
        this.eventHandler = this.websocket.getEventHandler();
        while (!this.stop) {
            try {
                i10 = read(this.inputHeader, 0, 1);
                bArr = this.inputHeader;
                b = bArr[0];
                z10 = (b & 128) != 0;
            } catch (WebSocketException e) {
                handleError(e);
            } catch (SocketTimeoutException unused) {
            } catch (IOException e10) {
                handleError(new WebSocketException("IO Error", e10));
            }
            if ((b & 112) != 0) {
                throw new WebSocketException("Invalid frame received");
            }
            byte b5 = (byte) (b & 15);
            int i11 = i10 + read(bArr, i10, 1);
            byte[] bArr2 = this.inputHeader;
            byte b10 = bArr2[1];
            if (b10 < 126) {
                j10 = b10;
            } else if (b10 == 126) {
                read(bArr2, i11, 2);
                byte[] bArr3 = this.inputHeader;
                j10 = (((long) (bArr3[2] & 255)) << 8) | ((long) (bArr3[3] & 255));
            } else {
                j10 = b10 == 127 ? parseLong(this.inputHeader, (i11 + read(bArr2, i11, 8)) - 8) : 0L;
            }
            int i12 = (int) j10;
            byte[] bArr4 = new byte[i12];
            read(bArr4, 0, i12);
            if (b5 == 8) {
                this.websocket.onCloseOpReceived();
            } else if (b5 != 10) {
                if (b5 != 1 && b5 != 2 && b5 != 9 && b5 != 0) {
                    throw new WebSocketException("Unsupported opcode: " + ((int) b5));
                }
                appendBytes(z10, b5, bArr4);
            }
        }
    }

    public void setInput(DataInputStream dataInputStream) {
        this.input = dataInputStream;
    }

    public void stopit() {
        this.stop = true;
    }
}
