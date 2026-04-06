package p0;

import android.content.Context;
import android.net.Uri;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class x implements d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f2816a;

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class a implements e0 {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final Context f2817j;

        public a(Context context) {
            this.f2817j = context;
        }

        @Override // p0.e0
        public final d0 b(k0 k0Var) {
            return new x(this.f2817j);
        }
    }

    public x(Context context) {
        this.f2816a = context;
    }

    @Override // p0.d0
    public final boolean a(Object obj) {
        return com.bumptech.glide.d.X((Uri) obj);
    }

    @Override // p0.d0
    public final c0 b(Object obj, int i10, int i11, j0.j jVar) {
        Uri uri = (Uri) obj;
        return new c0(new e1.d(uri), new y(0, this.f2816a, uri));
    }
}
