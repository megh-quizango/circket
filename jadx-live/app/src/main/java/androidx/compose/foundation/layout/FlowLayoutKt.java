package androidx.compose.foundation.layout;

import androidx.collection.IntIntPair;
import androidx.collection.IntObjectMapKt;
import androidx.collection.MutableIntList;
import androidx.collection.MutableIntObjectMap;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.CrossAxisAlignment;
import androidx.compose.foundation.layout.FlowLayoutBuildingBlocks;
import androidx.compose.foundation.layout.FlowLayoutOverflow;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.IntrinsicMeasurable;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.MultiContentMeasurePolicy;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Constraints;
import androidx.media3.exoplayer.RendererCapabilities;
import d9.r0;
import e9.c0;
import e9.m0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l0;
import kotlin.jvm.internal.s;
import kotlin.jvm.internal.t;
import s9.c;
import s9.e;
import s9.f;
import y9.h;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class FlowLayoutKt {
    private static final CrossAxisAlignment CROSS_AXIS_ALIGNMENT_START;
    private static final CrossAxisAlignment CROSS_AXIS_ALIGNMENT_TOP;

    /* JADX INFO: renamed from: androidx.compose.foundation.layout.FlowLayoutKt$FlowColumn$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class AnonymousClass1 extends t implements e {
        final /* synthetic */ int $$changed;
        final /* synthetic */ int $$default;
        final /* synthetic */ f $content;
        final /* synthetic */ Arrangement.Horizontal $horizontalArrangement;
        final /* synthetic */ int $maxItemsInEachColumn;
        final /* synthetic */ int $maxLines;
        final /* synthetic */ Modifier $modifier;
        final /* synthetic */ FlowColumnOverflow $overflow;
        final /* synthetic */ Arrangement.Vertical $verticalArrangement;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Modifier modifier, Arrangement.Vertical vertical, Arrangement.Horizontal horizontal, int i10, int i11, FlowColumnOverflow flowColumnOverflow, f fVar, int i12, int i13) {
            super(2);
            this.$modifier = modifier;
            this.$verticalArrangement = vertical;
            this.$horizontalArrangement = horizontal;
            this.$maxItemsInEachColumn = i10;
            this.$maxLines = i11;
            this.$overflow = flowColumnOverflow;
            this.$content = fVar;
            this.$$changed = i12;
            this.$$default = i13;
        }

        @Override // s9.e
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((Composer) obj, ((Number) obj2).intValue());
            return r0.f1833a;
        }

        public final void invoke(Composer composer, int i10) {
            FlowLayoutKt.FlowColumn(this.$modifier, this.$verticalArrangement, this.$horizontalArrangement, this.$maxItemsInEachColumn, this.$maxLines, this.$overflow, this.$content, composer, RecomposeScopeImplKt.updateChangedFlags(this.$$changed | 1), this.$$default);
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.layout.FlowLayoutKt$FlowRow$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class C03511 extends t implements e {
        final /* synthetic */ int $$changed;
        final /* synthetic */ int $$default;
        final /* synthetic */ f $content;
        final /* synthetic */ Arrangement.Horizontal $horizontalArrangement;
        final /* synthetic */ int $maxItemsInEachRow;
        final /* synthetic */ int $maxLines;
        final /* synthetic */ Modifier $modifier;
        final /* synthetic */ FlowRowOverflow $overflow;
        final /* synthetic */ Arrangement.Vertical $verticalArrangement;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C03511(Modifier modifier, Arrangement.Horizontal horizontal, Arrangement.Vertical vertical, int i10, int i11, FlowRowOverflow flowRowOverflow, f fVar, int i12, int i13) {
            super(2);
            this.$modifier = modifier;
            this.$horizontalArrangement = horizontal;
            this.$verticalArrangement = vertical;
            this.$maxItemsInEachRow = i10;
            this.$maxLines = i11;
            this.$overflow = flowRowOverflow;
            this.$content = fVar;
            this.$$changed = i12;
            this.$$default = i13;
        }

        @Override // s9.e
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((Composer) obj, ((Number) obj2).intValue());
            return r0.f1833a;
        }

        public final void invoke(Composer composer, int i10) {
            FlowLayoutKt.FlowRow(this.$modifier, this.$horizontalArrangement, this.$verticalArrangement, this.$maxItemsInEachRow, this.$maxLines, this.$overflow, this.$content, composer, RecomposeScopeImplKt.updateChangedFlags(this.$$changed | 1), this.$$default);
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.layout.FlowLayoutKt$intrinsicCrossAxisSize$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class C03521 extends t implements f {
        final /* synthetic */ int[] $mainAxisSizes;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C03521(int[] iArr) {
            super(3);
            this.$mainAxisSizes = iArr;
        }

        @Override // s9.f
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return invoke((IntrinsicMeasurable) obj, ((Number) obj2).intValue(), ((Number) obj3).intValue());
        }

        public final Integer invoke(IntrinsicMeasurable intrinsicMeasurable, int i10, int i11) {
            return Integer.valueOf(this.$mainAxisSizes[i10]);
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.layout.FlowLayoutKt$intrinsicCrossAxisSize$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class AnonymousClass2 extends t implements f {
        final /* synthetic */ int[] $crossAxisSizes;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(int[] iArr) {
            super(3);
            this.$crossAxisSizes = iArr;
        }

        @Override // s9.f
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return invoke((IntrinsicMeasurable) obj, ((Number) obj2).intValue(), ((Number) obj3).intValue());
        }

        public final Integer invoke(IntrinsicMeasurable intrinsicMeasurable, int i10, int i11) {
            return Integer.valueOf(this.$crossAxisSizes[i10]);
        }
    }

    static {
        CrossAxisAlignment.Companion companion = CrossAxisAlignment.Companion;
        Alignment.Companion companion2 = Alignment.Companion;
        CROSS_AXIS_ALIGNMENT_TOP = companion.vertical$foundation_layout_release(companion2.getTop());
        CROSS_AXIS_ALIGNMENT_START = companion.horizontal$foundation_layout_release(companion2.getStart());
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x022d  */
    /* JADX WARN: Removed duplicated region for block: B:153:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0114  */
    @androidx.compose.runtime.Composable
    @androidx.compose.foundation.layout.ExperimentalLayoutApi
    @androidx.compose.runtime.ComposableInferredTarget(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void FlowColumn(androidx.compose.ui.Modifier r18, androidx.compose.foundation.layout.Arrangement.Vertical r19, androidx.compose.foundation.layout.Arrangement.Horizontal r20, int r21, int r22, androidx.compose.foundation.layout.FlowColumnOverflow r23, s9.f r24, androidx.compose.runtime.Composer r25, int r26, int r27) {
        /*
            Method dump skipped, instruction units count: 568
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.layout.FlowLayoutKt.FlowColumn(androidx.compose.ui.Modifier, androidx.compose.foundation.layout.Arrangement$Vertical, androidx.compose.foundation.layout.Arrangement$Horizontal, int, int, androidx.compose.foundation.layout.FlowColumnOverflow, s9.f, androidx.compose.runtime.Composer, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x022d  */
    /* JADX WARN: Removed duplicated region for block: B:153:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0114  */
    @androidx.compose.runtime.Composable
    @androidx.compose.foundation.layout.ExperimentalLayoutApi
    @androidx.compose.runtime.ComposableInferredTarget(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void FlowRow(androidx.compose.ui.Modifier r18, androidx.compose.foundation.layout.Arrangement.Horizontal r19, androidx.compose.foundation.layout.Arrangement.Vertical r20, int r21, int r22, androidx.compose.foundation.layout.FlowRowOverflow r23, s9.f r24, androidx.compose.runtime.Composer r25, int r26, int r27) {
        /*
            Method dump skipped, instruction units count: 568
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.layout.FlowLayoutKt.FlowRow(androidx.compose.ui.Modifier, androidx.compose.foundation.layout.Arrangement$Horizontal, androidx.compose.foundation.layout.Arrangement$Vertical, int, int, androidx.compose.foundation.layout.FlowRowOverflow, s9.f, androidx.compose.runtime.Composer, int, int):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: breakDownItems-di9J0FM, reason: not valid java name */
    public static final MeasureResult m618breakDownItemsdi9J0FM(MeasureScope measureScope, FlowLineMeasurePolicy flowLineMeasurePolicy, Iterator<? extends Measurable> it, float f, float f8, long j10, int i10, int i11, FlowLayoutOverflowState flowLayoutOverflowState) {
        int i12;
        FlowLayoutBuildingBlocks.WrapEllipsisInfo wrapEllipsisInfo;
        MutableIntObjectMap mutableIntObjectMap;
        int i13;
        int i14;
        MeasureScope measureScope2;
        FlowLineMeasurePolicy flowLineMeasurePolicy2;
        int[] iArr;
        int[] iArr2;
        long j11;
        int height;
        int width;
        int i15;
        MutableIntObjectMap mutableIntObjectMap2;
        int i16;
        MutableIntList mutableIntList;
        MutableIntList mutableIntList2;
        int i17;
        FlowLayoutBuildingBlocks.WrapEllipsisInfo wrapEllipsisInfo2;
        int i18;
        int i19;
        int i20;
        MeasureScope measureScope3 = measureScope;
        FlowLineMeasurePolicy flowLineMeasurePolicy3 = flowLineMeasurePolicy;
        Iterator<? extends Measurable> it2 = it;
        MutableVector mutableVector = new MutableVector(new MeasureResult[16], 0);
        int iM6792getMaxWidthimpl = Constraints.m6792getMaxWidthimpl(j10);
        int iM6794getMinWidthimpl = Constraints.m6794getMinWidthimpl(j10);
        int iM6791getMaxHeightimpl = Constraints.m6791getMaxHeightimpl(j10);
        MutableIntObjectMap mutableIntObjectMapMutableIntObjectMapOf = IntObjectMapKt.mutableIntObjectMapOf();
        ArrayList arrayList = new ArrayList();
        int iCeil = (int) Math.ceil(measureScope3.mo374toPx0680j_4(f));
        int iCeil2 = (int) Math.ceil(measureScope3.mo374toPx0680j_4(f8));
        long jM660constructorimpl = OrientationIndependentConstraints.m660constructorimpl(0, iM6792getMaxWidthimpl, 0, iM6791getMaxHeightimpl);
        long jM675toBoxConstraintsOenEA2s = OrientationIndependentConstraints.m675toBoxConstraintsOenEA2s(OrientationIndependentConstraints.m664copyyUG9Ft0$default(jM660constructorimpl, 0, 0, 0, 0, 14, null), flowLineMeasurePolicy3.isHorizontal() ? LayoutOrientation.Horizontal : LayoutOrientation.Vertical);
        l0 l0Var = new l0();
        FlowLineInfo flowLineInfo = it2 instanceof ContextualFlowItemIterator ? new FlowLineInfo(0, 0, measureScope3.mo371toDpu2uoSUM(iM6792getMaxWidthimpl), measureScope3.mo371toDpu2uoSUM(iM6791getMaxHeightimpl), null) : null;
        Measurable measurableSafeNext = !it2.hasNext() ? null : safeNext(it2, flowLineInfo);
        IntIntPair intIntPairM13boximpl = measurableSafeNext != null ? IntIntPair.m13boximpl(m619measureAndCacherqJ1uqs(measurableSafeNext, flowLineMeasurePolicy3, jM675toBoxConstraintsOenEA2s, new FlowLayoutKt$breakDownItems$nextSize$1$1(l0Var))) : null;
        Integer numValueOf = intIntPairM13boximpl != null ? Integer.valueOf(IntIntPair.m20getFirstimpl(intIntPairM13boximpl.m24unboximpl())) : null;
        Integer numValueOf2 = intIntPairM13boximpl != null ? Integer.valueOf(IntIntPair.m21getSecondimpl(intIntPairM13boximpl.m24unboximpl())) : null;
        Integer num = numValueOf;
        int i21 = 1;
        Measurable measurable = measurableSafeNext;
        k kVar = null;
        int i22 = 0;
        MutableIntList mutableIntList3 = new MutableIntList(i22, i21, kVar);
        MutableIntList mutableIntList4 = new MutableIntList(i22, i21, kVar);
        FlowLineInfo flowLineInfo2 = flowLineInfo;
        FlowLayoutBuildingBlocks flowLayoutBuildingBlocks = new FlowLayoutBuildingBlocks(i10, flowLayoutOverflowState, j10, i11, iCeil, iCeil2, null);
        FlowLayoutBuildingBlocks.WrapInfo wrapInfoM616getWrapInfoOpUlnko = flowLayoutBuildingBlocks.m616getWrapInfoOpUlnko(it2.hasNext(), 0, IntIntPair.m16constructorimpl(iM6792getMaxWidthimpl, iM6791getMaxHeightimpl), intIntPairM13boximpl, 0, 0, 0, false, false);
        if (wrapInfoM616getWrapInfoOpUlnko.isLastItemInContainer()) {
            wrapEllipsisInfo = flowLayoutBuildingBlocks.getWrapEllipsisInfo(wrapInfoM616getWrapInfoOpUlnko, intIntPairM13boximpl != null, -1, 0, iM6792getMaxWidthimpl, 0);
            i12 = iM6792getMaxWidthimpl;
        } else {
            i12 = iM6792getMaxWidthimpl;
            wrapEllipsisInfo = null;
        }
        Integer numValueOf3 = num;
        FlowLayoutBuildingBlocks.WrapEllipsisInfo wrapEllipsisInfo3 = wrapEllipsisInfo;
        FlowLayoutBuildingBlocks.WrapInfo wrapInfo = wrapInfoM616getWrapInfoOpUlnko;
        int i23 = 0;
        int i24 = iM6794getMinWidthimpl;
        Measurable measurableSafeNext2 = measurable;
        int i25 = 0;
        int i26 = 0;
        int i27 = 0;
        int i28 = 0;
        MutableIntList mutableIntList5 = mutableIntList3;
        int i29 = iM6791getMaxHeightimpl;
        int i30 = i12;
        int i31 = 0;
        while (!wrapInfo.isLastItemInContainer() && measurableSafeNext2 != null) {
            s.d(numValueOf3);
            int iIntValue = numValueOf3.intValue();
            s.d(numValueOf2);
            MutableIntList mutableIntList6 = mutableIntList4;
            int i32 = i12;
            int i33 = i26 + iIntValue;
            int iMax = Math.max(i31, numValueOf2.intValue());
            int i34 = i30 - iIntValue;
            int i35 = i25 + 1;
            int i36 = i24;
            flowLayoutOverflowState.setItemShown$foundation_layout_release(i35);
            arrayList.add(measurableSafeNext2);
            mutableIntObjectMapMutableIntObjectMapOf.set(i25, l0Var.f2480j);
            int i37 = i35 - i27;
            boolean z10 = i37 < i10;
            if (flowLineInfo2 != null) {
                if (z10) {
                    i15 = i37;
                    i18 = i23;
                } else {
                    i15 = i37;
                    i18 = i23 + 1;
                }
                int i38 = z10 ? i15 : 0;
                if (z10) {
                    int i39 = i34 - iCeil;
                    if (i39 < 0) {
                        i39 = 0;
                    }
                    i19 = i39;
                } else {
                    i19 = i32;
                }
                float fMo371toDpu2uoSUM = measureScope3.mo371toDpu2uoSUM(i19);
                if (z10) {
                    mutableIntObjectMap2 = mutableIntObjectMapMutableIntObjectMapOf;
                    i20 = i29;
                } else {
                    int i40 = (i29 - iMax) - iCeil2;
                    if (i40 < 0) {
                        i40 = 0;
                    }
                    mutableIntObjectMap2 = mutableIntObjectMapMutableIntObjectMapOf;
                    i20 = i40;
                }
                flowLineInfo2.m629update4j6BHR0$foundation_layout_release(i18, i38, fMo371toDpu2uoSUM, measureScope3.mo371toDpu2uoSUM(i20));
            } else {
                i15 = i37;
                mutableIntObjectMap2 = mutableIntObjectMapMutableIntObjectMapOf;
            }
            measurableSafeNext2 = !it2.hasNext() ? null : safeNext(it2, flowLineInfo2);
            IntIntPair intIntPairM13boximpl2 = null;
            l0Var.f2480j = null;
            IntIntPair intIntPairM13boximpl3 = measurableSafeNext2 != null ? IntIntPair.m13boximpl(m619measureAndCacherqJ1uqs(measurableSafeNext2, flowLineMeasurePolicy3, jM675toBoxConstraintsOenEA2s, new FlowLayoutKt$breakDownItems$1$1(l0Var))) : null;
            Integer numValueOf4 = intIntPairM13boximpl3 != null ? Integer.valueOf(IntIntPair.m20getFirstimpl(intIntPairM13boximpl3.m24unboximpl()) + iCeil) : null;
            numValueOf2 = intIntPairM13boximpl3 != null ? Integer.valueOf(IntIntPair.m21getSecondimpl(intIntPairM13boximpl3.m24unboximpl())) : null;
            boolean zHasNext = it2.hasNext();
            int i41 = i23;
            long jM16constructorimpl = IntIntPair.m16constructorimpl(i34, i29);
            if (intIntPairM13boximpl3 != null) {
                s.d(numValueOf4);
                int iIntValue2 = numValueOf4.intValue();
                s.d(numValueOf2);
                intIntPairM13boximpl2 = IntIntPair.m13boximpl(IntIntPair.m16constructorimpl(iIntValue2, numValueOf2.intValue()));
            }
            FlowLayoutBuildingBlocks.WrapInfo wrapInfoM616getWrapInfoOpUlnko2 = flowLayoutBuildingBlocks.m616getWrapInfoOpUlnko(zHasNext, i15, jM16constructorimpl, intIntPairM13boximpl2, i41, i28, iMax, false, false);
            if (wrapInfoM616getWrapInfoOpUlnko2.isLastItemInLine()) {
                int iMin = Math.min(Math.max(i36, i33), i32);
                int i42 = i28 + iMax;
                FlowLayoutBuildingBlocks.WrapEllipsisInfo wrapEllipsisInfo4 = flowLayoutBuildingBlocks.getWrapEllipsisInfo(wrapInfoM616getWrapInfoOpUlnko2, intIntPairM13boximpl3 != null, i41, i42, i34, i15);
                mutableIntList = mutableIntList6;
                mutableIntList.add(iMax);
                int i43 = (iM6791getMaxHeightimpl - i42) - iCeil2;
                MutableIntList mutableIntList7 = mutableIntList5;
                mutableIntList7.add(i35);
                i23 = i41 + 1;
                numValueOf3 = numValueOf4 != null ? Integer.valueOf(numValueOf4.intValue() - iCeil) : null;
                i30 = i32;
                i32 = i30;
                i27 = i35;
                i28 = i42 + iCeil2;
                i17 = 0;
                i16 = iMin;
                i29 = i43;
                wrapEllipsisInfo2 = wrapEllipsisInfo4;
                mutableIntList2 = mutableIntList7;
                i33 = 0;
            } else {
                i16 = i36;
                mutableIntList = mutableIntList6;
                mutableIntList2 = mutableIntList5;
                numValueOf3 = numValueOf4;
                i30 = i34;
                i23 = i41;
                i17 = iMax;
                wrapEllipsisInfo2 = wrapEllipsisInfo3;
            }
            wrapEllipsisInfo3 = wrapEllipsisInfo2;
            mutableIntList5 = mutableIntList2;
            i31 = i17;
            i24 = i16;
            i25 = i35;
            wrapInfo = wrapInfoM616getWrapInfoOpUlnko2;
            it2 = it;
            mutableIntList4 = mutableIntList;
            mutableIntObjectMapMutableIntObjectMapOf = mutableIntObjectMap2;
            i26 = i33;
            i12 = i32;
        }
        MutableIntObjectMap mutableIntObjectMap3 = mutableIntObjectMapMutableIntObjectMapOf;
        int i44 = i24;
        MutableIntList mutableIntList8 = mutableIntList4;
        MutableIntList mutableIntList9 = mutableIntList5;
        if (wrapEllipsisInfo3 != null) {
            arrayList.add(wrapEllipsisInfo3.getEllipsis());
            mutableIntObjectMap = mutableIntObjectMap3;
            mutableIntObjectMap.set(arrayList.size() - 1, wrapEllipsisInfo3.getPlaceable());
            int i45 = mutableIntList9._size - 1;
            if (wrapEllipsisInfo3.getPlaceEllipsisOnLastContentLine()) {
                int size = mutableIntList9.getSize() - 1;
                mutableIntList8.set(i45, Math.max(mutableIntList8.get(i45), IntIntPair.m21getSecondimpl(wrapEllipsisInfo3.m617getEllipsisSizeOO21N7I())));
                mutableIntList9.set(size, mutableIntList9.last() + 1);
            } else {
                mutableIntList8.add(IntIntPair.m21getSecondimpl(wrapEllipsisInfo3.m617getEllipsisSizeOO21N7I()));
                mutableIntList9.add(mutableIntList9.last() + 1);
            }
        } else {
            mutableIntObjectMap = mutableIntObjectMap3;
        }
        int size2 = arrayList.size();
        Placeable[] placeableArr = new Placeable[size2];
        for (int i46 = 0; i46 < size2; i46++) {
            placeableArr[i46] = mutableIntObjectMap.get(i46);
        }
        int size3 = mutableIntList9.getSize();
        int[] iArr3 = new int[size3];
        for (int i47 = 0; i47 < size3; i47++) {
            iArr3[i47] = 0;
        }
        int size4 = mutableIntList9.getSize();
        int[] iArr4 = new int[size4];
        for (int i48 = 0; i48 < size4; i48++) {
            iArr4[i48] = 0;
        }
        int[] iArr5 = mutableIntList9.content;
        int i49 = mutableIntList9._size;
        int iMax2 = i44;
        int i50 = 0;
        int i51 = 0;
        int i52 = 0;
        while (i51 < i49) {
            int i53 = iArr5[i51];
            MutableIntList mutableIntList10 = mutableIntList8;
            int i54 = mutableIntList10.get(i51);
            FlowLineMeasurePolicy flowLineMeasurePolicy4 = flowLineMeasurePolicy3;
            ArrayList arrayList2 = arrayList;
            MeasureResult measureResultMeasure = RowColumnMeasurePolicyKt.measure(flowLineMeasurePolicy4, iMax2, Constraints.m6793getMinHeightimpl(jM660constructorimpl), Constraints.m6792getMaxWidthimpl(jM660constructorimpl), i54, iCeil, measureScope3, arrayList2, placeableArr, i50, i53, iArr3, i51);
            if (flowLineMeasurePolicy.isHorizontal()) {
                height = measureResultMeasure.getWidth();
                width = measureResultMeasure.getHeight();
            } else {
                height = measureResultMeasure.getHeight();
                width = measureResultMeasure.getWidth();
            }
            iArr4[i51] = width;
            i52 += width;
            iMax2 = Math.max(iMax2, height);
            mutableVector.add(measureResultMeasure);
            i51++;
            arrayList = arrayList2;
            i50 = i53;
            mutableIntList8 = mutableIntList10;
            measureScope3 = measureScope;
            flowLineMeasurePolicy3 = flowLineMeasurePolicy;
        }
        if (mutableVector.isEmpty()) {
            i13 = 0;
            i14 = 0;
            measureScope2 = measureScope;
            flowLineMeasurePolicy2 = flowLineMeasurePolicy;
            j11 = j10;
            iArr = iArr3;
            iArr2 = iArr4;
        } else {
            i13 = iMax2;
            i14 = i52;
            measureScope2 = measureScope;
            flowLineMeasurePolicy2 = flowLineMeasurePolicy;
            iArr = iArr3;
            iArr2 = iArr4;
            j11 = j10;
        }
        return m620placeHelperBmaY500(measureScope2, j11, i13, i14, iArr2, mutableVector, flowLineMeasurePolicy2, iArr);
    }

    @Composable
    public static final MeasurePolicy columnMeasurementHelper(Arrangement.Vertical vertical, Arrangement.Horizontal horizontal, int i10, Composer composer, int i11) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-2013098357, i11, -1, "androidx.compose.foundation.layout.columnMeasurementHelper (FlowLayout.kt:442)");
        }
        boolean z10 = ((((i11 & 14) ^ 6) > 4 && composer.changed(vertical)) || (i11 & 6) == 4) | ((((i11 & 112) ^ 48) > 32 && composer.changed(horizontal)) || (i11 & 48) == 32) | ((((i11 & 896) ^ RendererCapabilities.DECODER_SUPPORT_MASK) > 256 && composer.changed(i10)) || (i11 & RendererCapabilities.DECODER_SUPPORT_MASK) == 256);
        Object objRememberedValue = composer.rememberedValue();
        if (z10 || objRememberedValue == Composer.Companion.getEmpty()) {
            final FlowMeasurePolicy flowMeasurePolicy = new FlowMeasurePolicy(false, horizontal, vertical, vertical.mo579getSpacingD9Ej5fM(), CROSS_AXIS_ALIGNMENT_START, horizontal.mo579getSpacingD9Ej5fM(), i10, Integer.MAX_VALUE, FlowRowOverflow.Companion.getVisible().createOverflowState$foundation_layout_release(), null);
            objRememberedValue = new MeasurePolicy() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$columnMeasurementHelper$1$1
                @Override // androidx.compose.ui.layout.MeasurePolicy
                /* JADX INFO: renamed from: measure-3p2s80s */
                public final MeasureResult mo30measure3p2s80s(MeasureScope measureScope, List<? extends Measurable> list, long j10) {
                    return flowMeasurePolicy.mo641measure3p2s80s(measureScope, c0.c(list), j10);
                }
            };
            composer.updateRememberedValue(objRememberedValue);
        }
        MeasurePolicy measurePolicy = (MeasurePolicy) objRememberedValue;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return measurePolicy;
    }

    @Composable
    public static final MultiContentMeasurePolicy columnMeasurementMultiContentHelper(Arrangement.Vertical vertical, Arrangement.Horizontal horizontal, int i10, int i11, FlowLayoutOverflowState flowLayoutOverflowState, Composer composer, int i12) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(748776953, i12, -1, "androidx.compose.foundation.layout.columnMeasurementMultiContentHelper (FlowLayout.kt:474)");
        }
        boolean zChanged = ((((i12 & 14) ^ 6) > 4 && composer.changed(vertical)) || (i12 & 6) == 4) | ((((i12 & 112) ^ 48) > 32 && composer.changed(horizontal)) || (i12 & 48) == 32) | ((((i12 & 896) ^ RendererCapabilities.DECODER_SUPPORT_MASK) > 256 && composer.changed(i10)) || (i12 & RendererCapabilities.DECODER_SUPPORT_MASK) == 256) | ((((i12 & 7168) ^ 3072) > 2048 && composer.changed(i11)) || (i12 & 3072) == 2048) | composer.changed(flowLayoutOverflowState);
        Object objRememberedValue = composer.rememberedValue();
        if (zChanged || objRememberedValue == Composer.Companion.getEmpty()) {
            FlowMeasurePolicy flowMeasurePolicy = new FlowMeasurePolicy(false, horizontal, vertical, vertical.mo579getSpacingD9Ej5fM(), CROSS_AXIS_ALIGNMENT_START, horizontal.mo579getSpacingD9Ej5fM(), i10, i11, flowLayoutOverflowState, null);
            composer.updateRememberedValue(flowMeasurePolicy);
            objRememberedValue = flowMeasurePolicy;
        }
        FlowMeasurePolicy flowMeasurePolicy2 = (FlowMeasurePolicy) objRememberedValue;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return flowMeasurePolicy2;
    }

    public static final int crossAxisMin(IntrinsicMeasurable intrinsicMeasurable, boolean z10, int i10) {
        return z10 ? intrinsicMeasurable.minIntrinsicHeight(i10) : intrinsicMeasurable.minIntrinsicWidth(i10);
    }

    public static final CrossAxisAlignment getCROSS_AXIS_ALIGNMENT_START() {
        return CROSS_AXIS_ALIGNMENT_START;
    }

    public static final CrossAxisAlignment getCROSS_AXIS_ALIGNMENT_TOP() {
        return CROSS_AXIS_ALIGNMENT_TOP;
    }

    private static final long intrinsicCrossAxisSize(List<? extends IntrinsicMeasurable> list, int[] iArr, int[] iArr2, int i10, int i11, int i12, int i13, int i14, FlowLayoutOverflowState flowLayoutOverflowState) {
        return intrinsicCrossAxisSize(list, new C03521(iArr), new AnonymousClass2(iArr2), i10, i11, i12, i13, i14, flowLayoutOverflowState);
    }

    public static final int mainAxisMin(IntrinsicMeasurable intrinsicMeasurable, boolean z10, int i10) {
        return z10 ? intrinsicMeasurable.minIntrinsicWidth(i10) : intrinsicMeasurable.minIntrinsicHeight(i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int maxIntrinsicMainAxisSize(List<? extends IntrinsicMeasurable> list, f fVar, int i10, int i11, int i12) {
        int size = list.size();
        int i13 = 0;
        int iMax = 0;
        int i14 = 0;
        int i15 = 0;
        while (i13 < size) {
            int iIntValue = ((Number) fVar.invoke(list.get(i13), Integer.valueOf(i13), Integer.valueOf(i10))).intValue() + i11;
            int i16 = i13 + 1;
            if (i16 - i14 == i12 || i16 == list.size()) {
                iMax = Math.max(iMax, (i15 + iIntValue) - i11);
                i15 = 0;
                i14 = i13;
            } else {
                i15 += iIntValue;
            }
            i13 = i16;
        }
        return iMax;
    }

    /* JADX INFO: renamed from: measureAndCache-rqJ1uqs, reason: not valid java name */
    public static final long m619measureAndCacherqJ1uqs(Measurable measurable, FlowLineMeasurePolicy flowLineMeasurePolicy, long j10, c cVar) {
        FlowLayoutData flowLayoutData;
        if (RowColumnImplKt.getWeight(RowColumnImplKt.getRowColumnParentData(measurable)) == 0.0f) {
            RowColumnParentData rowColumnParentData = RowColumnImplKt.getRowColumnParentData(measurable);
            if (((rowColumnParentData == null || (flowLayoutData = rowColumnParentData.getFlowLayoutData()) == null) ? null : Float.valueOf(flowLayoutData.getFillCrossAxisFraction())) == null) {
                Placeable placeableMo5543measureBRTryo0 = measurable.mo5543measureBRTryo0(j10);
                cVar.invoke(placeableMo5543measureBRTryo0);
                return IntIntPair.m16constructorimpl(flowLineMeasurePolicy.mainAxisSize(placeableMo5543measureBRTryo0), flowLineMeasurePolicy.crossAxisSize(placeableMo5543measureBRTryo0));
            }
        }
        int iMainAxisMin = mainAxisMin(measurable, flowLineMeasurePolicy.isHorizontal(), Integer.MAX_VALUE);
        return IntIntPair.m16constructorimpl(iMainAxisMin, crossAxisMin(measurable, flowLineMeasurePolicy.isHorizontal(), iMainAxisMin));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int minIntrinsicMainAxisSize(List<? extends IntrinsicMeasurable> list, f fVar, f fVar2, int i10, int i11, int i12, int i13, int i14, FlowLayoutOverflowState flowLayoutOverflowState) {
        int i15 = i13;
        int i16 = i14;
        if (list.isEmpty()) {
            return 0;
        }
        int size = list.size();
        int[] iArr = new int[size];
        for (int i17 = 0; i17 < size; i17++) {
            iArr[i17] = 0;
        }
        int size2 = list.size();
        int[] iArr2 = new int[size2];
        for (int i18 = 0; i18 < size2; i18++) {
            iArr2[i18] = 0;
        }
        int size3 = list.size();
        for (int i19 = 0; i19 < size3; i19++) {
            IntrinsicMeasurable intrinsicMeasurable = list.get(i19);
            int iIntValue = ((Number) fVar.invoke(intrinsicMeasurable, Integer.valueOf(i19), Integer.valueOf(i10))).intValue();
            iArr[i19] = iIntValue;
            iArr2[i19] = ((Number) fVar2.invoke(intrinsicMeasurable, Integer.valueOf(i19), Integer.valueOf(iIntValue))).intValue();
        }
        List<? extends IntrinsicMeasurable> list2 = list;
        int i20 = Integer.MAX_VALUE;
        if (i16 != Integer.MAX_VALUE && i15 != Integer.MAX_VALUE) {
            i20 = i15 * i16;
        }
        int iMin = Math.min(i20 - (((i20 >= list2.size() || !(flowLayoutOverflowState.getType$foundation_layout_release() == FlowLayoutOverflow.OverflowType.ExpandIndicator || flowLayoutOverflowState.getType$foundation_layout_release() == FlowLayoutOverflow.OverflowType.ExpandOrCollapseIndicator)) && (i20 < list2.size() || i16 < flowLayoutOverflowState.getMinLinesToShowCollapse$foundation_layout_release() || flowLayoutOverflowState.getType$foundation_layout_release() != FlowLayoutOverflow.OverflowType.ExpandOrCollapseIndicator)) ? 0 : 1), list2.size());
        int i21 = 0;
        for (int i22 = 0; i22 < size; i22++) {
            i21 += iArr[i22];
        }
        int size4 = ((list2.size() - 1) * i11) + i21;
        if (size2 == 0) {
            throw new NoSuchElementException();
        }
        int iM20getFirstimpl = iArr2[0];
        y9.e it = new y9.f(1, size2 - 1).iterator();
        while (it.l) {
            int i23 = iArr2[it.nextInt()];
            if (iM20getFirstimpl < i23) {
                iM20getFirstimpl = i23;
            }
        }
        if (size == 0) {
            throw new NoSuchElementException();
        }
        int i24 = iArr[0];
        y9.e it2 = new y9.f(1, size - 1).iterator();
        while (it2.l) {
            int i25 = iArr[it2.nextInt()];
            if (i24 < i25) {
                i24 = i25;
            }
        }
        int i26 = i24;
        int i27 = size4;
        while (i26 <= i27 && iM20getFirstimpl != i10) {
            int i28 = (i26 + i27) / 2;
            long jIntrinsicCrossAxisSize = intrinsicCrossAxisSize(list2, iArr, iArr2, i28, i11, i12, i15, i16, flowLayoutOverflowState);
            iM20getFirstimpl = IntIntPair.m20getFirstimpl(jIntrinsicCrossAxisSize);
            int iM21getSecondimpl = IntIntPair.m21getSecondimpl(jIntrinsicCrossAxisSize);
            if (iM20getFirstimpl > i10 || iM21getSecondimpl < iMin) {
                i26 = i28 + 1;
                if (i26 > i27) {
                    return i26;
                }
            } else {
                if (iM20getFirstimpl >= i10) {
                    return i28;
                }
                i27 = i28 - 1;
            }
            list2 = list;
            i15 = i13;
            i16 = i14;
            size4 = i28;
        }
        return size4;
    }

    /* JADX INFO: renamed from: placeHelper-BmaY500, reason: not valid java name */
    public static final MeasureResult m620placeHelperBmaY500(MeasureScope measureScope, long j10, int i10, int i11, int[] iArr, MutableVector<MeasureResult> mutableVector, FlowLineMeasurePolicy flowLineMeasurePolicy, int[] iArr2) {
        int iC;
        int i12;
        int i13;
        boolean zIsHorizontal = flowLineMeasurePolicy.isHorizontal();
        Arrangement.Vertical verticalArrangement = flowLineMeasurePolicy.getVerticalArrangement();
        Arrangement.Horizontal horizontalArrangement = flowLineMeasurePolicy.getHorizontalArrangement();
        if (zIsHorizontal) {
            if (verticalArrangement == null) {
                throw new IllegalArgumentException("null verticalArrangement");
            }
            iC = h.c(((mutableVector.getSize() - 1) * measureScope.mo368roundToPx0680j_4(verticalArrangement.mo579getSpacingD9Ej5fM())) + i11, Constraints.m6793getMinHeightimpl(j10), Constraints.m6791getMaxHeightimpl(j10));
            verticalArrangement.arrange(measureScope, iC, iArr, iArr2);
        } else {
            if (horizontalArrangement == null) {
                throw new IllegalArgumentException("null horizontalArrangement");
            }
            int iC2 = h.c(((mutableVector.getSize() - 1) * measureScope.mo368roundToPx0680j_4(horizontalArrangement.mo579getSpacingD9Ej5fM())) + i11, Constraints.m6793getMinHeightimpl(j10), Constraints.m6791getMaxHeightimpl(j10));
            horizontalArrangement.arrange(measureScope, iC2, iArr, measureScope.getLayoutDirection(), iArr2);
            iC = iC2;
        }
        int iC3 = h.c(i10, Constraints.m6794getMinWidthimpl(j10), Constraints.m6792getMaxWidthimpl(j10));
        if (zIsHorizontal) {
            i13 = iC3;
            i12 = iC;
        } else {
            i12 = iC3;
            i13 = iC;
        }
        return MeasureScope.layout$default(measureScope, i13, i12, null, new FlowLayoutKt$placeHelper$5(mutableVector), 4, null);
    }

    @Composable
    public static final MeasurePolicy rowMeasurementHelper(Arrangement.Horizontal horizontal, Arrangement.Vertical vertical, int i10, Composer composer, int i11) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1479255111, i11, -1, "androidx.compose.foundation.layout.rowMeasurementHelper (FlowLayout.kt:379)");
        }
        boolean z10 = ((((i11 & 14) ^ 6) > 4 && composer.changed(horizontal)) || (i11 & 6) == 4) | ((((i11 & 112) ^ 48) > 32 && composer.changed(vertical)) || (i11 & 48) == 32) | ((((i11 & 896) ^ RendererCapabilities.DECODER_SUPPORT_MASK) > 256 && composer.changed(i10)) || (i11 & RendererCapabilities.DECODER_SUPPORT_MASK) == 256);
        Object objRememberedValue = composer.rememberedValue();
        if (z10 || objRememberedValue == Composer.Companion.getEmpty()) {
            final FlowMeasurePolicy flowMeasurePolicy = new FlowMeasurePolicy(true, horizontal, vertical, horizontal.mo579getSpacingD9Ej5fM(), CROSS_AXIS_ALIGNMENT_TOP, vertical.mo579getSpacingD9Ej5fM(), i10, Integer.MAX_VALUE, FlowRowOverflow.Companion.getVisible().createOverflowState$foundation_layout_release(), null);
            objRememberedValue = new MeasurePolicy() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$rowMeasurementHelper$1$1
                @Override // androidx.compose.ui.layout.MeasurePolicy
                /* JADX INFO: renamed from: measure-3p2s80s */
                public final MeasureResult mo30measure3p2s80s(MeasureScope measureScope, List<? extends Measurable> list, long j10) {
                    return flowMeasurePolicy.mo641measure3p2s80s(measureScope, c0.c(list), j10);
                }
            };
            composer.updateRememberedValue(objRememberedValue);
        }
        MeasurePolicy measurePolicy = (MeasurePolicy) objRememberedValue;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return measurePolicy;
    }

    @Composable
    public static final MultiContentMeasurePolicy rowMeasurementMultiContentHelper(Arrangement.Horizontal horizontal, Arrangement.Vertical vertical, int i10, int i11, FlowLayoutOverflowState flowLayoutOverflowState, Composer composer, int i12) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-2134502475, i12, -1, "androidx.compose.foundation.layout.rowMeasurementMultiContentHelper (FlowLayout.kt:413)");
        }
        boolean zChanged = ((((i12 & 14) ^ 6) > 4 && composer.changed(horizontal)) || (i12 & 6) == 4) | ((((i12 & 112) ^ 48) > 32 && composer.changed(vertical)) || (i12 & 48) == 32) | ((((i12 & 896) ^ RendererCapabilities.DECODER_SUPPORT_MASK) > 256 && composer.changed(i10)) || (i12 & RendererCapabilities.DECODER_SUPPORT_MASK) == 256) | ((((i12 & 7168) ^ 3072) > 2048 && composer.changed(i11)) || (i12 & 3072) == 2048) | composer.changed(flowLayoutOverflowState);
        Object objRememberedValue = composer.rememberedValue();
        if (zChanged || objRememberedValue == Composer.Companion.getEmpty()) {
            FlowMeasurePolicy flowMeasurePolicy = new FlowMeasurePolicy(true, horizontal, vertical, horizontal.mo579getSpacingD9Ej5fM(), CROSS_AXIS_ALIGNMENT_TOP, vertical.mo579getSpacingD9Ej5fM(), i10, i11, flowLayoutOverflowState, null);
            composer.updateRememberedValue(flowMeasurePolicy);
            objRememberedValue = flowMeasurePolicy;
        }
        FlowMeasurePolicy flowMeasurePolicy2 = (FlowMeasurePolicy) objRememberedValue;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return flowMeasurePolicy2;
    }

    private static final Measurable safeNext(Iterator<? extends Measurable> it, FlowLineInfo flowLineInfo) {
        try {
            if (!(it instanceof ContextualFlowItemIterator)) {
                return it.next();
            }
            s.d(flowLineInfo);
            return ((ContextualFlowItemIterator) it).getNext$foundation_layout_release(flowLineInfo);
        } catch (IndexOutOfBoundsException unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long intrinsicCrossAxisSize(List<? extends IntrinsicMeasurable> list, f fVar, f fVar2, int i10, int i11, int i12, int i13, int i14, FlowLayoutOverflowState flowLayoutOverflowState) {
        int i15;
        if (list.isEmpty()) {
            return IntIntPair.m16constructorimpl(0, 0);
        }
        FlowLayoutBuildingBlocks flowLayoutBuildingBlocks = new FlowLayoutBuildingBlocks(i13, flowLayoutOverflowState, OrientationIndependentConstraints.m660constructorimpl(0, i10, 0, Integer.MAX_VALUE), i14, i11, i12, null);
        IntrinsicMeasurable intrinsicMeasurable = (IntrinsicMeasurable) m0.D(list, 0);
        int iIntValue = intrinsicMeasurable != null ? ((Number) fVar2.invoke(intrinsicMeasurable, 0, Integer.valueOf(i10))).intValue() : 0;
        int iIntValue2 = intrinsicMeasurable != null ? ((Number) fVar.invoke(intrinsicMeasurable, 0, Integer.valueOf(iIntValue))).intValue() : 0;
        int i16 = 0;
        int iMax = 0;
        if (flowLayoutBuildingBlocks.m616getWrapInfoOpUlnko(list.size() > 1, 0, IntIntPair.m16constructorimpl(i10, Integer.MAX_VALUE), intrinsicMeasurable == null ? null : IntIntPair.m13boximpl(IntIntPair.m16constructorimpl(iIntValue2, iIntValue)), 0, 0, 0, false, false).isLastItemInContainer()) {
            IntIntPair intIntPairM621ellipsisSizeF35zmw$foundation_layout_release = flowLayoutOverflowState.m621ellipsisSizeF35zmw$foundation_layout_release(intrinsicMeasurable != null, 0, 0);
            return IntIntPair.m16constructorimpl(intIntPairM621ellipsisSizeF35zmw$foundation_layout_release != null ? IntIntPair.m21getSecondimpl(intIntPairM621ellipsisSizeF35zmw$foundation_layout_release.m24unboximpl()) : 0, 0);
        }
        int size = list.size();
        int i17 = i10;
        int i18 = 0;
        int i19 = 0;
        int i20 = 0;
        int i21 = 0;
        while (true) {
            int i22 = iMax;
            if (i18 >= size) {
                i15 = i19;
                break;
            }
            int i23 = i17 - iIntValue2;
            int i24 = i18 + 1;
            iMax = Math.max(i22, iIntValue);
            IntrinsicMeasurable intrinsicMeasurable2 = (IntrinsicMeasurable) m0.D(list, i24);
            int iIntValue3 = intrinsicMeasurable2 != null ? ((Number) fVar2.invoke(intrinsicMeasurable2, Integer.valueOf(i24), Integer.valueOf(i10))).intValue() : 0;
            int iIntValue4 = intrinsicMeasurable2 != null ? ((Number) fVar.invoke(intrinsicMeasurable2, Integer.valueOf(i24), Integer.valueOf(iIntValue3))).intValue() + i11 : 0;
            int i25 = i24 - i20;
            i15 = i24;
            int i26 = i21;
            FlowLayoutBuildingBlocks.WrapInfo wrapInfoM616getWrapInfoOpUlnko = flowLayoutBuildingBlocks.m616getWrapInfoOpUlnko(i18 + 2 < list.size(), i25, IntIntPair.m16constructorimpl(i23, Integer.MAX_VALUE), intrinsicMeasurable2 == null ? null : IntIntPair.m13boximpl(IntIntPair.m16constructorimpl(iIntValue4, iIntValue3)), i26, i16, iMax, false, false);
            if (wrapInfoM616getWrapInfoOpUlnko.isLastItemInLine()) {
                int iM21getSecondimpl = iMax + i12 + i16;
                FlowLayoutBuildingBlocks.WrapEllipsisInfo wrapEllipsisInfo = flowLayoutBuildingBlocks.getWrapEllipsisInfo(wrapInfoM616getWrapInfoOpUlnko, intrinsicMeasurable2 != null, i26, iM21getSecondimpl, i23, i25);
                iIntValue4 -= i11;
                i21 = i26 + 1;
                if (wrapInfoM616getWrapInfoOpUlnko.isLastItemInContainer()) {
                    if (wrapEllipsisInfo != null) {
                        long jM617getEllipsisSizeOO21N7I = wrapEllipsisInfo.m617getEllipsisSizeOO21N7I();
                        if (!wrapEllipsisInfo.getPlaceEllipsisOnLastContentLine()) {
                            iM21getSecondimpl = IntIntPair.m21getSecondimpl(jM617getEllipsisSizeOO21N7I) + i12 + iM21getSecondimpl;
                        }
                    }
                    i16 = iM21getSecondimpl;
                } else {
                    i17 = i10;
                    i20 = i15;
                    i16 = iM21getSecondimpl;
                    iMax = 0;
                }
            } else {
                i17 = i23;
                i21 = i26;
            }
            iIntValue2 = iIntValue4;
            iIntValue = iIntValue3;
            i18 = i15;
            i19 = i18;
        }
        return IntIntPair.m16constructorimpl(i16 - i12, i15);
    }
}
