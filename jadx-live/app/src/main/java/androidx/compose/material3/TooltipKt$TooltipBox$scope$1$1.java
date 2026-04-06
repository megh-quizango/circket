package androidx.compose.material3;

import androidx.compose.runtime.MutableState;
import androidx.compose.ui.layout.LayoutCoordinates;
import kotlin.jvm.internal.t;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class TooltipKt$TooltipBox$scope$1$1 extends t implements s9.a {
    final /* synthetic */ MutableState<LayoutCoordinates> $anchorBounds;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TooltipKt$TooltipBox$scope$1$1(MutableState<LayoutCoordinates> mutableState) {
        super(0);
        this.$anchorBounds = mutableState;
    }

    @Override // s9.a
    public final LayoutCoordinates invoke() {
        return this.$anchorBounds.getValue();
    }
}
