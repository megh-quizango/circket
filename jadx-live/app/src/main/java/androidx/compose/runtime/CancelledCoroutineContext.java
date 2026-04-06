package androidx.compose.runtime;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
final class CancelledCoroutineContext implements i9.h {
    public static final Key Key = new Key(null);

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class Key implements i9.i {
        public /* synthetic */ Key(kotlin.jvm.internal.k kVar) {
            this();
        }

        private Key() {
        }
    }

    @Override // i9.j
    public <R> R fold(R r10, s9.e eVar) {
        return (R) com.bumptech.glide.d.G(this, r10, eVar);
    }

    @Override // i9.j
    public <E extends i9.h> E get(i9.i iVar) {
        return (E) com.bumptech.glide.d.I(this, iVar);
    }

    @Override // i9.h
    public i9.i getKey() {
        return Key;
    }

    @Override // i9.j
    public i9.j minusKey(i9.i iVar) {
        return com.bumptech.glide.d.c0(this, iVar);
    }

    @Override // i9.j
    public i9.j plus(i9.j jVar) {
        return com.bumptech.glide.d.e0(jVar, this);
    }
}
