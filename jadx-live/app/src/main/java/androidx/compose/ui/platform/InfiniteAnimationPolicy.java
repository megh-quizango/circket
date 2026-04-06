package androidx.compose.ui.platform;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public interface InfiniteAnimationPolicy extends i9.h {
    public static final Key Key = Key.$$INSTANCE;

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class DefaultImpls {
        public static <R> R fold(InfiniteAnimationPolicy infiniteAnimationPolicy, R r10, s9.e eVar) {
            return (R) com.bumptech.glide.d.G(infiniteAnimationPolicy, r10, eVar);
        }

        public static <E extends i9.h> E get(InfiniteAnimationPolicy infiniteAnimationPolicy, i9.i iVar) {
            return (E) com.bumptech.glide.d.I(infiniteAnimationPolicy, iVar);
        }

        @Deprecated
        public static i9.i getKey(InfiniteAnimationPolicy infiniteAnimationPolicy) {
            return InfiniteAnimationPolicy.super.getKey();
        }

        public static i9.j minusKey(InfiniteAnimationPolicy infiniteAnimationPolicy, i9.i iVar) {
            return com.bumptech.glide.d.c0(infiniteAnimationPolicy, iVar);
        }

        public static i9.j plus(InfiniteAnimationPolicy infiniteAnimationPolicy, i9.j jVar) {
            return com.bumptech.glide.d.e0(jVar, infiniteAnimationPolicy);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class Key implements i9.i {
        static final /* synthetic */ Key $$INSTANCE = new Key();

        private Key() {
        }
    }

    @Override // i9.j
    /* synthetic */ Object fold(Object obj, s9.e eVar);

    @Override // i9.j
    /* synthetic */ i9.h get(i9.i iVar);

    @Override // i9.h
    default i9.i getKey() {
        return Key;
    }

    @Override // i9.j
    /* synthetic */ i9.j minusKey(i9.i iVar);

    <R> Object onInfiniteOperation(s9.c cVar, i9.e<? super R> eVar);

    @Override // i9.j
    /* synthetic */ i9.j plus(i9.j jVar);
}
