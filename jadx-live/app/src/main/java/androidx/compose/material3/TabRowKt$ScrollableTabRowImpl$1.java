package androidx.compose.material3;

import androidx.compose.foundation.ScrollState;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.MultiContentMeasurePolicy;
import androidx.compose.ui.layout.MultiContentMeasurePolicyKt;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.Dp;
import d9.r0;
import e9.d0;
import ea.c0;
import i9.k;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.i0;
import kotlin.jvm.internal.s;
import kotlin.jvm.internal.t;
import s9.e;
import s9.f;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class TabRowKt$ScrollableTabRowImpl$1 extends t implements e {
    final /* synthetic */ e $divider;
    final /* synthetic */ float $edgePadding;
    final /* synthetic */ f $indicator;
    final /* synthetic */ ScrollState $scrollState;
    final /* synthetic */ int $selectedTabIndex;
    final /* synthetic */ e $tabs;

    /* JADX INFO: renamed from: androidx.compose.material3.TabRowKt$ScrollableTabRowImpl$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class AnonymousClass1 extends t implements e {
        final /* synthetic */ f $indicator;
        final /* synthetic */ TabRowKt$ScrollableTabRowImpl$1$scope$1$1 $scope;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(f fVar, TabRowKt$ScrollableTabRowImpl$1$scope$1$1 tabRowKt$ScrollableTabRowImpl$1$scope$1$1) {
            super(2);
            this.$indicator = fVar;
            this.$scope = tabRowKt$ScrollableTabRowImpl$1$scope$1$1;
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
                ComposerKt.traceEventStart(-1530560661, i10, -1, "androidx.compose.material3.ScrollableTabRowImpl.<anonymous>.<anonymous> (TabRow.kt:756)");
            }
            this.$indicator.invoke(this.$scope, composer, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TabRowKt$ScrollableTabRowImpl$1(ScrollState scrollState, e eVar, e eVar2, float f, int i10, f fVar) {
        super(2);
        this.$scrollState = scrollState;
        this.$tabs = eVar;
        this.$divider = eVar2;
        this.$edgePadding = f;
        this.$selectedTabIndex = i10;
        this.$indicator = fVar;
    }

    @Override // s9.e
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((Composer) obj, ((Number) obj2).intValue());
        return r0.f1833a;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public final void invoke(Composer composer, int i10) {
        if ((i10 & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1556158104, i10, -1, "androidx.compose.material3.ScrollableTabRowImpl.<anonymous> (TabRow.kt:710)");
        }
        Object objRememberedValue = composer.rememberedValue();
        Composer.Companion companion = Composer.Companion;
        if (objRememberedValue == companion.getEmpty()) {
            objRememberedValue = a5.a.e(EffectsKt.createCompositionCoroutineScope(k.f2339j, composer), composer);
        }
        c0 coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objRememberedValue).getCoroutineScope();
        boolean zChanged = composer.changed(this.$scrollState) | composer.changed(coroutineScope);
        ScrollState scrollState = this.$scrollState;
        Object objRememberedValue2 = composer.rememberedValue();
        if (zChanged || objRememberedValue2 == companion.getEmpty()) {
            objRememberedValue2 = new ScrollableTabData(scrollState, coroutineScope);
            composer.updateRememberedValue(objRememberedValue2);
        }
        final ScrollableTabData scrollableTabData = (ScrollableTabData) objRememberedValue2;
        Object objRememberedValue3 = composer.rememberedValue();
        if (objRememberedValue3 == companion.getEmpty()) {
            objRememberedValue3 = new TabRowKt$ScrollableTabRowImpl$1$scope$1$1();
            composer.updateRememberedValue(objRememberedValue3);
        }
        final TabRowKt$ScrollableTabRowImpl$1$scope$1$1 tabRowKt$ScrollableTabRowImpl$1$scope$1$1 = (TabRowKt$ScrollableTabRowImpl$1$scope$1$1) objRememberedValue3;
        List listI = d0.i(this.$tabs, this.$divider, ComposableLambdaKt.rememberComposableLambda(-1530560661, true, new AnonymousClass1(this.$indicator, tabRowKt$ScrollableTabRowImpl$1$scope$1$1), composer, 54));
        boolean zChanged2 = composer.changed(this.$edgePadding) | composer.changed(this.$selectedTabIndex) | composer.changedInstance(scrollableTabData);
        final float f = this.$edgePadding;
        final int i11 = this.$selectedTabIndex;
        Object objRememberedValue4 = composer.rememberedValue();
        if (zChanged2 || objRememberedValue4 == companion.getEmpty()) {
            objRememberedValue4 = new MultiContentMeasurePolicy() { // from class: androidx.compose.material3.TabRowKt$ScrollableTabRowImpl$1$2$1

                /* JADX INFO: renamed from: androidx.compose.material3.TabRowKt$ScrollableTabRowImpl$1$2$1$1, reason: invalid class name */
                /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
                public static final class AnonymousClass1 extends t implements s9.c {
                    final /* synthetic */ List<Placeable> $dividerPlaceables;
                    final /* synthetic */ float $edgePadding;
                    final /* synthetic */ List<Placeable> $indicatorPlaceables;
                    final /* synthetic */ int $layoutHeight;
                    final /* synthetic */ i0 $left;
                    final /* synthetic */ int $padding;
                    final /* synthetic */ List<TabPosition> $positions;
                    final /* synthetic */ ScrollableTabData $scrollableTabData;
                    final /* synthetic */ int $selectedTabIndex;
                    final /* synthetic */ List<Placeable> $tabPlaceables;
                    final /* synthetic */ MeasureScope $this_Layout;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    public AnonymousClass1(i0 i0Var, float f, List<? extends Placeable> list, List<? extends Placeable> list2, List<? extends Placeable> list3, ScrollableTabData scrollableTabData, MeasureScope measureScope, int i10, List<TabPosition> list4, int i11, int i12) {
                        super(1);
                        this.$left = i0Var;
                        this.$edgePadding = f;
                        this.$tabPlaceables = list;
                        this.$dividerPlaceables = list2;
                        this.$indicatorPlaceables = list3;
                        this.$scrollableTabData = scrollableTabData;
                        this.$this_Layout = measureScope;
                        this.$padding = i10;
                        this.$positions = list4;
                        this.$selectedTabIndex = i11;
                        this.$layoutHeight = i12;
                    }

                    @Override // s9.c
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((Placeable.PlacementScope) obj);
                        return r0.f1833a;
                    }

                    public final void invoke(Placeable.PlacementScope placementScope) {
                        i0 i0Var = this.$left;
                        i0Var.f2475j = this.$edgePadding;
                        List<Placeable> list = this.$tabPlaceables;
                        MeasureScope measureScope = this.$this_Layout;
                        List<TabPosition> list2 = this.$positions;
                        int size = list.size();
                        for (int i10 = 0; i10 < size; i10++) {
                            Placeable.PlacementScope.placeRelative$default(placementScope, list.get(i10), measureScope.mo368roundToPx0680j_4(i0Var.f2475j), 0, 0.0f, 4, null);
                            i0Var.f2475j = Dp.m6839constructorimpl(list2.get(i10).m2349getWidthD9Ej5fM() + i0Var.f2475j);
                        }
                        List<Placeable> list3 = this.$dividerPlaceables;
                        int i11 = this.$layoutHeight;
                        int size2 = list3.size();
                        for (int i12 = 0; i12 < size2; i12++) {
                            Placeable placeable = list3.get(i12);
                            Placeable.PlacementScope.placeRelative$default(placementScope, placeable, 0, i11 - placeable.getHeight(), 0.0f, 4, null);
                        }
                        List<Placeable> list4 = this.$indicatorPlaceables;
                        MeasureScope measureScope2 = this.$this_Layout;
                        List<TabPosition> list5 = this.$positions;
                        int i13 = this.$selectedTabIndex;
                        int i14 = this.$layoutHeight;
                        int size3 = list4.size();
                        for (int i15 = 0; i15 < size3; i15++) {
                            Placeable placeable2 = list4.get(i15);
                            Placeable.PlacementScope.placeRelative$default(placementScope, placeable2, Math.max(0, (measureScope2.mo368roundToPx0680j_4(list5.get(i13).m2349getWidthD9Ej5fM()) - placeable2.getWidth()) / 2), i14 - placeable2.getHeight(), 0.0f, 4, null);
                        }
                        this.$scrollableTabData.onLaidOut(this.$this_Layout, this.$padding, this.$positions, this.$selectedTabIndex);
                    }
                }

                @Override // androidx.compose.ui.layout.MultiContentMeasurePolicy
                /* JADX INFO: renamed from: measure-3p2s80s */
                public final MeasureResult mo641measure3p2s80s(MeasureScope measureScope, List<? extends List<? extends Measurable>> list, long j10) {
                    MeasureScope measureScope2 = measureScope;
                    List<? extends Measurable> list2 = list.get(0);
                    List<? extends Measurable> list3 = list.get(1);
                    List<? extends Measurable> list4 = list.get(2);
                    int iMo368roundToPx0680j_4 = measureScope2.mo368roundToPx0680j_4(f);
                    int size = list2.size();
                    int iMo368roundToPx0680j_42 = measureScope2.mo368roundToPx0680j_4(TabRowKt.ScrollableTabRowMinimumTabWidth);
                    Integer numValueOf = 0;
                    int size2 = list2.size();
                    for (int i12 = 0; i12 < size2; i12++) {
                        numValueOf = Integer.valueOf(Math.max(numValueOf.intValue(), list2.get(i12).maxIntrinsicHeight(Integer.MAX_VALUE)));
                    }
                    int iIntValue = numValueOf.intValue();
                    int iMo368roundToPx0680j_43 = iMo368roundToPx0680j_4 * 2;
                    long jM6782copyZbe2FdA$default = Constraints.m6782copyZbe2FdA$default(j10, iMo368roundToPx0680j_42, 0, iIntValue, iIntValue, 2, null);
                    i0 i0Var = new i0();
                    i0Var.f2475j = f;
                    ArrayList arrayList = new ArrayList(list2.size());
                    int size3 = list2.size();
                    for (int i13 = 0; i13 < size3; i13++) {
                        arrayList.add(list2.get(i13).mo5543measureBRTryo0(jM6782copyZbe2FdA$default));
                    }
                    ArrayList arrayList2 = new ArrayList(size);
                    for (int i14 = 0; i14 < size; i14++) {
                        float fM6853unboximpl = ((Dp) g9.b.b(Dp.m6837boximpl(TabRowKt.ScrollableTabRowMinimumTabWidth), Dp.m6837boximpl(measureScope2.mo371toDpu2uoSUM(((Placeable) arrayList.get(i14)).getWidth())))).m6853unboximpl();
                        iMo368roundToPx0680j_43 += measureScope2.mo368roundToPx0680j_4(fM6853unboximpl);
                        TabPosition tabPosition = new TabPosition(i0Var.f2475j, fM6853unboximpl, ((Dp) g9.b.b(Dp.m6837boximpl(Dp.m6839constructorimpl(fM6853unboximpl - Dp.m6839constructorimpl(TabKt.getHorizontalTextPadding() * 2))), Dp.m6837boximpl(Dp.m6839constructorimpl(24)))).m6853unboximpl(), null);
                        i0Var.f2475j = Dp.m6839constructorimpl(i0Var.f2475j + fM6853unboximpl);
                        arrayList2.add(tabPosition);
                    }
                    tabRowKt$ScrollableTabRowImpl$1$scope$1$1.setTabPositions(arrayList2);
                    ArrayList arrayList3 = new ArrayList(list3.size());
                    int size4 = list3.size();
                    int i15 = 0;
                    while (i15 < size4) {
                        int i16 = iMo368roundToPx0680j_43;
                        arrayList3.add(list3.get(i15).mo5543measureBRTryo0(Constraints.m6782copyZbe2FdA$default(j10, i16, iMo368roundToPx0680j_43, 0, 0, 8, null)));
                        i15++;
                        size4 = size4;
                        list3 = list3;
                        iMo368roundToPx0680j_43 = i16;
                    }
                    int i17 = iMo368roundToPx0680j_43;
                    int i18 = i11;
                    ArrayList arrayList4 = new ArrayList(list4.size());
                    int size5 = list4.size();
                    int i19 = 0;
                    while (i19 < size5) {
                        int i20 = iIntValue;
                        iIntValue = i20;
                        arrayList4.add(list4.get(i19).mo5543measureBRTryo0(Constraints.m6781copyZbe2FdA(j10, 0, measureScope2.mo368roundToPx0680j_4(((TabPosition) arrayList2.get(i18)).m2349getWidthD9Ej5fM()), 0, i20)));
                        i19++;
                        measureScope2 = measureScope;
                        list4 = list4;
                    }
                    return MeasureScope.layout$default(measureScope, i17, iIntValue, null, new AnonymousClass1(i0Var, f, arrayList, arrayList3, arrayList4, scrollableTabData, measureScope, iMo368roundToPx0680j_4, arrayList2, i11, iIntValue), 4, null);
                }
            };
            composer.updateRememberedValue(objRememberedValue4);
        }
        MultiContentMeasurePolicy multiContentMeasurePolicy = (MultiContentMeasurePolicy) objRememberedValue4;
        Modifier.Companion companion2 = Modifier.Companion;
        e eVarCombineAsVirtualLayouts = LayoutKt.combineAsVirtualLayouts(listI);
        boolean zChanged3 = composer.changed(multiContentMeasurePolicy);
        Object objRememberedValue5 = composer.rememberedValue();
        if (zChanged3 || objRememberedValue5 == companion.getEmpty()) {
            objRememberedValue5 = MultiContentMeasurePolicyKt.createMeasurePolicy(multiContentMeasurePolicy);
            composer.updateRememberedValue(objRememberedValue5);
        }
        MeasurePolicy measurePolicy = (MeasurePolicy) objRememberedValue5;
        int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
        CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
        Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, companion2);
        ComposeUiNode.Companion companion3 = ComposeUiNode.Companion;
        s9.a constructor = companion3.getConstructor();
        if (composer.getApplier() == null) {
            ComposablesKt.invalidApplier();
        }
        composer.startReusableNode();
        if (composer.getInserting()) {
            composer.createNode(constructor);
        } else {
            composer.useNode();
        }
        Composer composerM3467constructorimpl = Updater.m3467constructorimpl(composer);
        e eVarV = a5.a.v(companion3, composerM3467constructorimpl, measurePolicy, composerM3467constructorimpl, currentCompositionLocalMap);
        if (composerM3467constructorimpl.getInserting() || !s.b(composerM3467constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
            a5.a.z(eVarV, currentCompositeKeyHash, composerM3467constructorimpl, currentCompositeKeyHash);
        }
        Updater.m3474setimpl(composerM3467constructorimpl, modifierMaterializeModifier, companion3.getSetModifier());
        eVarCombineAsVirtualLayouts.invoke(composer, 0);
        composer.endNode();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }
}
