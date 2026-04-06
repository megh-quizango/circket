package androidx.compose.foundation.text;

import androidx.compose.foundation.text.selection.OffsetProvider;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import d9.r0;
import kotlin.jvm.internal.t;
import s9.e;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class AndroidCursorHandle_androidKt$CursorHandle$2 extends t implements e {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$default;
    final /* synthetic */ long $minTouchTargetSize;
    final /* synthetic */ Modifier $modifier;
    final /* synthetic */ OffsetProvider $offsetProvider;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AndroidCursorHandle_androidKt$CursorHandle$2(OffsetProvider offsetProvider, Modifier modifier, long j10, int i10, int i11) {
        super(2);
        this.$offsetProvider = offsetProvider;
        this.$modifier = modifier;
        this.$minTouchTargetSize = j10;
        this.$$changed = i10;
        this.$$default = i11;
    }

    @Override // s9.e
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((Composer) obj, ((Number) obj2).intValue());
        return r0.f1833a;
    }

    public final void invoke(Composer composer, int i10) {
        AndroidCursorHandle_androidKt.m983CursorHandleUSBMPiE(this.$offsetProvider, this.$modifier, this.$minTouchTargetSize, composer, RecomposeScopeImplKt.updateChangedFlags(this.$$changed | 1), this.$$default);
    }
}
