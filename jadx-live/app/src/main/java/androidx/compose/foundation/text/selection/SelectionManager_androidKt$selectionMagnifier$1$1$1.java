package androidx.compose.foundation.text.selection;

import androidx.compose.foundation.text.selection.SelectionManager_androidKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.unit.IntSize;
import kotlin.jvm.internal.t;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class SelectionManager_androidKt$selectionMagnifier$1$1$1 extends t implements s9.a {
    final /* synthetic */ MutableState<IntSize> $magnifierSize$delegate;
    final /* synthetic */ SelectionManager $manager;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SelectionManager_androidKt$selectionMagnifier$1$1$1(SelectionManager selectionManager, MutableState<IntSize> mutableState) {
        super(0);
        this.$manager = selectionManager;
        this.$magnifierSize$delegate = mutableState;
    }

    @Override // s9.a
    public /* bridge */ /* synthetic */ Object invoke() {
        return Offset.m3877boximpl(m1430invokeF1C5BW0());
    }

    /* JADX INFO: renamed from: invoke-F1C5BW0, reason: not valid java name */
    public final long m1430invokeF1C5BW0() {
        return SelectionManagerKt.m1424calculateSelectionMagnifierCenterAndroidO0kMr_c(this.$manager, SelectionManager_androidKt.C04591.invoke$lambda$1(this.$magnifierSize$delegate));
    }
}
