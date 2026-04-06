package androidx.compose.ui.platform;

import android.content.Context;
import android.content.res.Resources;
import androidx.compose.runtime.CompositionLocalAccessorScope;
import kotlin.jvm.internal.t;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class AndroidCompositionLocals_androidKt$LocalResources$1 extends t implements s9.c {
    public static final AndroidCompositionLocals_androidKt$LocalResources$1 INSTANCE = new AndroidCompositionLocals_androidKt$LocalResources$1();

    public AndroidCompositionLocals_androidKt$LocalResources$1() {
        super(1);
    }

    @Override // s9.c
    public final Resources invoke(CompositionLocalAccessorScope compositionLocalAccessorScope) {
        compositionLocalAccessorScope.getCurrentValue(AndroidCompositionLocals_androidKt.getLocalConfiguration());
        return ((Context) compositionLocalAccessorScope.getCurrentValue(AndroidCompositionLocals_androidKt.getLocalContext())).getResources();
    }
}
