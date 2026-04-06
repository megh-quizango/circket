package androidx.compose.animation;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.jvm.internal.k;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred(parameters = 1)
public abstract class TransitionEffect {
    public static final int $stable = 0;

    public /* synthetic */ TransitionEffect(k kVar) {
        this();
    }

    public abstract TransitionEffectKey<?> getKey$animation_release();

    private TransitionEffect() {
    }
}
