package androidx.compose.material3;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import d9.r0;
import kotlin.jvm.internal.t;
import s9.e;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class BottomSheetScaffoldKt$BottomSheetScaffoldLayout$3 extends t implements e {
    final /* synthetic */ int $$changed;
    final /* synthetic */ e $body;
    final /* synthetic */ e $bottomSheet;
    final /* synthetic */ long $containerColor;
    final /* synthetic */ long $contentColor;
    final /* synthetic */ Modifier $modifier;
    final /* synthetic */ s9.a $sheetOffset;
    final /* synthetic */ SheetState $sheetState;
    final /* synthetic */ e $snackbarHost;
    final /* synthetic */ e $topBar;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BottomSheetScaffoldKt$BottomSheetScaffoldLayout$3(Modifier modifier, e eVar, e eVar2, e eVar3, e eVar4, s9.a aVar, SheetState sheetState, long j10, long j11, int i10) {
        super(2);
        this.$modifier = modifier;
        this.$topBar = eVar;
        this.$body = eVar2;
        this.$bottomSheet = eVar3;
        this.$snackbarHost = eVar4;
        this.$sheetOffset = aVar;
        this.$sheetState = sheetState;
        this.$containerColor = j10;
        this.$contentColor = j11;
        this.$$changed = i10;
    }

    @Override // s9.e
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((Composer) obj, ((Number) obj2).intValue());
        return r0.f1833a;
    }

    public final void invoke(Composer composer, int i10) {
        BottomSheetScaffoldKt.m1532BottomSheetScaffoldLayout2E65NiM(this.$modifier, this.$topBar, this.$body, this.$bottomSheet, this.$snackbarHost, this.$sheetOffset, this.$sheetState, this.$containerColor, this.$contentColor, composer, RecomposeScopeImplKt.updateChangedFlags(this.$$changed | 1));
    }
}
