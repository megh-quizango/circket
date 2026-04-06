package q0;

import android.content.Context;
import android.net.Uri;
import java.io.File;
import p0.d0;
import p0.e0;
import p0.k0;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public abstract class d implements e0 {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Context f2907j;
    public final Class k;

    public d(Context context, Class cls) {
        this.f2907j = context;
        this.k = cls;
    }

    @Override // p0.e0
    public final d0 b(k0 k0Var) {
        Class cls = this.k;
        return new h(this.f2907j, k0Var.b(File.class, cls), k0Var.b(Uri.class, cls), cls);
    }
}
