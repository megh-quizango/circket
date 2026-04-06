package f0;

import androidx.annotation.Nullable;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f1979a;
    public final Object b;

    public c() {
        this.f1979a = new b();
        this.b = null;
    }

    public Object a(b bVar) {
        return this.b;
    }

    public final Object b(float f, float f8, Object obj, Object obj2, float f10, float f11, float f12) {
        b bVar = this.f1979a;
        bVar.f1978a = f;
        bVar.b = f8;
        bVar.c = obj;
        bVar.d = obj2;
        bVar.e = f10;
        bVar.f = f11;
        bVar.g = f12;
        return a(bVar);
    }

    public c(@Nullable Object obj) {
        this.f1979a = new b();
        this.b = obj;
    }
}
