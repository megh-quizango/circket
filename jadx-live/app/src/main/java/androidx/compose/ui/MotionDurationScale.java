package androidx.compose.ui;

import androidx.compose.runtime.Stable;
import com.bumptech.glide.d;
import i9.h;
import i9.i;
import i9.j;
import s9.e;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@Stable
public interface MotionDurationScale extends h {
    public static final Key Key = Key.$$INSTANCE;

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class DefaultImpls {
        public static <R> R fold(MotionDurationScale motionDurationScale, R r10, e eVar) {
            return (R) d.G(motionDurationScale, r10, eVar);
        }

        public static <E extends h> E get(MotionDurationScale motionDurationScale, i iVar) {
            return (E) d.I(motionDurationScale, iVar);
        }

        public static j minusKey(MotionDurationScale motionDurationScale, i iVar) {
            return d.c0(motionDurationScale, iVar);
        }

        public static j plus(MotionDurationScale motionDurationScale, j jVar) {
            return d.e0(jVar, motionDurationScale);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class Key implements i {
        static final /* synthetic */ Key $$INSTANCE = new Key();

        private Key() {
        }
    }

    @Override // i9.j
    /* synthetic */ Object fold(Object obj, e eVar);

    @Override // i9.j
    /* synthetic */ h get(i iVar);

    @Override // i9.h
    default i getKey() {
        return Key;
    }

    float getScaleFactor();

    @Override // i9.j
    /* synthetic */ j minusKey(i iVar);

    @Override // i9.j
    /* synthetic */ j plus(j jVar);
}
