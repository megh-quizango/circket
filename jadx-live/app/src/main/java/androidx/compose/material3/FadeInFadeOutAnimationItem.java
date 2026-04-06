package androidx.compose.material3;

import kotlin.jvm.internal.s;
import s9.f;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
final class FadeInFadeOutAnimationItem<T> {
    private final T key;
    private final f transition;

    public FadeInFadeOutAnimationItem(T t2, f fVar) {
        this.key = t2;
        this.transition = fVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FadeInFadeOutAnimationItem copy$default(FadeInFadeOutAnimationItem fadeInFadeOutAnimationItem, Object obj, f fVar, int i10, Object obj2) {
        if ((i10 & 1) != 0) {
            obj = fadeInFadeOutAnimationItem.key;
        }
        if ((i10 & 2) != 0) {
            fVar = fadeInFadeOutAnimationItem.transition;
        }
        return fadeInFadeOutAnimationItem.copy(obj, fVar);
    }

    public final T component1() {
        return this.key;
    }

    public final f component2() {
        return this.transition;
    }

    public final FadeInFadeOutAnimationItem<T> copy(T t2, f fVar) {
        return new FadeInFadeOutAnimationItem<>(t2, fVar);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FadeInFadeOutAnimationItem)) {
            return false;
        }
        FadeInFadeOutAnimationItem fadeInFadeOutAnimationItem = (FadeInFadeOutAnimationItem) obj;
        return s.b(this.key, fadeInFadeOutAnimationItem.key) && s.b(this.transition, fadeInFadeOutAnimationItem.transition);
    }

    public final T getKey() {
        return this.key;
    }

    public final f getTransition() {
        return this.transition;
    }

    public int hashCode() {
        T t2 = this.key;
        return this.transition.hashCode() + ((t2 == null ? 0 : t2.hashCode()) * 31);
    }

    public String toString() {
        return "FadeInFadeOutAnimationItem(key=" + this.key + ", transition=" + this.transition + ')';
    }
}
