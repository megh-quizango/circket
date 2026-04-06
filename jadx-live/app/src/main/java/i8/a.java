package i8;

import ea.f0;
import java.util.ArrayList;
import m8.i;
import x8.h;
import x8.m;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class a implements b, l8.b {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public m f2334j;
    public volatile boolean k;

    public a() {
    }

    @Override // l8.b
    public final boolean a(b bVar) {
        if (!this.k) {
            synchronized (this) {
                try {
                    if (!this.k) {
                        m mVar = this.f2334j;
                        if (mVar == null) {
                            mVar = new m();
                            this.f2334j = mVar;
                        }
                        mVar.a(bVar);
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
    public final boolean b(b bVar) {
        if (!c(bVar)) {
            return false;
        }
        bVar.dispose();
        return true;
    }

    @Override // l8.b
    public final boolean c(b bVar) {
        Object obj;
        i.b(bVar, "disposables is null");
        if (this.k) {
            return false;
        }
        synchronized (this) {
            try {
                if (this.k) {
                    return false;
                }
                m mVar = this.f2334j;
                if (mVar != null) {
                    Object[] objArr = mVar.e;
                    int i10 = mVar.b;
                    int iHashCode = bVar.hashCode() * (-1640531527);
                    int i11 = (iHashCode ^ (iHashCode >>> 16)) & i10;
                    Object obj2 = objArr[i11];
                    if (obj2 != null) {
                        if (obj2.equals(bVar)) {
                            mVar.b(i11, i10, objArr);
                        } else {
                            do {
                                i11 = (i11 + 1) & i10;
                                obj = objArr[i11];
                                if (obj == null) {
                                }
                            } while (!obj.equals(bVar));
                            mVar.b(i11, i10, objArr);
                        }
                        return true;
                    }
                }
                return false;
            } finally {
            }
        }
    }

    public final int d() {
        if (this.k) {
            return 0;
        }
        synchronized (this) {
            try {
                if (this.k) {
                    return 0;
                }
                m mVar = this.f2334j;
                return mVar != null ? mVar.c : 0;
            } catch (Throwable th) {
                throw th;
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
                m mVar = this.f2334j;
                ArrayList arrayList = null;
                this.f2334j = null;
                if (mVar == null) {
                    return;
                }
                for (Object obj : mVar.e) {
                    if (obj instanceof b) {
                        try {
                            ((b) obj).dispose();
                        } catch (Throwable th) {
                            f0.b0(th);
                            if (arrayList == null) {
                                arrayList = new ArrayList();
                            }
                            arrayList.add(th);
                        }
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

    public a(b... bVarArr) {
        i.b(bVarArr, "disposables is null");
        this.f2334j = new m(bVarArr.length + 1);
        for (b bVar : bVarArr) {
            i.b(bVar, "A Disposable in the disposables array is null");
            this.f2334j.a(bVar);
        }
    }

    public a(Iterable<? extends b> iterable) {
        i.b(iterable, "disposables is null");
        this.f2334j = new m();
        for (b bVar : iterable) {
            i.b(bVar, "A Disposable item in the disposables sequence is null");
            this.f2334j.a(bVar);
        }
    }
}
