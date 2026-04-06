package ma;

import d9.r0;
import e9.c0;
import e9.m0;
import ea.h;
import ea.i;
import ea.l2;
import i9.j;
import ja.v;
import ja.x;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.internal.s;
import s9.f;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class a implements h, b, l2 {
    public static final /* synthetic */ AtomicReferenceFieldUpdater m = AtomicReferenceFieldUpdater.newUpdater(a.class, Object.class, "state$volatile");

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final j f2652j;
    public Object l;
    private volatile /* synthetic */ Object state$volatile = c.f2654a;
    public ArrayList k = new ArrayList(2);

    /* JADX INFO: renamed from: ma.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public final class C0233a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Object f2653a;
        public final f b;
        public final f c;
        public final Object d;
        public final Object e;
        public final f f;

        public C0233a(a aVar, Object obj, f fVar, f fVar2, Object obj2, Object obj3, f fVar3) {
            this.f2653a = obj;
            this.b = fVar;
            this.c = fVar2;
            this.d = obj2;
            this.e = obj3;
            this.f = fVar3;
        }
    }

    public a(j jVar) {
        this.f2652j = jVar;
    }

    @Override // ea.h
    public final void a(Throwable th) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = m;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj == c.b) {
                return;
            }
            x xVar = c.c;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, xVar)) {
                if (atomicReferenceFieldUpdater.get(this) != obj) {
                    break;
                }
            }
            ArrayList arrayList = this.k;
            if (arrayList == null) {
                return;
            }
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                Object obj2 = arrayList.get(i10);
                i10++;
                ((C0233a) obj2).getClass();
            }
            x xVar2 = c.f2654a;
            this.k = null;
            return;
        }
    }

    @Override // ea.l2
    public final void b(v vVar, int i10) {
    }

    public final int c(Object obj, Object obj2) {
        Object obj3;
        C0233a c0233a;
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = m;
            Object obj4 = atomicReferenceFieldUpdater.get(this);
            if (!(obj4 instanceof i)) {
                if (s.b(obj4, c.b) || (obj4 instanceof C0233a)) {
                    return 3;
                }
                if (s.b(obj4, c.c)) {
                    return 2;
                }
                if (s.b(obj4, c.f2654a)) {
                    List listC = c0.c(obj);
                    while (!atomicReferenceFieldUpdater.compareAndSet(this, obj4, listC)) {
                        if (atomicReferenceFieldUpdater.get(this) != obj4) {
                            break;
                        }
                    }
                    return 1;
                }
                if (!(obj4 instanceof List)) {
                    throw new IllegalStateException(("Unexpected state: " + obj4).toString());
                }
                ArrayList arrayListL = m0.L((Collection) obj4, obj);
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj4, arrayListL)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj4) {
                        break;
                    }
                }
                return 1;
            }
            ArrayList arrayList = this.k;
            if (arrayList == null) {
                c0233a = null;
            } else {
                int size = arrayList.size();
                int i10 = 0;
                while (true) {
                    if (i10 >= size) {
                        obj3 = null;
                        break;
                    }
                    obj3 = arrayList.get(i10);
                    i10++;
                    if (((C0233a) obj3).f2653a == obj) {
                        break;
                    }
                }
                c0233a = (C0233a) obj3;
                if (c0233a == null) {
                    throw new IllegalStateException(("Clause with object " + obj + " is not found").toString());
                }
            }
            if (c0233a != null) {
                f fVar = c0233a.f;
                f fVar2 = fVar != null ? (f) fVar.invoke(this, c0233a.d, obj2) : null;
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj4, c0233a)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj4) {
                        break;
                    }
                }
                i iVar = (i) obj4;
                this.l = obj2;
                x xVar = c.f2654a;
                x xVarP = iVar.p(r0.f1833a, fVar2);
                if (xVarP == null) {
                    return 2;
                }
                iVar.s(xVarP);
                return 0;
            }
            continue;
        }
    }
}
