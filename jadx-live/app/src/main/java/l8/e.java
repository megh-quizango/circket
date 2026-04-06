package l8;

import ea.f0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import m8.i;
import v8.p;
import x8.h;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class e implements i8.b, b {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public LinkedList f2562j;
    public volatile boolean k;

    public e() {
    }

    @Override // l8.b
    public final boolean a(i8.b bVar) {
        if (!this.k) {
            synchronized (this) {
                try {
                    if (!this.k) {
                        LinkedList linkedList = this.f2562j;
                        if (linkedList == null) {
                            linkedList = new LinkedList();
                            this.f2562j = linkedList;
                        }
                        linkedList.add(bVar);
                        return true;
                    }
                } finally {
                }
            }
        }
        bVar.dispose();
        return false;
    }

    @Override // l8.b
    public final boolean b(i8.b bVar) {
        if (!c(bVar)) {
            return false;
        }
        ((p) bVar).dispose();
        return true;
    }

    @Override // l8.b
    public final boolean c(i8.b bVar) {
        if (this.k) {
            return false;
        }
        synchronized (this) {
            try {
                if (this.k) {
                    return false;
                }
                LinkedList linkedList = this.f2562j;
                if (linkedList != null && linkedList.remove(bVar)) {
                    return true;
                }
                return false;
            } finally {
            }
        }
    }

    @Override // i8.b
    public final void dispose() {
        if (this.k) {
            return;
        }
        synchronized (this) {
            try {
                if (this.k) {
                    return;
                }
                this.k = true;
                LinkedList linkedList = this.f2562j;
                ArrayList arrayList = null;
                this.f2562j = null;
                if (linkedList == null) {
                    return;
                }
                Iterator it = linkedList.iterator();
                while (it.hasNext()) {
                    try {
                        ((i8.b) it.next()).dispose();
                    } catch (Throwable th) {
                        f0.b0(th);
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                        }
                        arrayList.add(th);
                    }
                }
                if (arrayList != null) {
                    if (arrayList.size() != 1) {
                        throw new j8.b(arrayList);
                    }
                    throw h.d((Throwable) arrayList.get(0));
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public e(i8.b... bVarArr) {
        i.b(bVarArr, "resources is null");
        this.f2562j = new LinkedList();
        for (i8.b bVar : bVarArr) {
            i.b(bVar, "Disposable item is null");
            this.f2562j.add(bVar);
        }
    }

    public e(Iterable<? extends i8.b> iterable) {
        i.b(iterable, "resources is null");
        this.f2562j = new LinkedList();
        for (i8.b bVar : iterable) {
            i.b(bVar, "Disposable item is null");
            this.f2562j.add(bVar);
        }
    }
}
