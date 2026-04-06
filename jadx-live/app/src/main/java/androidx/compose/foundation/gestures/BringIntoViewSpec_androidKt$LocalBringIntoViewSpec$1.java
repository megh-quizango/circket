package androidx.compose.foundation.gestures;

import android.content.Context;
import androidx.compose.runtime.CompositionLocalAccessorScope;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import kotlin.jvm.internal.t;
import s9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class BringIntoViewSpec_androidKt$LocalBringIntoViewSpec$1 extends t implements c {
    public static final BringIntoViewSpec_androidKt$LocalBringIntoViewSpec$1 INSTANCE = new BringIntoViewSpec_androidKt$LocalBringIntoViewSpec$1();

    public BringIntoViewSpec_androidKt$LocalBringIntoViewSpec$1() {
        super(1);
    }

    @Override // s9.c
    public final BringIntoViewSpec invoke(CompositionLocalAccessorScope compositionLocalAccessorScope) {
        return !((Context) compositionLocalAccessorScope.getCurrentValue(AndroidCompositionLocals_androidKt.getLocalContext())).getPackageManager().hasSystemFeature("android.software.leanback") ? BringIntoViewSpec.Companion.getDefaultBringIntoViewSpec$foundation_release() : BringIntoViewSpec_androidKt.getPivotBringIntoViewSpec();
    }
}
