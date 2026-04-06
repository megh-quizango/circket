package androidx.compose.ui.layout;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.graphics.layer.GraphicsLayer;
import androidx.compose.ui.graphics.vector.a;
import androidx.compose.ui.node.MotionReferencePlacementDelegate;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.LayoutDirection;
import s9.c;
import y9.h;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred(parameters = 0)
public abstract class Placeable implements Measured {
    public static final int $stable = 8;
    private int height;
    private long measuredSize;
    private int width;
    private long measurementConstraints = PlaceableKt.DefaultConstraints;
    private long apparentToRealOffset = IntOffset.Companion.m6978getZeronOccac();

    public Placeable() {
        long j10 = 0;
        this.measuredSize = IntSize.m7005constructorimpl((j10 & 4294967295L) | (j10 << 32));
    }

    private final void onMeasuredSizeChanged() {
        this.width = h.c((int) (this.measuredSize >> 32), Constraints.m6794getMinWidthimpl(this.measurementConstraints), Constraints.m6792getMaxWidthimpl(this.measurementConstraints));
        int iC = h.c((int) (this.measuredSize & 4294967295L), Constraints.m6793getMinHeightimpl(this.measurementConstraints), Constraints.m6791getMaxHeightimpl(this.measurementConstraints));
        this.height = iC;
        int i10 = this.width;
        long j10 = this.measuredSize;
        this.apparentToRealOffset = IntOffset.m6961constructorimpl((((long) ((i10 - ((int) (j10 >> 32))) / 2)) << 32) | (4294967295L & ((long) ((iC - ((int) (j10 & 4294967295L))) / 2))));
    }

    /* JADX INFO: renamed from: getApparentToRealOffset-nOcc-ac, reason: not valid java name */
    public final long m5605getApparentToRealOffsetnOccac() {
        return this.apparentToRealOffset;
    }

    public final int getHeight() {
        return this.height;
    }

    @Override // androidx.compose.ui.layout.Measured
    public int getMeasuredHeight() {
        return (int) (this.measuredSize & 4294967295L);
    }

    /* JADX INFO: renamed from: getMeasuredSize-YbymL2g, reason: not valid java name */
    public final long m5606getMeasuredSizeYbymL2g() {
        return this.measuredSize;
    }

    @Override // androidx.compose.ui.layout.Measured
    public int getMeasuredWidth() {
        return (int) (this.measuredSize >> 32);
    }

    /* JADX INFO: renamed from: getMeasurementConstraints-msEJaDk, reason: not valid java name */
    public final long m5607getMeasurementConstraintsmsEJaDk() {
        return this.measurementConstraints;
    }

    public final int getWidth() {
        return this.width;
    }

    /* JADX INFO: renamed from: placeAt-f8xVGno, reason: not valid java name */
    public void mo5608placeAtf8xVGno(long j10, float f, GraphicsLayer graphicsLayer) {
        mo5544placeAtf8xVGno(j10, f, (c) null);
    }

    /* JADX INFO: renamed from: placeAt-f8xVGno */
    public abstract void mo5544placeAtf8xVGno(long j10, float f, c cVar);

    /* JADX INFO: renamed from: setMeasuredSize-ozmzZPI, reason: not valid java name */
    public final void m5609setMeasuredSizeozmzZPI(long j10) {
        if (IntSize.m7008equalsimpl0(this.measuredSize, j10)) {
            return;
        }
        this.measuredSize = j10;
        onMeasuredSizeChanged();
    }

