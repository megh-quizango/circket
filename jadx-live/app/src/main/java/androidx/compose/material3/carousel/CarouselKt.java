package androidx.compose.material3.carousel;

import androidx.annotation.VisibleForTesting;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.layout.LayoutModifierKt;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.LayoutDirection;
import d9.r0;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.s;
import kotlin.jvm.internal.t;
import s9.a;
import s9.c;
import s9.f;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class CarouselKt {

    /* JADX INFO: renamed from: androidx.compose.material3.carousel.CarouselKt$carouselItem$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class AnonymousClass1 extends t implements f {
        final /* synthetic */ CarouselItemInfoImpl $carouselItemInfo;
        final /* synthetic */ Shape $clipShape;
        final /* synthetic */ int $index;
        final /* synthetic */ CarouselState $state;
        final /* synthetic */ a $strategy;

        /* JADX INFO: renamed from: androidx.compose.material3.carousel.CarouselKt$carouselItem$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
        public static final class C01031 extends t implements c {
            public static final C01031 INSTANCE = new C01031();

            public C01031() {
                super(1);
            }

            public final void invoke(Placeable.PlacementScope placementScope) {
            }

            @Override // s9.c
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Placeable.PlacementScope) obj);
                return r0.f1833a;
            }
        }

        /* JADX INFO: renamed from: androidx.compose.material3.carousel.CarouselKt$carouselItem$1$2, reason: invalid class name */
        /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
        public static final class AnonymousClass2 extends t implements c {
            final /* synthetic */ CarouselItemInfoImpl $carouselItemInfo;
            final /* synthetic */ Shape $clipShape;
            final /* synthetic */ int $index;
            final /* synthetic */ boolean $isRtl;
            final /* synthetic */ boolean $isVertical;
            final /* synthetic */ Placeable $placeable;
            final /* synthetic */ CarouselState $state;
            final /* synthetic */ Strategy $strategyResult;

            /* JADX INFO: renamed from: androidx.compose.material3.carousel.CarouselKt$carouselItem$1$2$1, reason: invalid class name and collision with other inner class name */
            /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
            public static final class C01041 extends t implements c {
                final /* synthetic */ CarouselItemInfoImpl $carouselItemInfo;
                final /* synthetic */ Shape $clipShape;
                final /* synthetic */ int $index;
                final /* synthetic */ boolean $isRtl;
                final /* synthetic */ boolean $isVertical;
                final /* synthetic */ CarouselState $state;
                final /* synthetic */ Strategy $strategyResult;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C01041(CarouselState carouselState, Strategy strategy, int i10, boolean z10, CarouselItemInfoImpl carouselItemInfoImpl, Shape shape, boolean z11) {
                    super(1);
                    this.$state = carouselState;
                    this.$strategyResult = strategy;
                    this.$index = i10;
                    this.$isVertical = z10;
                    this.$carouselItemInfo = carouselItemInfoImpl;
                    this.$clipShape = shape;
                    this.$isRtl = z11;
                }

                @Override // s9.c
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((GraphicsLayerScope) obj);
                    return r0.f1833a;
                }

                public final void invoke(GraphicsLayerScope graphicsLayerScope) {
                    float fCalculateCurrentScrollOffset = CarouselKt.calculateCurrentScrollOffset(this.$state, this.$strategyResult);
                    float fCalculateMaxScrollOffset = CarouselKt.calculateMaxScrollOffset(this.$state, this.$strategyResult);
                    KeylineList keylineListForScrollOffset$material3_release$default = Strategy.getKeylineListForScrollOffset$material3_release$default(this.$strategyResult, fCalculateCurrentScrollOffset, fCalculateMaxScrollOffset, false, 4, null);
                    KeylineList keylineListForScrollOffset$material3_release = this.$strategyResult.getKeylineListForScrollOffset$material3_release(fCalculateCurrentScrollOffset, fCalculateMaxScrollOffset, true);
                    float itemMainAxisSize = ((this.$strategyResult.getItemMainAxisSize() / 2.0f) + (this.$index * (this.$strategyResult.getItemSpacing() + this.$strategyResult.getItemMainAxisSize()))) - fCalculateCurrentScrollOffset;
                    Keyline keylineBefore = keylineListForScrollOffset$material3_release$default.getKeylineBefore(itemMainAxisSize);
                    Keyline keylineAfter = keylineListForScrollOffset$material3_release$default.getKeylineAfter(itemMainAxisSize);
                    Keyline keylineLerp = KeylineListKt.lerp(keylineBefore, keylineAfter, CarouselKt.getProgress(keylineBefore, keylineAfter, itemMainAxisSize));
                    boolean zB = s.b(keylineBefore, keylineAfter);
                    float fM3954getHeightimpl = (this.$isVertical ? Size.m3954getHeightimpl(graphicsLayerScope.mo4326getSizeNHjbRc()) : this.$strategyResult.getItemMainAxisSize()) / 2.0f;
                    float itemMainAxisSize2 = (this.$isVertical ? this.$strategyResult.getItemMainAxisSize() : Size.m3954getHeightimpl(graphicsLayerScope.mo4326getSizeNHjbRc())) / 2.0f;
                    float fM3957getWidthimpl = (this.$isVertical ? Size.m3957getWidthimpl(graphicsLayerScope.mo4326getSizeNHjbRc()) : keylineLerp.getSize()) / 2.0f;
                    float size = (this.$isVertical ? keylineLerp.getSize() : Size.m3954getHeightimpl(graphicsLayerScope.mo4326getSizeNHjbRc())) / 2.0f;
                    Rect rect = new Rect(fM3954getHeightimpl - fM3957getWidthimpl, itemMainAxisSize2 - size, fM3954getHeightimpl + fM3957getWidthimpl, itemMainAxisSize2 + size);
                    this.$carouselItemInfo.setSizeState(keylineLerp.getSize());
                    CarouselItemInfoImpl carouselItemInfoImpl = this.$carouselItemInfo;
                    Iterator<Keyline> it = keylineListForScrollOffset$material3_release.iterator();
                    if (!it.hasNext()) {
                        throw new NoSuchElementException();
                    }
                    Keyline next = it.next();
                    if (it.hasNext()) {
                        float size2 = next.getSize();
                        do {
                            Keyline next2 = it.next();
                            float size3 = next2.getSize();
                            if (Float.compare(size2, size3) > 0) {
                                next = next2;
                                size2 = size3;
                            }
                        } while (it.hasNext());
                    }
                    carouselItemInfoImpl.setMinSizeState(next.getSize());
                    this.$carouselItemInfo.setMaxSizeState(keylineListForScrollOffset$material3_release.getFirstFocal().getSize());
                    this.$carouselItemInfo.setMaskRectState(rect);
                    graphicsLayerScope.setClip(!rect.equals(new Rect(0.0f, 0.0f, Size.m3957getWidthimpl(graphicsLayerScope.mo4326getSizeNHjbRc()), Size.m3954getHeightimpl(graphicsLayerScope.mo4326getSizeNHjbRc()))));
                    graphicsLayerScope.setShape(this.$clipShape);
                    float offset = keylineLerp.getOffset() - itemMainAxisSize;
                    if (zB) {
                        offset += (itemMainAxisSize - keylineLerp.getUnadjustedOffset()) / keylineLerp.getSize();
                    }
                    if (this.$isVertical) {
                        graphicsLayerScope.setTranslationY(offset);
                        return;
                    }
                    if (this.$isRtl) {
                        offset = -offset;
                    }
                    graphicsLayerScope.setTranslationX(offset);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(Placeable placeable, CarouselState carouselState, Strategy strategy, int i10, boolean z10, CarouselItemInfoImpl carouselItemInfoImpl, Shape shape, boolean z11) {
                super(1);
                this.$placeable = placeable;
                this.$state = carouselState;
                this.$strategyResult = strategy;
                this.$index = i10;
                this.$isVertical = z10;
                this.$carouselItemInfo = carouselItemInfoImpl;
                this.$clipShape = shape;
                this.$isRtl = z11;
            }

            @Override // s9.c
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Placeable.PlacementScope) obj);
                return r0.f1833a;
            }

            public final void invoke(Placeable.PlacementScope placementScope) {
                Placeable.PlacementScope.placeWithLayer$default(placementScope, this.$placeable, 0, 0, 0.0f, new C01041(this.$state, this.$strategyResult, this.$index, this.$isVertical, this.$carouselItemInfo, this.$clipShape, this.$isRtl), 4, (Object) null);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(a aVar, CarouselState carouselState, int i10, CarouselItemInfoImpl carouselItemInfoImpl, Shape shape) {
            super(3);
            this.$strategy = aVar;
            this.$state = carouselState;
            this.$index = i10;
            this.$carouselItemInfo = carouselItemInfoImpl;
            this.$clipShape = shape;
        }

        @Override // s9.f
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return m2653invoke3p2s80s((MeasureScope) obj, (Measurable) obj2, ((Constraints) obj3).m6798unboximpl());
        }

        /* JADX INFO: renamed from: invoke-3p2s80s, reason: not valid java name */
        public final MeasureResult m2653invoke3p2s80s(MeasureScope measureScope, Measurable measurable, long j10) {
            Strategy strategy = (Strategy) this.$strategy.invoke();
            if (!strategy.isValid()) {
                return MeasureScope.layout$default(measureScope, 0, 0, null, C01031.INSTANCE, 4, null);
            }
            boolean z10 = this.$state.getPagerState$material3_release().getLayoutInfo().getOrientation() == Orientation.Vertical;
            boolean z11 = measureScope.getLayoutDirection() == LayoutDirection.Rtl;
            float itemMainAxisSize = strategy.getItemMainAxisSize();
            Placeable placeableMo5543measureBRTryo0 = measurable.mo5543measureBRTryo0(z10 ? Constraints.m6781copyZbe2FdA(j10, Constraints.m6794getMinWidthimpl(j10), Constraints.m6792getMaxWidthimpl(j10), u9.c.b(itemMainAxisSize), u9.c.b(itemMainAxisSize)) : Constraints.m6781copyZbe2FdA(j10, u9.c.b(itemMainAxisSize), u9.c.b(itemMainAxisSize), Constraints.m6793getMinHeightimpl(j10), Constraints.m6791getMaxHeightimpl(j10)));
            return MeasureScope.layout$default(measureScope, placeableMo5543measureBRTryo0.getWidth(), placeableMo5543measureBRTryo0.getHeight(), null, new AnonymousClass2(placeableMo5543measureBRTryo0, this.$state, strategy, this.$index, z10, this.$carouselItemInfo, this.$clipShape, z11), 4, null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x02a3  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x02b1  */
    /* JADX WARN: Removed duplicated region for block: B:148:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0107  */
    @androidx.compose.runtime.Composable
    @androidx.compose.runtime.ComposableInferredTarget(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    /* JADX INFO: renamed from: Carousel-V-95POc, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m2650CarouselV95POc(androidx.compose.material3.carousel.CarouselState r32, androidx.compose.foundation.gestures.Orientation r33, s9.e r34, androidx.compose.foundation.layout.PaddingValues r35, int r36, androidx.compose.ui.Modifier r37, float r38, androidx.compose.foundation.gestures.TargetedFlingBehavior r39, s9.g r40, androidx.compose.runtime.Composer r41, int r42, int r43) {
        /*
            Method dump skipped, instruction units count: 706
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.carousel.CarouselKt.m2650CarouselV95POc(androidx.compose.material3.carousel.CarouselState, androidx.compose.foundation.gestures.Orientation, s9.e, androidx.compose.foundation.layout.PaddingValues, int, androidx.compose.ui.Modifier, float, androidx.compose.foundation.gestures.TargetedFlingBehavior, s9.g, androidx.compose.runtime.Composer, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01f6  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0250  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x025e  */
    /* JADX WARN: Removed duplicated region for block: B:160:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00f9  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @androidx.compose.runtime.Composable
    @androidx.compose.material3.ExperimentalMaterial3Api
    @androidx.compose.runtime.ComposableInferredTarget(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    /* JADX INFO: renamed from: HorizontalMultiBrowseCarousel-zCIJ0Nk, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m2651HorizontalMultiBrowseCarouselzCIJ0Nk(androidx.compose.material3.carousel.CarouselState r24, float r25, androidx.compose.ui.Modifier r26, float r27, androidx.compose.foundation.gestures.TargetedFlingBehavior r28, float r29, float r30, androidx.compose.foundation.layout.PaddingValues r31, s9.g r32, androidx.compose.runtime.Composer r33, int r34, int r35) {
        /*
            Method dump skipped, instruction units count: 626
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.carousel.CarouselKt.m2651HorizontalMultiBrowseCarouselzCIJ0Nk(androidx.compose.material3.carousel.CarouselState, float, androidx.compose.ui.Modifier, float, androidx.compose.foundation.gestures.TargetedFlingBehavior, float, float, androidx.compose.foundation.layout.PaddingValues, s9.g, androidx.compose.runtime.Composer, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:122:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x010b  */
    @androidx.compose.runtime.Composable
    @androidx.compose.material3.ExperimentalMaterial3Api
    @androidx.compose.runtime.ComposableInferredTarget(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    /* JADX INFO: renamed from: HorizontalUncontainedCarousel-9QcgTRs, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m2652HorizontalUncontainedCarousel9QcgTRs(androidx.compose.material3.carousel.CarouselState r21, float r22, androidx.compose.ui.Modifier r23, float r24, androidx.compose.foundation.gestures.TargetedFlingBehavior r25, androidx.compose.foundation.layout.PaddingValues r26, s9.g r27, androidx.compose.runtime.Composer r28, int r29, int r30) {
        /*
            Method dump skipped, instruction units count: 444
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.carousel.CarouselKt.m2652HorizontalUncontainedCarousel9QcgTRs(androidx.compose.material3.carousel.CarouselState, float, androidx.compose.ui.Modifier, float, androidx.compose.foundation.gestures.TargetedFlingBehavior, androidx.compose.foundation.layout.PaddingValues, s9.g, androidx.compose.runtime.Composer, int, int):void");
    }

    @Composable
    private static final float calculateAfterContentPadding(PaddingValues paddingValues, Orientation orientation, Composer composer, int i10) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1018496720, i10, -1, "androidx.compose.material3.carousel.calculateAfterContentPadding (Carousel.kt:353)");
        }
        composer.startReplaceGroup(-587616383);
        float fMo643calculateBottomPaddingD9Ej5fM = orientation == Orientation.Vertical ? paddingValues.mo643calculateBottomPaddingD9Ej5fM() : PaddingKt.calculateEndPadding(paddingValues, (LayoutDirection) composer.consume(CompositionLocalsKt.getLocalLayoutDirection()));
        composer.endReplaceGroup();
        float fMo374toPx0680j_4 = ((Density) composer.consume(CompositionLocalsKt.getLocalDensity())).mo374toPx0680j_4(fMo643calculateBottomPaddingD9Ej5fM);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return fMo374toPx0680j_4;
    }

    @Composable
    private static final float calculateBeforeContentPadding(PaddingValues paddingValues, Orientation orientation, Composer composer, int i10) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1896839347, i10, -1, "androidx.compose.material3.carousel.calculateBeforeContentPadding (Carousel.kt:341)");
        }
        composer.startReplaceGroup(295830617);
        float fMo646calculateTopPaddingD9Ej5fM = orientation == Orientation.Vertical ? paddingValues.mo646calculateTopPaddingD9Ej5fM() : PaddingKt.calculateStartPadding(paddingValues, (LayoutDirection) composer.consume(CompositionLocalsKt.getLocalLayoutDirection()));
        composer.endReplaceGroup();
        float fMo374toPx0680j_4 = ((Density) composer.consume(CompositionLocalsKt.getLocalDensity())).mo374toPx0680j_4(fMo646calculateTopPaddingD9Ej5fM);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return fMo374toPx0680j_4;
    }

    public static final float calculateCurrentScrollOffset(CarouselState carouselState, Strategy strategy) {
        float itemSpacing = strategy.getItemSpacing() + strategy.getItemMainAxisSize();
        return ((carouselState.getPagerState$material3_release().getCurrentPageOffsetFraction() * itemSpacing) + (carouselState.getPagerState$material3_release().getCurrentPage() * itemSpacing)) - KeylineSnapPositionKt.getSnapPositionOffset(strategy, carouselState.getPagerState$material3_release().getCurrentPage(), carouselState.getPagerState$material3_release().getPageCount());
    }

    @VisibleForTesting
    public static final float calculateMaxScrollOffset(CarouselState carouselState, Strategy strategy) {
        float pageCount = carouselState.getPagerState$material3_release().getPageCount();
        float fA = a5.a.a(pageCount, 1, strategy.getItemSpacing(), strategy.getItemMainAxisSize() * pageCount) - strategy.getAvailableSpace();
        if (fA < 0.0f) {
            return 0.0f;
        }
        return fA;
    }

    public static final Modifier carouselItem(Modifier modifier, int i10, CarouselState carouselState, a aVar, CarouselItemInfoImpl carouselItemInfoImpl, Shape shape) {
        return LayoutModifierKt.layout(modifier, new AnonymousClass1(aVar, carouselState, i10, carouselItemInfoImpl, shape));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float getProgress(Keyline keyline, Keyline keyline2, float f) {
        if (s.b(keyline, keyline2)) {
            return 1.0f;
        }
        return (f - keyline.getUnadjustedOffset()) / (keyline2.getUnadjustedOffset() - keyline.getUnadjustedOffset());
    }
}
