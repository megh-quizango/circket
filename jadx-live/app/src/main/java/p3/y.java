package p3;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class y extends AbstractSet {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f2870j;
    public final /* synthetic */ a0 k;

    public /* synthetic */ y(a0 a0Var, int i10) {
        this.f2870j = i10;
        this.k = a0Var;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        switch (this.f2870j) {
            case 0:
                this.k.clear();
                break;
            default:
                this.k.clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        switch (this.f2870j) {
            case 0:
                a0 a0Var = this.k;
                Map mapC = a0Var.c();
                if (mapC != null) {
                    return mapC.entrySet().contains(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    int iE = a0Var.e(entry.getKey());
                    if (iE != -1 && ea.f0.t(a0Var.k()[iE], entry.getValue())) {
                        return true;
                    }
                }
                return false;
            default:
                return this.k.containsKey(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        switch (this.f2870j) {
            case 0:
                a0 a0Var = this.k;
                Map mapC = a0Var.c();
                return mapC != null ? mapC.entrySet().iterator() : new x(a0Var, 1);
            default:
                a0 a0Var2 = this.k;
                Map mapC2 = a0Var2.c();
                return mapC2 != null ? mapC2.keySet().iterator() : new x(a0Var2, 0);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        switch (this.f2870j) {
            case 0:
                a0 a0Var = this.k;
                Map mapC = a0Var.c();
                if (mapC != null) {
                    return mapC.entrySet().remove(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    if (!a0Var.g()) {
                        int iD = a0Var.d();
                        Object key = entry.getKey();
                        Object value = entry.getValue();
                        Object obj2 = a0Var.f2823j;
                        Objects.requireNonNull(obj2);
                        int iO = v.o(key, value, iD, obj2, a0Var.i(), a0Var.j(), a0Var.k());
                        if (iO != -1) {
                            a0Var.f(iO, iD);
                            a0Var.o--;
                            a0Var.n += 32;
                            return true;
                        }
                    }
                }
                return false;
            default:
                a0 a0Var2 = this.k;
                Map mapC2 = a0Var2.c();
                return mapC2 != null ? mapC2.keySet().remove(obj) : a0Var2.h(obj) != a0.f2822s;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        switch (this.f2870j) {
        }
        return this.k.size();
    }
}
