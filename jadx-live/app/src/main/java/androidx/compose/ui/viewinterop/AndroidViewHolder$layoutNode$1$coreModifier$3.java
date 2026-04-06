package androidx.compose.ui.viewinterop;

import android.view.WindowInsets;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.unit.IntSize;
import androidx.core.view.WindowInsetsCompat;
import d9.r0;
import kotlin.jvm.internal.t;
import s9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final class AndroidViewHolder$layoutNode$1$coreModifier$3 extends t implements c {
    final /* synthetic */ LayoutNode $layoutNode;
    final /* synthetic */ AndroidViewHolder $this_run;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AndroidViewHolder$layoutNode$1$coreModifier$3(AndroidViewHolder androidViewHolder, LayoutNode layoutNode) {
        super(1);
        this.$this_run = androidViewHolder;
        this.$layoutNode = layoutNode;
    }

    @Override // s9.c
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((LayoutCoordinates) obj);
        return r0.f1833a;
    }

    public final void invoke(LayoutCoordinates layoutCoordinates) {
        WindowInsets windowInsets;
        AndroidViewHolder_androidKt.layoutAccordingTo(this.$this_run, this.$layoutNode);
        this.$this_run.owner.onInteropViewLayoutChange(this.$this_run);
        int i10 = this.$this_run.position[0];
        int i11 = this.$this_run.position[1];
        this.$this_run.getView().getLocationOnScreen(this.$this_run.position);
        long j10 = this.$this_run.size;
        this.$this_run.size = layoutCoordinates.mo5551getSizeYbymL2g();
        WindowInsetsCompat windowInsetsCompat = this.$this_run.insets;
        if (windowInsetsCompat != null) {
            if ((i10 == this.$this_run.position[0] && i11 == this.$this_run.position[1] && IntSize.m7008equalsimpl0(j10, this.$this_run.size)) || (windowInsets = this.$this_run.insetToLayoutPosition(windowInsetsCompat).toWindowInsets()) == null) {
                return;
            }
            this.$this_run.getView().dispatchApplyWindowInsets(windowInsets);
        }
    }
}
