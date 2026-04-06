package okhttp3;

import kotlin.jvm.internal.s;
import okio.ByteString;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public abstract class WebSocketListener {
    public void onClosed(WebSocket webSocket, int i10, String reason) {
        s.g(webSocket, "webSocket");
        s.g(reason, "reason");
    }

    public void onClosing(WebSocket webSocket, int i10, String reason) {
        s.g(webSocket, "webSocket");
        s.g(reason, "reason");
    }

    public void onFailure(WebSocket webSocket, Throwable t2, Response response) {
        s.g(webSocket, "webSocket");
        s.g(t2, "t");
    }

    public void onMessage(WebSocket webSocket, String text) {
        s.g(webSocket, "webSocket");
        s.g(text, "text");
    }

    public void onOpen(WebSocket webSocket, Response response) {
        s.g(webSocket, "webSocket");
        s.g(response, "response");
    }

    public void onMessage(WebSocket webSocket, ByteString bytes) {
        s.g(webSocket, "webSocket");
        s.g(bytes, "bytes");
    }
}
