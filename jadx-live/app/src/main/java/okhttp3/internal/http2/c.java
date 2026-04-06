package okhttp3.internal.http2;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class c implements s9.a {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f2772j;
    public final /* synthetic */ Http2Connection k;
    public final /* synthetic */ int l;
    public final /* synthetic */ Object m;

    public /* synthetic */ c(Http2Connection http2Connection, int i10, Object obj, int i11) {
        this.f2772j = i11;
        this.k = http2Connection;
        this.l = i10;
        this.m = obj;
    }

    @Override // s9.a
    public final Object invoke() {
        switch (this.f2772j) {
            case 0:
                return Http2Connection.writeSynResetLater$lambda$0(this.k, this.l, (ErrorCode) this.m);
            case 1:
                return Http2Connection.pushResetLater$lambda$0(this.k, this.l, (ErrorCode) this.m);
            default:
                return Http2Connection.pushRequestLater$lambda$1(this.k, this.l, (List) this.m);
        }
    }
}
