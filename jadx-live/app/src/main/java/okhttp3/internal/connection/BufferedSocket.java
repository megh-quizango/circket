package okhttp3.internal.connection;

import okio.BufferedSink;
import okio.BufferedSource;
import okio.Socket;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public interface BufferedSocket extends Socket {
    @Override // okio.Socket
    BufferedSink getSink();

    @Override // okio.Socket
    BufferedSource getSource();
}
