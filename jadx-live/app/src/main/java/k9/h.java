package k9;

import i9.k;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public abstract class h extends a {
    public h(i9.e<Object> eVar) {
        super(eVar);
        if (eVar != null && eVar.getContext() != k.f2339j) {
            throw new IllegalArgumentException("Coroutines with restricted suspension must have EmptyCoroutineContext");
        }
    }

    @Override // i9.e
    public i9.j getContext() {
        return k.f2339j;
    }
}
