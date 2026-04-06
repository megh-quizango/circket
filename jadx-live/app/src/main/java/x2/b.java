package x2;

import android.graphics.Typeface;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class b extends h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Typeface f3980a;
    public final a b;
    public boolean c;

    public b(a aVar, Typeface typeface) {
        this.f3980a = typeface;
        this.b = aVar;
    }

    @Override // x2.h
    public final void a(int i10) {
        if (this.c) {
            return;
        }
        this.b.a(this.f3980a);
    }

    @Override // x2.h
    public final void b(Typeface typeface, boolean z10) {
        if (this.c) {
            return;
        }
        this.b.a(typeface);
    }
}
