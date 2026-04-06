package androidx.compose.material3;

import androidx.compose.runtime.Composable;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.layout.SubcomposeMeasureScope;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.Dp;
import d9.r0;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.t;
import s9.e;
import s9.f;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class TabRowKt$ScrollableTabRowWithSubcomposeImpl$1$1$1 extends t implements e {
    final /* synthetic */ e $divider;
    final /* synthetic */ float $edgePadding;
    final /* synthetic */ f $indicator;
    final /* synthetic */ ScrollableTabData $scrollableTabData;
    final /* synthetic */ int $selectedTabIndex;
    final /* synthetic */ e $tabs;

    /* JADX INFO: renamed from: androidx.compose.material3.TabRowKt$ScrollableTabRowWithSubcomposeImpl$1$1$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class AnonymousClass2 extends t implements s9.c {
        final /* synthetic */ long $constraints;
        final /* synthetic */ e $divider;
        final /* synthetic */ f $indicator;
        final /* synthetic */ int $layoutHeight;
        final /* synthetic */ int $layoutWidth;
        final /* synthetic */ int $padding;
        final /* synthetic */ ScrollableTabData $scrollableTabData;
        final /* synthetic */ int $selectedTabIndex;
        final /* synthetic */ List<Dp> $tabContentWidths;
        final /* synthetic */ List<Placeable> $tabPlaceables;
        final /* synthetic */ SubcomposeMeasureScope $this_SubcomposeLayout;

        /* JADX INFO: renamed from: androidx.compose.material3.TabRowKt$ScrollableTabRowWithSubcomposeImpl$1$1$1$2$3, reason: invalid class name */
        /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
        public static final class AnonymousClass3 extends t implements e {
            final /* synthetic */ f $indicator;
            final /* synthetic */ List<TabPosition> $tabPositions;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass3(f fVar, List<TabPosition> list) {
                super(2);
                this.$indicator = fVar;
                this.$tabPositions = list;
            }

            @Override // s9.e
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                invoke((Composer) obj, ((Number) obj2).intValue());
                return r0.f1833a;
            }

            @Composable
            public final void invoke(Composer composer, int i10) {
                if ((i10 & 3) == 2 && composer.getSkipping()) {
                    composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1734082948, i10, -1, "androidx.compose.material3.ScrollableTabRowWithSubcomposeImpl.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TabRow.kt:1094)");
                }
                this.$indicator.invoke(this.$tabPositions, composer, 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(int i10, List<Placeable> list, SubcomposeMeasureScope subcomposeMeasureScope, e eVar, ScrollableTabData scrollableTabData, int i11, List<Dp> list2, long j10, int i12, int i13, f fVar) {
            super(1);
            this.$padding = i10;
            this.$tabPlaceables = list;
            this.$this_SubcomposeLayout = subcomposeMeasureScope;
            this.$divider = eVar;
            this.$scrollableTabData = scrollableTabData;
            this.$selectedTabIndex = i11;
            this.$tabContentWidths = list2;
            this.$constraints = j10;
            this.$layoutWidth = i12;
            this.$layoutHeight = i13;
            this.$indicator = fVar;
        }

        @Override // s9.c
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((Placeable.PlacementScope) obj);
            return r0.f1833a;
        }

        public final void invoke(Placeable.PlacementScope placementScope) {
            ArrayList arrayList = new ArrayList();
            int i10 = this.$padding;
            List<Placeable> list = this.$tabPlaceables;
            SubcomposeMeasureScope subcomposeMeasureScope = this.$this_SubcomposeLayout;
            List<Dp> list2 = this.$tabContentWidths;
            int size = list.size();
            int width = i10;
            for (int i11 = 0; i11 < size; i11++) {
                Placeable placeable = list.get(i11);
                Placeable.PlacementScope.placeRelative$default(placementScope, placeable, width, 0, 0.0f, 4, null);
                arrayList.add(new TabPosition(subcomposeMeasureScope.mo371toDpu2uoSUM(width), subcomposeMeasureScope.mo371toDpu2uoSUM(placeable.getWidth()), list2.get(i11).m6853unboximpl(), null));
                width += placeable.getWidth();
            }
            List<Measurable> listSubcompose = this.$this_SubcomposeLayout.subcompose(TabSlots.Divider, this.$divider);
            long j10 = this.$constraints;
            int i12 = this.$layoutWidth;
            int i13 = this.$layoutHeight;
            int size2 = listSubcompose.size();
            for (int i14 = 0; i14 < size2; i14++) {
                Placeable placeableMo5543measureBRTryo0 = listSubcompose.get(i14).mo5543measureBRTryo0(Constraints.m6782copyZbe2FdA$default(j10, i12, i12, 0, 0, 8, null));
                Placeable.PlacementScope.placeRelative$default(placementScope, placeableMo5543measureBRTryo0, 0, i13 - placeableMo5543measureBRTryo0.getHeight(), 0.0f, 4, null);
            }
            List<Measurable> listSubcompose2 = this.$this_SubcomposeLayout.subcompose(TabSlots.Indicator, ComposableLambdaKt.composableLambdaInstance(1734082948, true, new AnonymousClass3(this.$indicator, arrayList)));
            int i15 = this.$layoutWidth;
            int i16 = this.$layoutHeight;
            int size3 = listSubcompose2.size();
            for (int i17 = 0; i17 < size3; i17++) {
                Placeable.PlacementScope.placeRelative$default(placementScope, listSubcompose2.get(i17).mo5543measureBRTryo0(Constraints.Companion.m6802fixedJhjzzOo(i15, i16)), 0, 0, 0.0f, 4, null);
            }
            this.$scrollableTabData.onLaidOut(this.$this_SubcomposeLayout, this.$padding, arrayList, this.$selectedTabIndex);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TabRowKt$ScrollableTabRowWithSubcomposeImpl$1$1$1(float f, e eVar, e eVar2, ScrollableTabData scrollableTabData, int i10, f fVar) {
        super(2);
        this.$edgePadding = f;
        this.$tabs = eVar;
        this.$divider = eVar2;
        this.$scrollableTabData = scrollableTabData;
        this.$selectedTabIndex = i10;
        this.$indicator = fVar;
    }

    @Override // s9.e
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return m2370invoke0kLqBqw((SubcomposeMeasureScope) obj, ((Constraints) obj2).m6798unboximpl());
    }

    /* JADX INFO: renamed from: invoke-0kLqBqw, reason: not valid java name */
    public final MeasureResult m2370invoke0kLqBqw(SubcomposeMeasureScope subcomposeMeasureScope, long j10) {
        int iMo368roundToPx0680j_4 = subcomposeMeasureScope.mo368roundToPx0680j_4(TabRowKt.ScrollableTabRowMinimumTabWidth);
        int iMo368roundToPx0680j_42 = subcomposeMeasureScope.mo368roundToPx0680j_4(this.$edgePadding);
        List<Measurable> listSubcompose = subcomposeMeasureScope.subcompose(TabSlots.Tabs, this.$tabs);
        Integer numValueOf = 0;
        int size = listSubcompose.size();
        for (int i10 = 0; i10 < size; i10++) {
            numValueOf = Integer.valueOf(Math.max(numValueOf.intValue(), listSubcompose.get(i10).maxIntrinsicHeight(Integer.MAX_VALUE)));
        }
        int iIntValue = numValueOf.intValue();
        long jM6782copyZbe2FdA$default = Constraints.m6782copyZbe2FdA$default(j10, iMo368roundToPx0680j_4, 0, iIntValue, iIntValue, 2, null);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int size2 = listSubcompose.size();
        for (int i11 = 0; i11 < size2; i11++) {
            Measurable measurable = listSubcompose.get(i11);
            Placeable placeableMo5543measureBRTryo0 = measurable.mo5543measureBRTryo0(jM6782copyZbe2FdA$default);
            float fM6839constructorimpl = Dp.m6839constructorimpl(subcomposeMeasureScope.mo371toDpu2uoSUM(Math.min(measurable.maxIntrinsicWidth(placeableMo5543measureBRTryo0.getHeight()), placeableMo5543measureBRTryo0.getWidth())) - Dp.m6839constructorimpl(TabKt.getHorizontalTextPadding() * 2));
            arrayList.add(placeableMo5543measureBRTryo0);
            arrayList2.add(Dp.m6837boximpl(fM6839constructorimpl));
        }
        Integer numValueOf2 = Integer.valueOf(iMo368roundToPx0680j_42 * 2);
        int size3 = arrayList.size();
        for (int i12 = 0; i12 < size3; i12++) {
            numValueOf2 = Integer.valueOf(((Placeable) arrayList.get(i12)).getWidth() + numValueOf2.intValue());
        }
        int iIntValue2 = numValueOf2.intValue();
        return MeasureScope.layout$default(subcomposeMeasureScope, iIntValue2, iIntValue, null, new AnonymousClass2(iMo368roundToPx0680j_42, arrayList, subcomposeMeasureScope, this.$divider, this.$scrollableTabData, this.$selectedTabIndex, arrayList2, j10, iIntValue2, iIntValue, this.$indicator), 4, null);
    }
}
