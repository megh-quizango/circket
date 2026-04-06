package androidx.compose.animation;

import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.graphics.TransformOriginKt;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.layout.ScaleFactor;
import androidx.compose.ui.layout.ScaleFactorKt;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.IntSizeKt;
import d9.r0;
import kotlin.jvm.internal.t;
import s9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class SkipToLookaheadNode$measure$1 extends t implements c {
    final /* synthetic */ long $constrainedSize;
    final /* synthetic */ long $contentSize;
    final /* synthetic */ Placeable $p;
    final /* synthetic */ MeasureScope $this_measure;
    final /* synthetic */ SkipToLookaheadNode this$0;

    /* JADX INFO: renamed from: androidx.compose.animation.SkipToLookaheadNode$measure$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class AnonymousClass1 extends t implements c {
        final /* synthetic */ long $resolvedScale;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(long j10) {
            super(1);
            this.$resolvedScale = j10;
        }

        @Override // s9.c
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((GraphicsLayerScope) obj);
            return r0.f1833a;
        }

        public final void invoke(GraphicsLayerScope graphicsLayerScope) {
            graphicsLayerScope.setScaleX(ScaleFactor.m5636getScaleXimpl(this.$resolvedScale));
            graphicsLayerScope.setScaleY(ScaleFactor.m5637getScaleYimpl(this.$resolvedScale));
            graphicsLayerScope.mo4333setTransformOrigin__ExYCQ(TransformOriginKt.TransformOrigin(0.0f, 0.0f));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SkipToLookaheadNode$measure$1(SkipToLookaheadNode skipToLookaheadNode, Placeable placeable, long j10, long j11, MeasureScope measureScope) {
        super(1);
        this.this$0 = skipToLookaheadNode;
        this.$p = placeable;
        this.$contentSize = j10;
        this.$constrainedSize = j11;
        this.$this_measure = measureScope;
    }

    @Override // s9.c
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((Placeable.PlacementScope) obj);
        return r0.f1833a;
    }

    public final void invoke(Placeable.PlacementScope placementScope) {
        ScaleToBoundsImpl scaleToBounds = this.this$0.getScaleToBounds();
        if (!((Boolean) this.this$0.isEnabled().invoke()).booleanValue() || scaleToBounds == null) {
            Placeable.PlacementScope.place$default(placementScope, this.$p, 0, 0, 0.0f, 4, null);
            return;
        }
        long jScaleFactor = (IntSize.m7010getWidthimpl(this.$contentSize) == 0 || IntSize.m7009getHeightimpl(this.$contentSize) == 0) ? ScaleFactorKt.ScaleFactor(1.0f, 1.0f) : scaleToBounds.getContentScale().mo5536computeScaleFactorH7hwNQA(IntSizeKt.m7022toSizeozmzZPI(this.$contentSize), IntSizeKt.m7022toSizeozmzZPI(this.$constrainedSize));
        long jMo3605alignKFBX0sM = scaleToBounds.getAlignment().mo3605alignKFBX0sM(IntSizeKt.IntSize(u9.c.b(ScaleFactor.m5636getScaleXimpl(jScaleFactor) * IntSize.m7010getWidthimpl(this.$contentSize)), u9.c.b(ScaleFactor.m5637getScaleYimpl(jScaleFactor) * IntSize.m7009getHeightimpl(this.$contentSize))), this.$constrainedSize, this.$this_measure.getLayoutDirection());
        Placeable.PlacementScope.placeWithLayer$default(placementScope, this.$p, IntOffset.m6967getXimpl(jMo3605alignKFBX0sM), IntOffset.m6968getYimpl(jMo3605alignKFBX0sM), 0.0f, new AnonymousClass1(jScaleFactor), 4, (Object) null);
    }
}
