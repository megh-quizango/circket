package androidx.compose.ui;

import androidx.annotation.FloatRange;
import androidx.compose.ui.graphics.GraphicsLayerModifierKt;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class FrameRateKt {
    private static final Modifier frameRate(Modifier modifier, float f) {
        return modifier.then(new FrameRateElement(f));
    }

    public static final Modifier preferredFrameRate(Modifier modifier, @FloatRange(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, to = 360.0d) float f) {
        return ComposeUiFlags.isAdaptiveRefreshRateEnabled ? frameRate(GraphicsLayerModifierKt.m4297graphicsLayer_6ThJ44$default(modifier, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0L, null, false, null, 0L, 0L, 0, 0, null, 524287, null), f) : modifier;
    }

    /* JADX INFO: renamed from: preferredFrameRate-kI47g10, reason: not valid java name */
    public static final Modifier m3616preferredFrameRatekI47g10(Modifier modifier, float f) {
        return ComposeUiFlags.isAdaptiveRefreshRateEnabled ? frameRate(GraphicsLayerModifierKt.m4297graphicsLayer_6ThJ44$default(modifier, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0L, null, false, null, 0L, 0L, 0, 0, null, 524287, null), f) : modifier;
    }
}
