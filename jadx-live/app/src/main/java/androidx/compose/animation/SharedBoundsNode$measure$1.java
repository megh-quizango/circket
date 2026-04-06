package androidx.compose.animation;

import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.RectKt;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.Placeable;
import d9.r0;
import kotlin.jvm.internal.t;
import s9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class SharedBoundsNode$measure$1 extends t implements c {
    final /* synthetic */ long $lookaheadSize;
    final /* synthetic */ Placeable $placeable;
    final /* synthetic */ SharedBoundsNode this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SharedBoundsNode$measure$1(Placeable placeable, SharedBoundsNode sharedBoundsNode, long j10) {
        super(1);
        this.$placeable = placeable;
        this.this$0 = sharedBoundsNode;
        this.$lookaheadSize = j10;
    }

    @Override // s9.c
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((Placeable.PlacementScope) obj);
        return r0.f1833a;
    }

    public final void invoke(Placeable.PlacementScope placementScope) {
        Offset offsetM3877boximpl;
        LayoutCoordinates coordinates = placementScope.getCoordinates();
        if (coordinates != null) {
            SharedBoundsNode sharedBoundsNode = this.this$0;
            long j10 = this.$lookaheadSize;
            long jMo5552localPositionOfR5De75A = sharedBoundsNode.getRootLookaheadCoords().mo5552localPositionOfR5De75A(coordinates, Offset.Companion.m3904getZeroF1C5BW0());
            if (sharedBoundsNode.getSharedElement().getCurrentBounds() == null) {
                sharedBoundsNode.getSharedElement().setCurrentBounds(RectKt.m3928Recttz77jQw(jMo5552localPositionOfR5De75A, j10));
            }
            offsetM3877boximpl = Offset.m3877boximpl(jMo5552localPositionOfR5De75A);
        } else {
            offsetM3877boximpl = null;
        }
        Placeable.PlacementScope.place$default(placementScope, this.$placeable, 0, 0, 0.0f, 4, null);
        if (offsetM3877boximpl != null) {
            SharedBoundsNode sharedBoundsNode2 = this.this$0;
            sharedBoundsNode2.getSharedElement().m96onLookaheadResultv_w8tDc(sharedBoundsNode2.getState(), this.$lookaheadSize, offsetM3877boximpl.m3898unboximpl());
        }
    }
}
