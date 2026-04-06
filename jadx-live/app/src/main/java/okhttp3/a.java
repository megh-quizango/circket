package okhttp3;

import java.util.List;
import okhttp3.Handshake;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class a implements s9.a {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f2767j;
    public final /* synthetic */ List k;

    public /* synthetic */ a(List list, int i10) {
        this.f2767j = i10;
        this.k = list;
    }

    @Override // s9.a
    public final Object invoke() {
        switch (this.f2767j) {
            case 0:
                return Handshake.Companion.get$lambda$0(this.k);
            default:
                return Handshake.Companion.handshake$lambda$2(this.k);
        }
    }
}
