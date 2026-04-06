package androidx.compose.runtime.snapshots;

import i9.h;
import i9.i;
import i9.j;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public interface SnapshotContextElement extends h {
    public static final Key Key = Key.$$INSTANCE;

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class DefaultImpls {
        public static <R> R fold(SnapshotContextElement snapshotContextElement, R r10, s9.e eVar) {
            return (R) com.bumptech.glide.d.G(snapshotContextElement, r10, eVar);
        }

        public static <E extends h> E get(SnapshotContextElement snapshotContextElement, i iVar) {
            return (E) com.bumptech.glide.d.I(snapshotContextElement, iVar);
        }

        public static j minusKey(SnapshotContextElement snapshotContextElement, i iVar) {
            return com.bumptech.glide.d.c0(snapshotContextElement, iVar);
        }

        public static j plus(SnapshotContextElement snapshotContextElement, j jVar) {
            return com.bumptech.glide.d.e0(jVar, snapshotContextElement);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class Key implements i {
        static final /* synthetic */ Key $$INSTANCE = new Key();

        private Key() {
        }
    }

    @Override // i9.j
    /* synthetic */ Object fold(Object obj, s9.e eVar);

    @Override // i9.j
    /* synthetic */ h get(i iVar);

    @Override // i9.h
    /* synthetic */ i getKey();

    @Override // i9.j
    /* synthetic */ j minusKey(i iVar);

    @Override // i9.j
    /* synthetic */ j plus(j jVar);
}