    /* JADX INFO: renamed from: setMeasurementConstraints-BRTryo0, reason: not valid java name */
    public final void m5610setMeasurementConstraintsBRTryo0(long j10) {
        if (Constraints.m6785equalsimpl0(this.measurementConstraints, j10)) {
            return;
        }
        this.measurementConstraints = j10;
        onMeasuredSizeChanged();
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    @StabilityInferred(parameters = 1)
    @PlacementScopeMarker
    public static abstract class PlacementScope implements Density {
        public static final int $stable = 0;
        private boolean motionFrameOfReferencePlacement;

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Multi-variable type inference failed */
        public final void handleMotionFrameOfReferencePlacement(Placeable placeable) {
            if (placeable instanceof MotionReferencePlacementDelegate) {
                ((MotionReferencePlacementDelegate) placeable).updatePlacedUnderMotionFrameOfReference(this.motionFrameOfReferencePlacement);
            }
        }

        public static /* synthetic */ void place$default(PlacementScope placementScope, Placeable placeable, int i10, int i11, float f, int i12, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: place");
            }
            if ((i12 & 4) != 0) {
                f = 0.0f;
            }
            placementScope.place(placeable, i10, i11, f);
        }

        /* JADX INFO: renamed from: place-70tqf50$default, reason: not valid java name */
        public static /* synthetic */ void m5611place70tqf50$default(PlacementScope placementScope, Placeable placeable, long j10, float f, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: place-70tqf50");
            }
            if ((i10 & 2) != 0) {
                f = 0.0f;
            }
            placementScope.m5617place70tqf50(placeable, j10, f);
        }

