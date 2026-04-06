package u;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class c implements b {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final List f3714j;
    public f0.a l = null;
    public float m = -1.0f;
    public f0.a k = a(0.0f);

    public c(List list) {
        this.f3714j = list;
    }

    public final f0.a a(float f) {
        List list = this.f3714j;
        f0.a aVar = (f0.a) list.get(list.size() - 1);
        if (f >= aVar.b()) {
            return aVar;
        }
        for (int size = list.size() - 2; size >= 1; size--) {
            f0.a aVar2 = (f0.a) list.get(size);
            if (this.k != aVar2 && f >= aVar2.b() && f < aVar2.a()) {
                return aVar2;
            }
        }
        return (f0.a) list.get(0);
    }

    @Override // u.b
    public final boolean b(float f) {
        f0.a aVar = this.l;
        f0.a aVar2 = this.k;
        if (aVar == aVar2 && this.m == f) {
            return true;
        }
        this.l = aVar2;
        this.m = f;
        return false;
    }

    @Override // u.b
    public final f0.a c() {
        return this.k;
    }

    @Override // u.b
    public final boolean d(float f) {
        f0.a aVar = this.k;
        if (f >= aVar.b() && f < aVar.a()) {
            return !this.k.c();
        }
        this.k = a(f);
        return true;
    }

    @Override // u.b
    public final float g() {
        return ((f0.a) this.f3714j.get(0)).b();
    }

    @Override // u.b
    public final float h() {
        return ((f0.a) this.f3714j.get(r0.size() - 1)).a();
    }

    @Override // u.b
    public final boolean isEmpty() {
        return false;
    }
}
