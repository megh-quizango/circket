package i9;

import d9.t;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class l implements e, k9.d {
    public static final AtomicReferenceFieldUpdater k;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final e f2340j;
    private volatile Object result;

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class a {
        public a(kotlin.jvm.internal.k kVar) {
        }
    }

    static {
        new a(null);
        k = AtomicReferenceFieldUpdater.newUpdater(l.class, Object.class, "result");
    }

    public l(e<Object> delegate, Object obj) {
        s.g(delegate, "delegate");
        this.f2340j = delegate;
        this.result = obj;
    }

    public final Object a() throws Throwable {
        Object obj = this.result;
        j9.a aVar = j9.a.k;
        if (obj == aVar) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = k;
            j9.a aVar2 = j9.a.f2417j;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, aVar, aVar2)) {
                if (atomicReferenceFieldUpdater.get(this) != aVar) {
                    obj = this.result;
                }
            }
            return j9.a.f2417j;
        }
        if (obj == j9.a.l) {
            return j9.a.f2417j;
        }
        if (obj instanceof t) {
            throw ((t) obj).f1835j;
        }
        return obj;
    }

    @Override // k9.d
    public final k9.d getCallerFrame() {
        e eVar = this.f2340j;
        if (eVar instanceof k9.d) {
            return (k9.d) eVar;
        }
        return null;
    }

    @Override // i9.e
    public final j getContext() {
        return this.f2340j.getContext();
    }

    @Override // i9.e
    public final void resumeWith(Object obj) {
        while (true) {
            Object obj2 = this.result;
            j9.a aVar = j9.a.k;
            if (obj2 == aVar) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = k;
                while (!atomicReferenceFieldUpdater.compareAndSet(this, aVar, obj)) {
                    if (atomicReferenceFieldUpdater.get(this) != aVar) {
                        break;
                    }
                }
                return;
            }
            j9.a aVar2 = j9.a.f2417j;
            if (obj2 != aVar2) {
                throw new IllegalStateException("Already resumed");
            }
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = k;
            j9.a aVar3 = j9.a.l;
            while (!atomicReferenceFieldUpdater2.compareAndSet(this, aVar2, aVar3)) {
                if (atomicReferenceFieldUpdater2.get(this) != aVar2) {
                    break;
                }
            }
            this.f2340j.resumeWith(obj);
            return;
        }
    }

    public final String toString() {
        return "SafeContinuation for " + this.f2340j;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public l(e<Object> delegate) {
        this(delegate, j9.a.k);
        s.g(delegate, "delegate");
    }
}
