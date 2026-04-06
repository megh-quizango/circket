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
import kotlin.jvm.internal.j0;
import kotlin.jvm.internal.t;
import s9.e;
import s9.f;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class TabRowKt$TabRowWithSubcomposeImpl$1$1$1 extends t implements e {
    final /* synthetic */ e $divider;
    final /* synthetic */ f $indicator;
    final /* synthetic */ e $tabs;

    /* JADX INFO: renamed from: androidx.compose.material3.TabRowKt$TabRowWithSubcomposeImpl$1$1$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class AnonymousClass1 extends t implements s9.c {
        final /* synthetic */ long $constraints;
        final /* synthetic */ e $divider;
        final /* synthetic */ f $indicator;
        final /* synthetic */ List<Placeable> $tabPlaceables;
        final /* synthetic */ List<TabPosition> $tabPositions;
        final /* synthetic */ int $tabRowHeight;
        final /* synthetic */ int $tabRowWidth;
        final /* synthetic */ j0 $tabWidth;
        final /* synthetic */ SubcomposeMeasureScope $this_SubcomposeLayout;

        /* JADX INFO: renamed from: androidx.compose.material3.TabRowKt$TabRowWithSubcomposeImpl$1$1$1$1$3, reason: invalid class name */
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
                    ComposerKt.traceEventStart(1621992604, i10, -1, "androidx.compose.material3.TabRowWithSubcomposeImpl.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TabRow.kt:994)");
                }
                this.$indicator.invoke(this.$tabPositions, composer, 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass1(List<? extends Placeable> list, SubcomposeMeasureScope subcomposeMeasureScope, e eVar, j0 j0Var, long j10, int i10, f fVar, List<TabPosition> list2, int i11) {
            super(1);
            this.$tabPlaceables = list;
            this.$this_SubcomposeLayout = subcomposeMeasureScope;
            this.$divider = eVar;
            this.$tabWidth = j0Var;
            this.$constraints = j10;
            this.$tabRowHeight = i10;
            this.$indicator = fVar;
            this.$tabPositions = list2;
            this.$tabRowWidth = i11;
        }

        @Override // s9.c
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((Placeable.PlacementScope) obj);
            return r0.f1833a;
        }

        public final void invoke(Placeable.PlacementScope placementScope) {
            List<Placeable> list = this.$tabPlaceables;
            j0 j0Var = this.$tabWidth;
            int size = list.size();
            for (int i10 = 0; i10 < size; i10++) {
                Placeable.PlacementScope.placeRelative$default(placementScope, list.get(i10), i10 * j0Var.f2477j, 0, 0.0f, 4, null);
            }
            List<Measurable> listSubcompose = this.$this_SubcomposeLayout.subcompose(TabSlots.Divider, this.$divider);
            long j10 = this.$constraints;
            int i11 = this.$tabRowHeight;
            int size2 = listSubcompose.size();
            for (int i12 = 0; i12 < size2; i12++) {
                Placeable placeableMo5543measureBRTryo0 = listSubcompose.get(i12).mo5543measureBRTryo0(Constraints.m6782copyZbe2FdA$default(j10, 0, 0, 0, 0, 11, null));
                Placeable.PlacementScope.placeRelative$default(placementScope, placeableMo5543measureBRTryo0, 0, i11 - placeableMo5543measureBRTryo0.getHeight(), 0.0f, 4, null);
            }
            List<Measurable> listSubcompose2 = this.$this_SubcomposeLayout.subcompose(TabSlots.Indicator, ComposableLambdaKt.composableLambdaInstance(1621992604, true, new AnonymousClass3(this.$indicator, this.$tabPositions)));
            int i13 = this.$tabRowWidth;
            int i14 = this.$tabRowHeight;
            int size3 = listSubcompose2.size();
            for (int i15 = 0; i15 < size3; i15++) {
                Placeable.PlacementScope.placeRelative$default(placementScope, listSubcompose2.get(i15).mo5543measureBRTryo0(Constraints.Companion.m6802fixedJhjzzOo(i13, i14)), 0, 0, 0.0f, 4, null);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TabRowKt$TabRowWithSubcomposeImpl$1$1$1(e eVar, e eVar2, f fVar) {
        super(2);
        this.$tabs = eVar;
        this.$divider = eVar2;
        this.$indicator = fVar;
    }

    @Override // s9.e
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return m2372invoke0kLqBqw((SubcomposeMeasureScope) obj, ((Constraints) obj2).m6798unboximpl());
    }

    /* JADX INFO: renamed from: invoke-0kLqBqw, reason: not valid java name */
    public final MeasureResult m2372invoke0kLqBqw(SubcomposeMeasureScope subcomposeMeasureScope, long j10) {
        int iM6792getMaxWidthimpl = Constraints.m6792getMaxWidthimpl(j10);
        List<Measurable> listSubcompose = subcomposeMeasureScope.subcompose(TabSlots.Tabs, this.$tabs);
        int size = listSubcompose.size();
        j0 j0Var = new j0();
        if (size > 0) {
            j0Var.f2477j = iM6792getMaxWidthimpl / size;
        }
        Integer numValueOf = 0;
        int size2 = listSubcompose.size();
        for (int i10 = 0; i10 < size2; i10++) {
            numValueOf = Integer.valueOf(Math.max(listSubcompose.get(i10).maxIntrinsicHeight(j0Var.f2477j), numValueOf.intValue()));
        }
        int iIntValue = numValueOf.intValue();
        ArrayList arrayList = new ArrayList(listSubcompose.size());
        int size3 = listSubcompose.size();
        for (int i11 = 0; i11 < size3; i11++) {
            Measurable measurable = listSubcompose.get(i11);
            int i12 = j0Var.f2477j;
            arrayList.add(measurable.mo5543measureBRTryo0(Constraints.m6781copyZbe2FdA(j10, i12, i12, iIntValue, iIntValue)));
        }
        ArrayList arrayList2 = new ArrayList(size);
        for (int i13 = 0; i13 < size; i13++) {
            arrayList2.add(new TabPosition(Dp.m6839constructorimpl(subcomposeMeasureScope.mo371toDpu2uoSUM(j0Var.f2477j) * i13), subcomposeMeasureScope.mo371toDpu2uoSUM(j0Var.f2477j), ((Dp) g9.b.b(Dp.m6837boximpl(Dp.m6839constructorimpl(subcomposeMeasureScope.mo371toDpu2uoSUM(Math.min(listSubcompose.get(i13).maxIntrinsicWidth(iIntValue), j0Var.f2477j)) - Dp.m6839constructorimpl(TabKt.getHorizontalTextPadding() * 2))), Dp.m6837boximpl(Dp.m6839constructorimpl(24)))).m6853unboximpl(), null));
        }
        return MeasureScope.layout$default(subcomposeMeasureScope, iM6792getMaxWidthimpl, iIntValue, null, new AnonymousClass1(arrayList, subcomposeMeasureScope, this.$divider, j0Var, j10, iIntValue, this.$indicator, arrayList2, iM6792getMaxWidthimpl), 4, null);
    }
}
