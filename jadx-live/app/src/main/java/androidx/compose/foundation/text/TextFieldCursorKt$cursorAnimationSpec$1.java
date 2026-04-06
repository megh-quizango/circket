package androidx.compose.foundation.text;

import androidx.compose.animation.core.KeyframesSpec;
import d9.r0;
import kotlin.jvm.internal.t;
import s9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class TextFieldCursorKt$cursorAnimationSpec$1 extends t implements c {
    public static final TextFieldCursorKt$cursorAnimationSpec$1 INSTANCE = new TextFieldCursorKt$cursorAnimationSpec$1();

    public TextFieldCursorKt$cursorAnimationSpec$1() {
        super(1);
    }

    @Override // s9.c
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((KeyframesSpec.KeyframesSpecConfig<Float>) obj);
        return r0.f1833a;
    }

    public final void invoke(KeyframesSpec.KeyframesSpecConfig<Float> keyframesSpecConfig) {
        keyframesSpecConfig.setDurationMillis(1000);
        Float fValueOf = Float.valueOf(1.0f);
        keyframesSpecConfig.at(fValueOf, 0);
        keyframesSpecConfig.at(fValueOf, 499);
        Float fValueOf2 = Float.valueOf(0.0f);
        keyframesSpecConfig.at(fValueOf2, 500);
        keyframesSpecConfig.at(fValueOf2, 999);
    }
}
