package c1;

import android.graphics.drawable.Drawable;
import f1.q;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public abstract class c implements h {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f951j;
    public final int k;
    public b1.d l;

    public c() {
        this(Integer.MIN_VALUE, Integer.MIN_VALUE);
    }

    @Override // c1.h
    public final void b(Drawable drawable) {
    }

    @Override // c1.h
    public final b1.d c() {
        return this.l;
    }

    @Override // c1.h
    public final void e(b1.h hVar) {
    }

    @Override // c1.h
    public final void f(b1.d dVar) {
        this.l = dVar;
    }

    @Override // c1.h
    public final void g(Drawable drawable) {
    }

    @Override // c1.h
    public final void h(b1.h hVar) throws Throwable {
        hVar.k(this.f951j, this.k);
    }

    @Override // y0.j
    public final void onDestroy() {
    }

    @Override // y0.j
    public final void onStart() {
    }

    @Override // y0.j
    public final void onStop() {
    }

    public c(int i10, int i11) {
        if (!q.i(i10, i11)) {
            throw new IllegalArgumentException(androidx.compose.foundation.b.r("Width and height must both be > 0 or Target#SIZE_ORIGINAL, but given width: ", i10, " and height: ", i11));
        }
        this.f951j = i10;
        this.k = i11;
    }
}
