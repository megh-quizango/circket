package x0;

import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import j0.j;
import l0.i0;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class c implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final m0.d f3975a;
    public final e b;
    public final e c;

    public c(@NonNull m0.d dVar, @NonNull e eVar, @NonNull e eVar2) {
        this.f3975a = dVar;
        this.b = eVar;
        this.c = eVar2;
    }

    @Override // x0.e
    public final i0 a(i0 i0Var, j jVar) {
        Drawable drawable = (Drawable) i0Var.get();
        if (drawable instanceof BitmapDrawable) {
            return this.b.a(s0.f.b(((BitmapDrawable) drawable).getBitmap(), this.f3975a), jVar);
        }
        if (drawable instanceof w0.c) {
            return this.c.a(i0Var, jVar);
        }
        return null;
    }
}
