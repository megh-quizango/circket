package androidx.compose.ui.layout;

import androidx.annotation.FloatRange;
import androidx.annotation.IntRange;
import androidx.compose.runtime.Stable;
import androidx.compose.ui.Modifier;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import s9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class OnVisibilityChangedModifierKt {
    @Stable
    public static final Modifier onVisibilityChanged(Modifier modifier, @IntRange(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_LONG) long j10, @FloatRange(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, to = 1.0d) float f, LayoutBoundsHolder layoutBoundsHolder, c cVar) {
        return modifier.then(new OnVisibilityChangedElement(j10, f, layoutBoundsHolder, cVar));
    }

    public static /* synthetic */ Modifier onVisibilityChanged$default(Modifier modifier, long j10, float f, LayoutBoundsHolder layoutBoundsHolder, c cVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            j10 = 0;
        }
        long j11 = j10;
        if ((i10 & 2) != 0) {
            f = 1.0f;
        }
        float f8 = f;
        if ((i10 & 4) != 0) {
            layoutBoundsHolder = null;
        }
        return onVisibilityChanged(modifier, j11, f8, layoutBoundsHolder, cVar);
    }
}
