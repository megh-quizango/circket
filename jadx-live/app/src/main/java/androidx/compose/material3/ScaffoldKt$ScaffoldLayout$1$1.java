package androidx.compose.material3;

import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.material3.FabPosition;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.layout.SubcomposeMeasureScope;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.LayoutDirection;
import d9.r0;
import e9.d0;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.s;
import kotlin.jvm.internal.t;
import s9.e;
import s9.f;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class ScaffoldKt$ScaffoldLayout$1$1 extends t implements e {
    final /* synthetic */ e $bottomBar;
    final /* synthetic */ f $content;
    final /* synthetic */ WindowInsets $contentWindowInsets;
    final /* synthetic */ e $fab;
    final /* synthetic */ int $fabPosition;
    final /* synthetic */ e $snackbar;
    final /* synthetic */ e $topBar;

    /* JADX INFO: renamed from: androidx.compose.material3.ScaffoldKt$ScaffoldLayout$1$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class AnonymousClass1 extends t implements s9.c {
        final /* synthetic */ List<Placeable> $bodyContentPlaceables;
        final /* synthetic */ Integer $bottomBarHeight;
        final /* synthetic */ List<Placeable> $bottomBarPlaceables;
        final /* synthetic */ WindowInsets $contentWindowInsets;
        final /* synthetic */ Integer $fabOffsetFromBottom;
        final /* synthetic */ List<Placeable> $fabPlaceables;
        final /* synthetic */ FabPlacement $fabPlacement;
        final /* synthetic */ int $layoutHeight;
        final /* synthetic */ int $layoutWidth;
        final /* synthetic */ int $snackbarOffsetFromBottom;
        final /* synthetic */ List<Placeable> $snackbarPlaceables;
        final /* synthetic */ int $snackbarWidth;
        final /* synthetic */ SubcomposeMeasureScope $this_SubcomposeLayout;
        final /* synthetic */ List<Placeable> $topBarPlaceables;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass1(List<? extends Placeable> list, List<? extends Placeable> list2, List<? extends Placeable> list3, List<? extends Placeable> list4, FabPlacement fabPlacement, int i10, int i11, WindowInsets windowInsets, SubcomposeMeasureScope subcomposeMeasureScope, int i12, int i13, Integer num, List<? extends Placeable> list5, Integer num2) {
            super(1);
            this.$bodyContentPlaceables = list;
            this.$topBarPlaceables = list2;
            this.$snackbarPlaceables = list3;
            this.$bottomBarPlaceables = list4;
            this.$fabPlacement = fabPlacement;
            this.$layoutWidth = i10;
            this.$snackbarWidth = i11;
            this.$contentWindowInsets = windowInsets;
            this.$this_SubcomposeLayout = subcomposeMeasureScope;
            this.$layoutHeight = i12;
            this.$snackbarOffsetFromBottom = i13;
            this.$bottomBarHeight = num;
            this.$fabPlaceables = list5;
            this.$fabOffsetFromBottom = num2;
        }

        @Override // s9.c
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((Placeable.PlacementScope) obj);
            return r0.f1833a;
        }

        public final void invoke(Placeable.PlacementScope placementScope) {
            List<Placeable> list = this.$bodyContentPlaceables;
            int size = list.size();
            for (int i10 = 0; i10 < size; i10++) {
                Placeable.PlacementScope.place$default(placementScope, list.get(i10), 0, 0, 0.0f, 4, null);
            }
            List<Placeable> list2 = this.$topBarPlaceables;
            int size2 = list2.size();
            for (int i11 = 0; i11 < size2; i11++) {
                Placeable.PlacementScope.place$default(placementScope, list2.get(i11), 0, 0, 0.0f, 4, null);
            }
            List<Placeable> list3 = this.$snackbarPlaceables;
            int i12 = this.$layoutWidth;
            int i13 = this.$snackbarWidth;
            WindowInsets windowInsets = this.$contentWindowInsets;
            SubcomposeMeasureScope subcomposeMeasureScope = this.$this_SubcomposeLayout;
            int i14 = this.$layoutHeight;
            int i15 = this.$snackbarOffsetFromBottom;
            int size3 = list3.size();
            for (int i16 = 0; i16 < size3; i16++) {
                Placeable.PlacementScope.place$default(placementScope, list3.get(i16), windowInsets.getLeft(subcomposeMeasureScope, subcomposeMeasureScope.getLayoutDirection()) + ((i12 - i13) / 2), i14 - i15, 0.0f, 4, null);
            }
            List<Placeable> list4 = this.$bottomBarPlaceables;
            int i17 = this.$layoutHeight;
            Integer num = this.$bottomBarHeight;
            int size4 = list4.size();
            for (int i18 = 0; i18 < size4; i18++) {
                Placeable.PlacementScope.place$default(placementScope, list4.get(i18), 0, i17 - (num != null ? num.intValue() : 0), 0.0f, 4, null);
            }
            FabPlacement fabPlacement = this.$fabPlacement;
            if (fabPlacement != null) {
                List<Placeable> list5 = this.$fabPlaceables;
                int i19 = this.$layoutHeight;
                Integer num2 = this.$fabOffsetFromBottom;
                int size5 = list5.size();
                for (int i20 = 0; i20 < size5; i20++) {
                    Placeable placeable = list5.get(i20);
                    int left = fabPlacement.getLeft();
                    s.d(num2);
                    Placeable.PlacementScope.place$default(placementScope, placeable, left, i19 - num2.intValue(), 0.0f, 4, null);
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScaffoldKt$ScaffoldLayout$1$1(e eVar, e eVar2, e eVar3, int i10, WindowInsets windowInsets, e eVar4, f fVar) {
        super(2);
        this.$topBar = eVar;
        this.$snackbar = eVar2;
        this.$fab = eVar3;
        this.$fabPosition = i10;
        this.$contentWindowInsets = windowInsets;
        this.$bottomBar = eVar4;
        this.$content = fVar;
    }

    @Override // s9.e
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return m2169invoke0kLqBqw((SubcomposeMeasureScope) obj, ((Constraints) obj2).m6798unboximpl());
    }

    /* JADX INFO: renamed from: invoke-0kLqBqw, reason: not valid java name */
    public final MeasureResult m2169invoke0kLqBqw(SubcomposeMeasureScope subcomposeMeasureScope, long j10) {
        Object obj;
        Object obj2;
        Object obj3;
        int i10;
        FabPlacement fabPlacement;
        Object obj4;
        Object obj5;
        Object obj6;
        int iMo368roundToPx0680j_4;
        int iMo368roundToPx0680j_42;
        int iM6792getMaxWidthimpl = Constraints.m6792getMaxWidthimpl(j10);
        int iM6791getMaxHeightimpl = Constraints.m6791getMaxHeightimpl(j10);
        long jM6782copyZbe2FdA$default = Constraints.m6782copyZbe2FdA$default(j10, 0, 0, 0, 0, 10, null);
        List<Measurable> listSubcompose = subcomposeMeasureScope.subcompose(ScaffoldLayoutContent.TopBar, this.$topBar);
        ArrayList arrayList = new ArrayList(listSubcompose.size());
        int size = listSubcompose.size();
        for (int i11 = 0; i11 < size; i11++) {
            arrayList.add(listSubcompose.get(i11).mo5543measureBRTryo0(jM6782copyZbe2FdA$default));
        }
        if (arrayList.isEmpty()) {
            obj = null;
        } else {
            obj = arrayList.get(0);
            int height = ((Placeable) obj).getHeight();
            int iH = d0.h(arrayList);
            if (1 <= iH) {
                int i12 = 1;
                while (true) {
                    Object obj7 = arrayList.get(i12);
                    int height2 = ((Placeable) obj7).getHeight();
                    if (height < height2) {
                        obj = obj7;
                        height = height2;
                    }
                    if (i12 == iH) {
                        break;
                    }
                    i12++;
                }
            }
        }
        Placeable placeable = (Placeable) obj;
        int height3 = placeable != null ? placeable.getHeight() : 0;
        List<Measurable> listSubcompose2 = subcomposeMeasureScope.subcompose(ScaffoldLayoutContent.Snackbar, this.$snackbar);
        WindowInsets windowInsets = this.$contentWindowInsets;
        ArrayList arrayList2 = new ArrayList(listSubcompose2.size());
        int size2 = listSubcompose2.size();
        int i13 = 0;
        while (i13 < size2) {
            arrayList2.add(listSubcompose2.get(i13).mo5543measureBRTryo0(ConstraintsKt.m6811offsetNN6EwU(jM6782copyZbe2FdA$default, (-windowInsets.getLeft(subcomposeMeasureScope, subcomposeMeasureScope.getLayoutDirection())) - windowInsets.getRight(subcomposeMeasureScope, subcomposeMeasureScope.getLayoutDirection()), -windowInsets.getBottom(subcomposeMeasureScope))));
            i13++;
            arrayList = arrayList;
            listSubcompose2 = listSubcompose2;
        }
        ArrayList arrayList3 = arrayList;
        if (arrayList2.isEmpty()) {
            obj2 = null;
        } else {
            obj2 = arrayList2.get(0);
            int height4 = ((Placeable) obj2).getHeight();
            int iH2 = d0.h(arrayList2);
            if (1 <= iH2) {
                Object obj8 = obj2;
                int i14 = height4;
                int i15 = 1;
                while (true) {
                    Object obj9 = arrayList2.get(i15);
                    int height5 = ((Placeable) obj9).getHeight();
                    if (i14 < height5) {
                        obj8 = obj9;
                        i14 = height5;
                    }
                    if (i15 == iH2) {
                        break;
                    }
                    i15++;
                }
                obj2 = obj8;
            }
        }
        Placeable placeable2 = (Placeable) obj2;
        int height6 = placeable2 != null ? placeable2.getHeight() : 0;
        if (arrayList2.isEmpty()) {
            obj3 = null;
        } else {
            obj3 = arrayList2.get(0);
            int width = ((Placeable) obj3).getWidth();
            int iH3 = d0.h(arrayList2);
            if (1 <= iH3) {
                Object obj10 = obj3;
                int i16 = width;
                int i17 = 1;
                while (true) {
                    Object obj11 = arrayList2.get(i17);
                    int width2 = ((Placeable) obj11).getWidth();
                    if (i16 < width2) {
                        obj10 = obj11;
                        i16 = width2;
                    }
                    if (i17 == iH3) {
                        break;
                    }
                    i17++;
                }
                obj3 = obj10;
            }
        }
        Placeable placeable3 = (Placeable) obj3;
        int width3 = placeable3 != null ? placeable3.getWidth() : 0;
        List<Measurable> listSubcompose3 = subcomposeMeasureScope.subcompose(ScaffoldLayoutContent.Fab, this.$fab);
        WindowInsets windowInsets2 = this.$contentWindowInsets;
        int i18 = width3;
        ArrayList arrayList4 = new ArrayList(listSubcompose3.size());
        int size3 = listSubcompose3.size();
        int i19 = 0;
        while (i19 < size3) {
            int i20 = height6;
            List<Measurable> list = listSubcompose3;
            Placeable placeableMo5543measureBRTryo0 = listSubcompose3.get(i19).mo5543measureBRTryo0(ConstraintsKt.m6811offsetNN6EwU(jM6782copyZbe2FdA$default, (-windowInsets2.getLeft(subcomposeMeasureScope, subcomposeMeasureScope.getLayoutDirection())) - windowInsets2.getRight(subcomposeMeasureScope, subcomposeMeasureScope.getLayoutDirection()), -windowInsets2.getBottom(subcomposeMeasureScope)));
            if (placeableMo5543measureBRTryo0.getHeight() == 0 || placeableMo5543measureBRTryo0.getWidth() == 0) {
                placeableMo5543measureBRTryo0 = null;
            }
            if (placeableMo5543measureBRTryo0 != null) {
                arrayList4.add(placeableMo5543measureBRTryo0);
            }
            i19++;
            height6 = i20;
            listSubcompose3 = list;
        }
        int i21 = height6;
        if (arrayList4.isEmpty()) {
            i10 = height3;
            fabPlacement = null;
        } else {
            if (arrayList4.isEmpty()) {
                obj5 = null;
            } else {
                obj5 = arrayList4.get(0);
                int width4 = ((Placeable) obj5).getWidth();
                int iH4 = d0.h(arrayList4);
                if (1 <= iH4) {
                    Object obj12 = obj5;
                    int i22 = width4;
                    int i23 = 1;
                    while (true) {
                        Object obj13 = arrayList4.get(i23);
                        int width5 = ((Placeable) obj13).getWidth();
                        if (i22 < width5) {
                            obj12 = obj13;
                            i22 = width5;
                        }
                        if (i23 == iH4) {
                            break;
                        }
                        i23++;
                    }
                    obj5 = obj12;
                }
            }
            s.d(obj5);
            int width6 = ((Placeable) obj5).getWidth();
            if (arrayList4.isEmpty()) {
                i10 = height3;
                obj6 = null;
            } else {
                obj6 = arrayList4.get(0);
                int height7 = ((Placeable) obj6).getHeight();
                int iH5 = d0.h(arrayList4);
                if (1 <= iH5) {
                    Object obj14 = obj6;
                    int i24 = height7;
                    int i25 = 1;
                    while (true) {
                        Object obj15 = arrayList4.get(i25);
                        i10 = height3;
                        int height8 = ((Placeable) obj15).getHeight();
                        if (i24 < height8) {
                            i24 = height8;
                            obj14 = obj15;
                        }
                        if (i25 == iH5) {
                            break;
                        }
                        i25++;
                        height3 = i10;
                    }
                    obj6 = obj14;
                } else {
                    i10 = height3;
                }
            }
            s.d(obj6);
            int height9 = ((Placeable) obj6).getHeight();
            int i26 = this.$fabPosition;
            FabPosition.Companion companion = FabPosition.Companion;
            if (!FabPosition.m1852equalsimpl0(i26, companion.m1859getStartERTFSPs())) {
                if (!(FabPosition.m1852equalsimpl0(i26, companion.m1857getEndERTFSPs()) ? true : FabPosition.m1852equalsimpl0(i26, companion.m1858getEndOverlayERTFSPs()))) {
                    iMo368roundToPx0680j_4 = (iM6792getMaxWidthimpl - width6) / 2;
                } else if (subcomposeMeasureScope.getLayoutDirection() == LayoutDirection.Ltr) {
                    iMo368roundToPx0680j_42 = subcomposeMeasureScope.mo368roundToPx0680j_4(ScaffoldKt.FabSpacing);
                    iMo368roundToPx0680j_4 = (iM6792getMaxWidthimpl - iMo368roundToPx0680j_42) - width6;
                } else {
                    iMo368roundToPx0680j_4 = subcomposeMeasureScope.mo368roundToPx0680j_4(ScaffoldKt.FabSpacing);
                }
                fabPlacement = new FabPlacement(iMo368roundToPx0680j_4, width6, height9);
            } else if (subcomposeMeasureScope.getLayoutDirection() == LayoutDirection.Ltr) {
                iMo368roundToPx0680j_4 = subcomposeMeasureScope.mo368roundToPx0680j_4(ScaffoldKt.FabSpacing);
                fabPlacement = new FabPlacement(iMo368roundToPx0680j_4, width6, height9);
            } else {
                iMo368roundToPx0680j_42 = subcomposeMeasureScope.mo368roundToPx0680j_4(ScaffoldKt.FabSpacing);
                iMo368roundToPx0680j_4 = (iM6792getMaxWidthimpl - iMo368roundToPx0680j_42) - width6;
                fabPlacement = new FabPlacement(iMo368roundToPx0680j_4, width6, height9);
            }
        }
        List<Measurable> listSubcompose4 = subcomposeMeasureScope.subcompose(ScaffoldLayoutContent.BottomBar, ComposableLambdaKt.composableLambdaInstance(-2146438447, true, new ScaffoldKt$ScaffoldLayout$1$1$bottomBarPlaceables$1(this.$bottomBar)));
        ArrayList arrayList5 = new ArrayList(listSubcompose4.size());
        int size4 = listSubcompose4.size();
        for (int i27 = 0; i27 < size4; i27++) {
            arrayList5.add(listSubcompose4.get(i27).mo5543measureBRTryo0(jM6782copyZbe2FdA$default));
        }
        if (arrayList5.isEmpty()) {
            obj4 = null;
        } else {
            obj4 = arrayList5.get(0);
            int height10 = ((Placeable) obj4).getHeight();
            int iH6 = d0.h(arrayList5);
            if (1 <= iH6) {
                int i28 = 1;
                while (true) {
                    Object obj16 = arrayList5.get(i28);
                    int height11 = ((Placeable) obj16).getHeight();
                    if (height10 < height11) {
                        height10 = height11;
                        obj4 = obj16;
                    }
                    if (i28 == iH6) {
                        break;
                    }
                    i28++;
                }
            }
        }
        Placeable placeable4 = (Placeable) obj4;
        Integer numValueOf = placeable4 != null ? Integer.valueOf(placeable4.getHeight()) : null;
        Integer numValueOf2 = fabPlacement != null ? Integer.valueOf((numValueOf == null || FabPosition.m1852equalsimpl0(this.$fabPosition, FabPosition.Companion.m1858getEndOverlayERTFSPs())) ? this.$contentWindowInsets.getBottom(subcomposeMeasureScope) + subcomposeMeasureScope.mo368roundToPx0680j_4(ScaffoldKt.FabSpacing) + fabPlacement.getHeight() : subcomposeMeasureScope.mo368roundToPx0680j_4(ScaffoldKt.FabSpacing) + fabPlacement.getHeight() + numValueOf.intValue()) : null;
        int iIntValue = i21 != 0 ? i21 + (numValueOf2 != null ? numValueOf2.intValue() : numValueOf != null ? numValueOf.intValue() : this.$contentWindowInsets.getBottom(subcomposeMeasureScope)) : 0;
        List<Measurable> listSubcompose5 = subcomposeMeasureScope.subcompose(ScaffoldLayoutContent.MainContent, ComposableLambdaKt.composableLambdaInstance(-1213360416, true, new ScaffoldKt$ScaffoldLayout$1$1$bodyContentPlaceables$1(this.$contentWindowInsets, subcomposeMeasureScope, arrayList3, i10, arrayList5, numValueOf, this.$content)));
        ArrayList arrayList6 = new ArrayList(listSubcompose5.size());
        int size5 = listSubcompose5.size();
        for (int i29 = 0; i29 < size5; i29++) {
            arrayList6.add(listSubcompose5.get(i29).mo5543measureBRTryo0(jM6782copyZbe2FdA$default));
        }
        return MeasureScope.layout$default(subcomposeMeasureScope, iM6792getMaxWidthimpl, iM6791getMaxHeightimpl, null, new AnonymousClass1(arrayList6, arrayList3, arrayList2, arrayList5, fabPlacement, iM6792getMaxWidthimpl, i18, this.$contentWindowInsets, subcomposeMeasureScope, iM6791getMaxHeightimpl, iIntValue, numValueOf, arrayList4, numValueOf2), 4, null);
    }
}
