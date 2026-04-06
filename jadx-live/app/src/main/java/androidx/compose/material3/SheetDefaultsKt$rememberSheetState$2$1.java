package androidx.compose.material3;

import androidx.compose.ui.unit.Density;
import kotlin.jvm.internal.t;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class SheetDefaultsKt$rememberSheetState$2$1 extends t implements s9.a {
    final /* synthetic */ s9.c $confirmValueChange;
    final /* synthetic */ Density $density;
    final /* synthetic */ SheetValue $initialValue;
    final /* synthetic */ boolean $skipHiddenState;
    final /* synthetic */ boolean $skipPartiallyExpanded;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SheetDefaultsKt$rememberSheetState$2$1(boolean z10, Density density, SheetValue sheetValue, s9.c cVar, boolean z11) {
        super(0);
        this.$skipPartiallyExpanded = z10;
        this.$density = density;
        this.$initialValue = sheetValue;
        this.$confirmValueChange = cVar;
        this.$skipHiddenState = z11;
    }

    @Override // s9.a
    public final SheetState invoke() {
        return new SheetState(this.$skipPartiallyExpanded, this.$density, this.$initialValue, this.$confirmValueChange, this.$skipHiddenState);
    }
}
