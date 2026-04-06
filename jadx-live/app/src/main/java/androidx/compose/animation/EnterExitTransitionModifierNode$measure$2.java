package androidx.compose.animation;

import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.IntOffset;
import d9.r0;
import kotlin.jvm.internal.t;
import s9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class EnterExitTransitionModifierNode$measure$2 extends t implements c {
    final /* synthetic */ c $layerBlock;
    final /* synthetic */ long $offset;
    final /* synthetic */ long $offsetDelta;
    final /* synthetic */ Placeable $placeable;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EnterExitTransitionModifierNode$measure$2(Placeable placeable, long j10, long j11, c cVar) {
        super(1);
        this.$placeable = placeable;
        this.$offset = j10;
        this.$offsetDelta = j11;
        this.$layerBlock = cVar;
    }

    @Override // s9.c
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((Placeable.PlacementScope) obj);
        return r0.f1833a;
    }

    public final void invoke(Placeable.PlacementScope placementScope) {
        placementScope.placeWithLayer(this.$placeable, IntOffset.m6967getXimpl(this.$offsetDelta) + IntOffset.m6967getXimpl(this.$offset), IntOffset.m6968getYimpl(this.$offsetDelta) + IntOffset.m6968getYimpl(this.$offset), 0.0f, this.$layerBlock);
    }
}
