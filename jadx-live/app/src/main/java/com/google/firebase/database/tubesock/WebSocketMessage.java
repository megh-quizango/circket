package com.google.firebase.database.tubesock;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class WebSocketMessage {
    private byte[] byteMessage;
    private byte opcode = 1;
    private String stringMessage;

    public WebSocketMessage(byte[] bArr) {
        this.byteMessage = bArr;
    }

    public byte[] getBytes() {
        return this.byteMessage;
    }

    public String getText() {
        return this.stringMessage;
    }

    public boolean isBinary() {
        return this.opcode == 2;
    }

    public boolean isText() {
        return this.opcode == 1;
    }

    public WebSocketMessage(String str) {
        this.stringMessage = str;
    }
}
