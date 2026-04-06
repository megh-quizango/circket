package q0;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import j0.j;
import p0.c0;
import p0.d0;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class h implements d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f2913a;
    public final d0 b;
    public final d0 c;
    public final Class d;

    public h(Context context, d0 d0Var, d0 d0Var2, Class cls) {
        this.f2913a = context.getApplicationContext();
        this.b = d0Var;
        this.c = d0Var2;
        this.d = cls;
    }

    @Override // p0.d0
    public final boolean a(Object obj) {
        return Build.VERSION.SDK_INT >= 29 && com.bumptech.glide.d.X((Uri) obj);
    }

    @Override // p0.d0
    public final c0 b(Object obj, int i10, int i11, j jVar) {
        Uri uri = (Uri) obj;
        return new c0(new e1.d(uri), new g(this.f2913a, this.b, this.c, uri, i10, i11, jVar, this.d));
    }
}
