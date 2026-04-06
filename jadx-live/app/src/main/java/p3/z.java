package p3;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class z extends p {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Object f2873j;
    public int k;
    public final /* synthetic */ a0 l;

    public z(a0 a0Var, int i10) {
        this.l = a0Var;
        Object obj = a0.f2822s;
        this.f2873j = a0Var.j()[i10];
        this.k = i10;
    }

    public final void a() {
        int i10 = this.k;
        Object obj = this.f2873j;
        a0 a0Var = this.l;
        if (i10 != -1 && i10 < a0Var.size()) {
            if (ea.f0.t(obj, a0Var.j()[this.k])) {
                return;
            }
        }
        Object obj2 = a0.f2822s;
        this.k = a0Var.e(obj);
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f2873j;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        a0 a0Var = this.l;
        Map mapC = a0Var.c();
        if (mapC != null) {
            return mapC.get(this.f2873j);
        }
        a();
        int i10 = this.k;
        if (i10 == -1) {
            return null;
        }
        return a0Var.k()[i10];
    }

    @Override // p3.p, java.util.Map.Entry
    public final Object setValue(Object obj) {
        a0 a0Var = this.l;
        Map mapC = a0Var.c();
        Object obj2 = this.f2873j;
        if (mapC != null) {
            return mapC.put(obj2, obj);
        }
        a();
        int i10 = this.k;
        if (i10 == -1) {
            a0Var.put(obj2, obj);
            return null;
        }
        Object obj3 = a0Var.k()[i10];
        a0Var.k()[this.k] = obj;
        return obj3;
    }
}
