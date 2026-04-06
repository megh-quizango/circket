package androidx.compose.ui.text.platform;

import androidx.compose.ui.graphics.Brush;
import okhttp3.internal.http2.Http2Connection;
import okhttp3.internal.ws.RealWebSocket;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class b implements s9.a {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f447j;
    public final /* synthetic */ long k;
    public final /* synthetic */ Object l;

    public /* synthetic */ b(Object obj, long j10, int i10) {
        this.f447j = i10;
        this.l = obj;
        this.k = j10;
    }

    @Override // s9.a
    public final Object invoke() {
        switch (this.f447j) {
            case 0:
                return AndroidTextPaint.setBrush_12SF9DM$lambda$1((Brush) this.l, this.k);
            case 1:
                return Long.valueOf(Http2Connection._init_$lambda$0((Http2Connection) this.l, this.k));
            default:
                return Long.valueOf(RealWebSocket.initReaderAndWriter$lambda$0$0((RealWebSocket) this.l, this.k));
        }
    }
}
