package com.google.firebase.database.tubesock;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.channels.Channels;
import java.nio.channels.WritableByteChannel;
import java.util.Random;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import okhttp3.internal.ws.WebSocketProtocol;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
class WebSocketWriter {
    private WritableByteChannel channel;
    private BlockingQueue<ByteBuffer> pendingBuffers;
    private WebSocket websocket;
    private final Random random = new Random();
    private volatile boolean stop = false;
    private boolean closeSent = false;
    private final Thread innerThread = WebSocket.getThreadFactory().newThread(new Runnable() { // from class: com.google.firebase.database.tubesock.WebSocketWriter.1
        @Override // java.lang.Runnable
        public void run() {
            WebSocketWriter.this.runWriter();
        }
    });

    public WebSocketWriter(WebSocket webSocket, String str, int i10) {
        WebSocket.getIntializer().setName(getInnerThread(), str + "Writer-" + i10);
        this.websocket = webSocket;
        this.pendingBuffers = new LinkedBlockingQueue();
    }

    private ByteBuffer frameInBuffer(byte b, boolean z10, byte[] bArr) throws IOException {
        int i10 = z10 ? 6 : 2;
        int length = bArr.length;
        int i11 = WebSocketProtocol.PAYLOAD_SHORT;
        if (length >= 126) {
            i10 = length <= 65535 ? i10 + 2 : i10 + 8;
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(bArr.length + i10);
        byteBufferAllocate.put((byte) (b | (-128)));
        if (length < 126) {
            if (z10) {
                length |= 128;
            }
            byteBufferAllocate.put((byte) length);
        } else if (length <= 65535) {
            if (z10) {
                i11 = 254;
            }
            byteBufferAllocate.put((byte) i11);
            byteBufferAllocate.putShort((short) length);
        } else {
            byteBufferAllocate.put((byte) (z10 ? 255 : 127));
            byteBufferAllocate.putInt(0);
            byteBufferAllocate.putInt(length);
        }
        if (z10) {
            byte[] bArrGenerateMask = generateMask();
            byteBufferAllocate.put(bArrGenerateMask);
            for (int i12 = 0; i12 < bArr.length; i12++) {
                byteBufferAllocate.put((byte) (bArr[i12] ^ bArrGenerateMask[i12 % 4]));
            }
        }
        byteBufferAllocate.flip();
        return byteBufferAllocate;
    }

    private byte[] generateMask() {
        byte[] bArr = new byte[4];
        this.random.nextBytes(bArr);
        return bArr;
    }

    private void handleError(WebSocketException webSocketException) {
        this.websocket.handleReceiverError(webSocketException);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void runWriter() {
        while (!this.stop && !Thread.interrupted()) {
            try {
                writeMessage();
            } catch (IOException e) {
                handleError(new WebSocketException("IO Exception", e));
                return;
            } catch (InterruptedException unused) {
                return;
            }
        }
        for (int i10 = 0; i10 < this.pendingBuffers.size(); i10++) {
            writeMessage();
        }
    }

    private void writeMessage() throws InterruptedException, IOException {
        this.channel.write(this.pendingBuffers.take());
    }

    public Thread getInnerThread() {
        return this.innerThread;
    }

    public synchronized void send(byte b, boolean z10, byte[] bArr) throws IOException {
        try {
            ByteBuffer byteBufferFrameInBuffer = frameInBuffer(b, z10, bArr);
            if (this.stop && (this.closeSent || b != 8)) {
                throw new WebSocketException("Shouldn't be sending");
            }
            if (b == 8) {
                this.closeSent = true;
            }
            this.pendingBuffers.add(byteBufferFrameInBuffer);
        } catch (Throwable th) {
            throw th;
        }
    }

    public void setOutput(OutputStream outputStream) {
        this.channel = Channels.newChannel(outputStream);
    }

    public void stopIt() {
        this.stop = true;
    }
}
