package androidx.compose.ui.graphics;

import androidx.annotation.RequiresApi;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@RequiresApi(31)
final class RenderEffectVerificationHelper {
    public static final RenderEffectVerificationHelper INSTANCE = new RenderEffectVerificationHelper();

    private RenderEffectVerificationHelper() {
    }

    /* JADX INFO: renamed from: createBlurEffect-8A-3gB4, reason: not valid java name */
    public final android.graphics.RenderEffect m4453createBlurEffect8A3gB4(RenderEffect renderEffect, float f, float f8, int i10) {
        return (f == 0.0f && f8 == 0.0f) ? android.graphics.RenderEffect.createOffsetEffect(0.0f, 0.0f) : renderEffect == null ? android.graphics.RenderEffect.createBlurEffect(f, f8, AndroidTileMode_androidKt.m4036toAndroidTileMode0vamqd0(i10)) : android.graphics.RenderEffect.createBlurEffect(f, f8, renderEffect.asAndroidRenderEffect(), AndroidTileMode_androidKt.m4036toAndroidTileMode0vamqd0(i10));
    }

    /* JADX INFO: renamed from: createOffsetEffect-Uv8p0NA, reason: not valid java name */
    public final android.graphics.RenderEffect m4454createOffsetEffectUv8p0NA(RenderEffect renderEffect, long j10) {
        return renderEffect == null ? android.graphics.RenderEffect.createOffsetEffect(Float.intBitsToFloat((int) (j10 >> 32)), Float.intBitsToFloat((int) (j10 & 4294967295L))) : android.graphics.RenderEffect.createOffsetEffect(Float.intBitsToFloat((int) (j10 >> 32)), Float.intBitsToFloat((int) (j10 & 4294967295L)), renderEffect.asAndroidRenderEffect());
    }
}
