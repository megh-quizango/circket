package okhttp3.internal.connection;

import java.net.Socket;
import kotlin.jvm.internal.s;
import okio.BufferedSink;
import okio.BufferedSource;
import okio.Okio;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class BufferedSocketKt {
    public static final BufferedSocket asBufferedSocket(Socket socket) {
        s.g(socket, "<this>");
        return asBufferedSocket(Okio.socket(socket));
    }

    public static final BufferedSocket asBufferedSocket(okio.Socket socket) {
        s.g(socket, "<this>");
        return new BufferedSocket(socket) { // from class: okhttp3.internal.connection.BufferedSocketKt.asBufferedSocket.1
            private final okio.Socket delegate;
            private final BufferedSink sink;
            private final BufferedSource source;

            {
                this.delegate = socket;
                this.source = Okio.buffer(socket.getSource());
                this.sink = Okio.buffer(socket.getSink());
            }

            @Override // okio.Socket
            public void cancel() {
                this.delegate.cancel();
            }

            @Override // okio.Socket
            public BufferedSink getSink() {
                return this.sink;
            }

            @Override // okio.Socket
            public BufferedSource getSource() {
                return this.source;
            }
        };
    }
}