        public static /* synthetic */ void placeRelative$default(PlacementScope placementScope, Placeable placeable, int i10, int i11, float f, int i12, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: placeRelative");
            }
            if ((i12 & 4) != 0) {
                f = 0.0f;
            }
            placementScope.placeRelative(placeable, i10, i11, f);
        }

        /* JADX INFO: renamed from: placeRelative-70tqf50$default, reason: not valid java name */
        public static /* synthetic */ void m5612placeRelative70tqf50$default(PlacementScope placementScope, Placeable placeable, long j10, float f, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: placeRelative-70tqf50");
            }
            if ((i10 & 2) != 0) {
                f = 0.0f;
            }
            placementScope.m5622placeRelative70tqf50(placeable, j10, f);
        }

        public static /* synthetic */ void placeRelativeWithLayer$default(PlacementScope placementScope, Placeable placeable, int i10, int i11, float f, c cVar, int i12, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: placeRelativeWithLayer");
            }
            if ((i12 & 4) != 0) {
                f = 0.0f;
            }
            float f8 = f;
            if ((i12 & 8) != 0) {
                cVar = PlaceableKt.DefaultLayerBlock;
            }
            placementScope.placeRelativeWithLayer(placeable, i10, i11, f8, cVar);
        }

        /* JADX INFO: renamed from: placeRelativeWithLayer-aW-9-wM$default, reason: not valid java name */
        public static /* synthetic */ void m5613placeRelativeWithLayeraW9wM$default(PlacementScope placementScope, Placeable placeable, long j10, float f, c cVar, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: placeRelativeWithLayer-aW-9-wM");
            }
            if ((i10 & 2) != 0) {
                f = 0.0f;
            }
            float f8 = f;
            if ((i10 & 4) != 0) {
                cVar = PlaceableKt.DefaultLayerBlock;
            }
            placementScope.m5623placeRelativeWithLayeraW9wM(placeable, j10, f8, cVar);
        }

        public static /* synthetic */ void placeWithLayer$default(PlacementScope placementScope, Placeable placeable, int i10, int i11, float f, c cVar, int i12, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: placeWithLayer");
            }
            if ((i12 & 4) != 0) {
                f = 0.0f;
            }
            float f8 = f;
            if ((i12 & 8) != 0) {
                cVar = PlaceableKt.DefaultLayerBlock;
            }
            placementScope.placeWithLayer(placeable, i10, i11, f8, cVar);
        }

        /* JADX INFO: renamed from: placeWithLayer-aW-9-wM$default, reason: not valid java name */
        public static /* synthetic */ void m5615placeWithLayeraW9wM$default(PlacementScope placementScope, Placeable placeable, long j10, float f, c cVar, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: placeWithLayer-aW-9-wM");
            }
            if ((i10 & 2) != 0) {
                f = 0.0f;
            }
            float f8 = f;
            if ((i10 & 4) != 0) {
                cVar = PlaceableKt.DefaultLayerBlock;
            }
            placementScope.m5625placeWithLayeraW9wM(placeable, j10, f8, cVar);
        }

        public float current(Ruler ruler, float f) {
            return f;
        }

        public LayoutCoordinates getCoordinates() {
            return null;
        }

        @Override // androidx.compose.ui.unit.Density
        public float getDensity() {
            return 1.0f;
        }

        @Override // androidx.compose.ui.unit.FontScaling
        public float getFontScale() {
            return 1.0f;
        }

        public abstract LayoutDirection getParentLayoutDirection();

        public abstract int getParentWidth();

        public final void place(Placeable placeable, int i10, int i11, float f) {
            placeable.mo5544placeAtf8xVGno(a.d(this, placeable, placeable, IntOffset.m6961constructorimpl((((long) i11) & 4294967295L) | (((long) i10) << 32))), f, (c) null);
        }

        /* JADX INFO: renamed from: place-70tqf50, reason: not valid java name */
        public final void m5617place70tqf50(Placeable placeable, long j10, float f) {
            placeable.mo5544placeAtf8xVGno(a.d(this, placeable, placeable, j10), f, (c) null);
        }

        /* JADX INFO: renamed from: placeApparentToRealOffset-aW-9-wM$ui_release, reason: not valid java name */
        public final void m5618placeApparentToRealOffsetaW9wM$ui_release(Placeable placeable, long j10, float f, GraphicsLayer graphicsLayer) {
            placeable.mo5608placeAtf8xVGno(a.d(this, placeable, placeable, j10), f, graphicsLayer);
        }

        /* JADX INFO: renamed from: placeAutoMirrored-aW-9-wM$ui_release, reason: not valid java name */
        public final void m5621placeAutoMirroredaW9wM$ui_release(Placeable placeable, long j10, float f, c cVar) {
            if (getParentLayoutDirection() == LayoutDirection.Ltr || getParentWidth() == 0) {
                placeable.mo5544placeAtf8xVGno(a.d(this, placeable, placeable, j10), f, cVar);
                return;
            }
            int parentWidth = (getParentWidth() - placeable.getWidth()) - IntOffset.m6967getXimpl(j10);
            placeable.mo5544placeAtf8xVGno(a.d(this, placeable, placeable, IntOffset.m6961constructorimpl((((long) IntOffset.m6968getYimpl(j10)) & 4294967295L) | (((long) parentWidth) << 32))), f, cVar);
        }

        public final void placeRelative(Placeable placeable, int i10, int i11, float f) {
            long jM6961constructorimpl = IntOffset.m6961constructorimpl((((long) i10) << 32) | (((long) i11) & 4294967295L));
            if (getParentLayoutDirection() == LayoutDirection.Ltr || getParentWidth() == 0) {
                placeable.mo5544placeAtf8xVGno(a.d(this, placeable, placeable, jM6961constructorimpl), f, (c) null);
            } else {
                placeable.mo5544placeAtf8xVGno(a.d(this, placeable, placeable, IntOffset.m6961constructorimpl((((long) ((getParentWidth() - placeable.getWidth()) - IntOffset.m6967getXimpl(jM6961constructorimpl))) << 32) | (((long) IntOffset.m6968getYimpl(jM6961constructorimpl)) & 4294967295L))), f, (c) null);
            }
        }

        /* JADX INFO: renamed from: placeRelative-70tqf50, reason: not valid java name */
        public final void m5622placeRelative70tqf50(Placeable placeable, long j10, float f) {
            if (getParentLayoutDirection() == LayoutDirection.Ltr || getParentWidth() == 0) {
                placeable.mo5544placeAtf8xVGno(a.d(this, placeable, placeable, j10), f, (c) null);
                return;
            }
            int parentWidth = (getParentWidth() - placeable.getWidth()) - IntOffset.m6967getXimpl(j10);
            placeable.mo5544placeAtf8xVGno(a.d(this, placeable, placeable, IntOffset.m6961constructorimpl((((long) IntOffset.m6968getYimpl(j10)) & 4294967295L) | (((long) parentWidth) << 32))), f, (c) null);
        }

        public final void placeRelativeWithLayer(Placeable placeable, int i10, int i11, float f, c cVar) {
            long jM6961constructorimpl = IntOffset.m6961constructorimpl((((long) i10) << 32) | (((long) i11) & 4294967295L));
            if (getParentLayoutDirection() == LayoutDirection.Ltr || getParentWidth() == 0) {
                placeable.mo5544placeAtf8xVGno(a.d(this, placeable, placeable, jM6961constructorimpl), f, cVar);
            } else {
                placeable.mo5544placeAtf8xVGno(a.d(this, placeable, placeable, IntOffset.m6961constructorimpl((((long) ((getParentWidth() - placeable.getWidth()) - IntOffset.m6967getXimpl(jM6961constructorimpl))) << 32) | (((long) IntOffset.m6968getYimpl(jM6961constructorimpl)) & 4294967295L))), f, cVar);
            }
        }

        /* JADX INFO: renamed from: placeRelativeWithLayer-aW-9-wM, reason: not valid java name */
        public final void m5623placeRelativeWithLayeraW9wM(Placeable placeable, long j10, float f, c cVar) {
            if (getParentLayoutDirection() == LayoutDirection.Ltr || getParentWidth() == 0) {
                placeable.mo5544placeAtf8xVGno(a.d(this, placeable, placeable, j10), f, cVar);
                return;
            }
            int parentWidth = (getParentWidth() - placeable.getWidth()) - IntOffset.m6967getXimpl(j10);
            placeable.mo5544placeAtf8xVGno(a.d(this, placeable, placeable, IntOffset.m6961constructorimpl((((long) IntOffset.m6968getYimpl(j10)) & 4294967295L) | (((long) parentWidth) << 32))), f, cVar);
        }

        public final void placeWithLayer(Placeable placeable, int i10, int i11, float f, c cVar) {
            placeable.mo5544placeAtf8xVGno(a.d(this, placeable, placeable, IntOffset.m6961constructorimpl((((long) i11) & 4294967295L) | (((long) i10) << 32))), f, cVar);
        }

        /* JADX INFO: renamed from: placeWithLayer-aW-9-wM, reason: not valid java name */
        public final void m5625placeWithLayeraW9wM(Placeable placeable, long j10, float f, c cVar) {
            placeable.mo5544placeAtf8xVGno(a.d(this, placeable, placeable, j10), f, cVar);
        }

        public final void withMotionFrameOfReferencePlacement(c cVar) {
            this.motionFrameOfReferencePlacement = true;
            cVar.invoke(this);
            this.motionFrameOfReferencePlacement = false;
        }

        public static /* synthetic */ void placeRelativeWithLayer$default(PlacementScope placementScope, Placeable placeable, int i10, int i11, GraphicsLayer graphicsLayer, float f, int i12, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: placeRelativeWithLayer");
            }
            if ((i12 & 8) != 0) {
                f = 0.0f;
            }
            placementScope.placeRelativeWithLayer(placeable, i10, i11, graphicsLayer, f);
        }

        /* JADX INFO: renamed from: placeRelativeWithLayer-aW-9-wM$default, reason: not valid java name */
        public static /* synthetic */ void m5614placeRelativeWithLayeraW9wM$default(PlacementScope placementScope, Placeable placeable, long j10, GraphicsLayer graphicsLayer, float f, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: placeRelativeWithLayer-aW-9-wM");
            }
            if ((i10 & 4) != 0) {
                f = 0.0f;
            }
            placementScope.m5624placeRelativeWithLayeraW9wM(placeable, j10, graphicsLayer, f);
        }

        public static /* synthetic */ void placeWithLayer$default(PlacementScope placementScope, Placeable placeable, int i10, int i11, GraphicsLayer graphicsLayer, float f, int i12, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: placeWithLayer");
            }
            if ((i12 & 8) != 0) {
                f = 0.0f;
            }
            placementScope.placeWithLayer(placeable, i10, i11, graphicsLayer, f);
        }

        /* JADX INFO: renamed from: placeWithLayer-aW-9-wM$default, reason: not valid java name */
        public static /* synthetic */ void m5616placeWithLayeraW9wM$default(PlacementScope placementScope, Placeable placeable, long j10, GraphicsLayer graphicsLayer, float f, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: placeWithLayer-aW-9-wM");
            }
            if ((i10 & 4) != 0) {
                f = 0.0f;
            }
            placementScope.m5626placeWithLayeraW9wM(placeable, j10, graphicsLayer, f);
        }

        /* JADX INFO: renamed from: placeApparentToRealOffset-aW-9-wM$ui_release, reason: not valid java name */
        public final void m5619placeApparentToRealOffsetaW9wM$ui_release(Placeable placeable, long j10, float f, c cVar) {
            placeable.mo5544placeAtf8xVGno(a.d(this, placeable, placeable, j10), f, cVar);
        }

        /* JADX INFO: renamed from: placeWithLayer-aW-9-wM, reason: not valid java name */
        public final void m5626placeWithLayeraW9wM(Placeable placeable, long j10, GraphicsLayer graphicsLayer, float f) {
            placeable.mo5608placeAtf8xVGno(a.d(this, placeable, placeable, j10), f, graphicsLayer);
        }

        public final void placeWithLayer(Placeable placeable, int i10, int i11, GraphicsLayer graphicsLayer, float f) {
            placeable.mo5608placeAtf8xVGno(a.d(this, placeable, placeable, IntOffset.m6961constructorimpl((((long) i11) & 4294967295L) | (((long) i10) << 32))), f, graphicsLayer);
        }

        /* JADX INFO: renamed from: placeAutoMirrored-aW-9-wM$ui_release, reason: not valid java name */
        public final void m5620placeAutoMirroredaW9wM$ui_release(Placeable placeable, long j10, float f, GraphicsLayer graphicsLayer) {
            if (getParentLayoutDirection() == LayoutDirection.Ltr || getParentWidth() == 0) {
                placeable.mo5608placeAtf8xVGno(a.d(this, placeable, placeable, j10), f, graphicsLayer);
                return;
            }
            int parentWidth = (getParentWidth() - placeable.getWidth()) - IntOffset.m6967getXimpl(j10);
            placeable.mo5608placeAtf8xVGno(a.d(this, placeable, placeable, IntOffset.m6961constructorimpl((((long) IntOffset.m6968getYimpl(j10)) & 4294967295L) | (((long) parentWidth) << 32))), f, graphicsLayer);
        }

        /* JADX INFO: renamed from: placeRelativeWithLayer-aW-9-wM, reason: not valid java name */
        public final void m5624placeRelativeWithLayeraW9wM(Placeable placeable, long j10, GraphicsLayer graphicsLayer, float f) {
            if (getParentLayoutDirection() == LayoutDirection.Ltr || getParentWidth() == 0) {
                placeable.mo5608placeAtf8xVGno(a.d(this, placeable, placeable, j10), f, graphicsLayer);
                return;
            }
            int parentWidth = (getParentWidth() - placeable.getWidth()) - IntOffset.m6967getXimpl(j10);
            placeable.mo5608placeAtf8xVGno(a.d(this, placeable, placeable, IntOffset.m6961constructorimpl((((long) IntOffset.m6968getYimpl(j10)) & 4294967295L) | (((long) parentWidth) << 32))), f, graphicsLayer);
        }

        public final void placeRelativeWithLayer(Placeable placeable, int i10, int i11, GraphicsLayer graphicsLayer, float f) {
            long jM6961constructorimpl = IntOffset.m6961constructorimpl((((long) i10) << 32) | (((long) i11) & 4294967295L));
            if (getParentLayoutDirection() == LayoutDirection.Ltr || getParentWidth() == 0) {
                placeable.mo5608placeAtf8xVGno(a.d(this, placeable, placeable, jM6961constructorimpl), f, graphicsLayer);
            } else {
                placeable.mo5608placeAtf8xVGno(a.d(this, placeable, placeable, IntOffset.m6961constructorimpl((((long) ((getParentWidth() - placeable.getWidth()) - IntOffset.m6967getXimpl(jM6961constructorimpl))) << 32) | (((long) IntOffset.m6968getYimpl(jM6961constructorimpl)) & 4294967295L))), f, graphicsLayer);
            }
        }
    }
}
