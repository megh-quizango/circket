package k9;

import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public abstract class c extends a {
    private final i9.j _context;
    private transient i9.e<Object> intercepted;

    public c(i9.e<Object> eVar, i9.j jVar) {
        super(eVar);
        this._context = jVar;
    }

    @Override // i9.e
    public i9.j getContext() {
        i9.j jVar = this._context;
        s.d(jVar);
        return jVar;
    }

    public final i9.e<Object> intercepted() {
        i9.e eVarInterceptContinuation = this.intercepted;
        if (eVarInterceptContinuation == null) {
            i9.g gVar = (i9.g) getContext().get(i9.f.f2338j);
            if (gVar == null || (eVarInterceptContinuation = gVar.interceptContinuation(this)) == null) {
                eVarInterceptContinuation = this;
            }
            this.intercepted = eVarInterceptContinuation;
        }
        return eVarInterceptContinuation;
    }

    @Override // k9.a
    public void releaseIntercepted() {
        i9.e<Object> eVar = this.intercepted;
        if (eVar != null && eVar != this) {
            i9.h hVar = getContext().get(i9.f.f2338j);
            s.d(hVar);
            ((i9.g) hVar).releaseInterceptedContinuation(eVar);
        }
        this.intercepted = b.f2465j;
    }

    public c(i9.e<Object> eVar) {
        this(eVar, eVar != null ? eVar.getContext() : null);
    }
}
