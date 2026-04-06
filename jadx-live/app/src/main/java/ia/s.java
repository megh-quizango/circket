package ia;

import d9.r0;
import ea.f0;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class s extends k9.c implements ha.k {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ha.k f2353j;
    public final i9.j k;
    public final int l;
    public i9.j m;
    public i9.e n;

    public s(ha.k kVar, i9.j jVar) {
        super(p.f2350j, i9.k.f2339j);
        this.f2353j = kVar;
        this.k = jVar;
        this.l = ((Number) jVar.fold(0, new i9.c(2))).intValue();
    }

    public final Object b(i9.e eVar, Object obj) {
        i9.j context = eVar.getContext();
        f0.s(context);
        i9.j jVar = this.m;
        if (jVar != context) {
            if (jVar instanceof n) {
                throw new IllegalStateException(ba.r.b("\n            Flow exception transparency is violated:\n                Previous 'emit' call has thrown exception " + ((n) jVar).k + ", but then emission attempt of value '" + obj + "' has been detected.\n                Emissions from 'catch' blocks are prohibited in order to avoid unspecified behaviour, 'Flow.catch' operator can be used instead.\n                For a more detailed explanation, please refer to Flow documentation.\n            ").toString());
            }
            if (((Number) context.fold(0, new androidx.compose.runtime.snapshots.e(this, 4))).intValue() != this.l) {
                throw new IllegalStateException(("Flow invariant is violated:\n\t\tFlow was collected in " + this.k + ",\n\t\tbut emission happened in " + context + ".\n\t\tPlease refer to 'flow' documentation or use 'flowOn' instead").toString());
            }
            this.m = context;
        }
        this.n = eVar;
        s9.f fVar = u.f2355a;
        ha.k kVar = this.f2353j;
        kotlin.jvm.internal.s.e(kVar, "null cannot be cast to non-null type kotlinx.coroutines.flow.FlowCollector<kotlin.Any?>");
        Object objInvoke = fVar.invoke(kVar, obj, this);
        if (!kotlin.jvm.internal.s.b(objInvoke, j9.a.f2417j)) {
            this.n = null;
        }
        return objInvoke;
    }

    @Override // ha.k
    public final Object emit(Object obj, i9.e eVar) {
        try {
            Object objB = b(eVar, obj);
            return objB == j9.a.f2417j ? objB : r0.f1833a;
        } catch (Throwable th) {
            this.m = new n(th, eVar.getContext());
            throw th;
        }
    }

    @Override // k9.a, k9.d
    public final k9.d getCallerFrame() {
        i9.e eVar = this.n;
        if (eVar instanceof k9.d) {
            return (k9.d) eVar;
        }
        return null;
    }

    @Override // k9.c, i9.e
    public final i9.j getContext() {
        i9.j jVar = this.m;
        return jVar == null ? i9.k.f2339j : jVar;
    }

    @Override // k9.a
    public final StackTraceElement getStackTraceElement() {
        return null;
    }

    @Override // k9.a
    public final Object invokeSuspend(Object obj) {
        Throwable thA = d9.u.a(obj);
        if (thA != null) {
            this.m = new n(thA, getContext());
        }
        i9.e eVar = this.n;
        if (eVar != null) {
            eVar.resumeWith(obj);
        }
        return j9.a.f2417j;
    }
}
