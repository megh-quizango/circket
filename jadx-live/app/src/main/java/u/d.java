package u;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class d implements b {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final f0.a f3715j;
    public float k = -1.0f;

    public d(List list) {
        this.f3715j = (f0.a) list.get(0);
    }

    @Override // u.b
    public final boolean b(float f) {
        if (this.k == f) {
            return true;
        }
        this.k = f;
        return false;
    }

    @Override // u.b
    public final f0.a c() {
        return this.f3715j;
    }

    @Override // u.b
    public final boolean d(float f) {
        return !this.f3715j.c();
    }

    @Override // u.b
    public final float g() {
        return this.f3715j.b();
    }

    @Override // u.b
    public final float h() {
        return this.f3715j.a();
    }

    @Override // u.b
    public final boolean isEmpty() {
        return false;
    }
}
