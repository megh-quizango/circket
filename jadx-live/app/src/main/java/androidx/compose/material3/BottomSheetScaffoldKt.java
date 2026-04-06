package androidx.compose.material3;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.internal.AnchoredDraggableKt;
import androidx.compose.material3.internal.AnchoredDraggableState;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableInferredTarget;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.input.nestedscroll.NestedScrollConnection;
import androidx.compose.ui.input.nestedscroll.NestedScrollModifierKt;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.MultiContentMeasurePolicy;
import androidx.compose.ui.layout.MultiContentMeasurePolicyKt;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.Density;
import androidx.media3.common.C;
import androidx.media3.exoplayer.RendererCapabilities;
import d9.o;
import d9.r0;
import e9.d0;
import ea.c0;
import i9.k;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.s;
import kotlin.jvm.internal.t;
import s9.e;
import s9.f;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class BottomSheetScaffoldKt {

    /* JADX INFO: renamed from: androidx.compose.material3.BottomSheetScaffoldKt$rememberStandardBottomSheetState$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class AnonymousClass1 extends t implements s9.c {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        public AnonymousClass1() {
            super(1);
        }

        @Override // s9.c
        public final Boolean invoke(SheetValue sheetValue) {
            return Boolean.TRUE;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0205  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x02a5  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x02a7  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x02aa  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x02b1  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x02ba  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x02bd  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x02c4  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x02c8  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x02d3  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x02df  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x02ee  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x02fc  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x0300  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x0309  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x0310  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x0314  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x031b  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x031f  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x0322  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x0326  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x0329  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x0330  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x0338  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x034b  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x0353  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x0368  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x037d  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x0388  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x03f8  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x0400  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x0442  */
    /* JADX WARN: Removed duplicated region for block: B:284:0x0460  */
    /* JADX WARN: Removed duplicated region for block: B:286:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x011f  */
    @androidx.compose.runtime.Composable
    @androidx.compose.material3.ExperimentalMaterial3Api
    @androidx.compose.runtime.ComposableInferredTarget(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][_][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]")
    /* JADX INFO: renamed from: BottomSheetScaffold-sdMYb0k, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m1531BottomSheetScaffoldsdMYb0k(s9.f r34, androidx.compose.ui.Modifier r35, androidx.compose.material3.BottomSheetScaffoldState r36, float r37, float r38, androidx.compose.ui.graphics.Shape r39, long r40, long r42, float r44, float r45, s9.e r46, boolean r47, s9.e r48, s9.f r49, long r50, long r52, s9.f r54, androidx.compose.runtime.Composer r55, int r56, int r57, int r58) {
        /*
            Method dump skipped, instruction units count: 1144
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.BottomSheetScaffoldKt.m1531BottomSheetScaffoldsdMYb0k(s9.f, androidx.compose.ui.Modifier, androidx.compose.material3.BottomSheetScaffoldState, float, float, androidx.compose.ui.graphics.Shape, long, long, float, float, s9.e, boolean, s9.e, s9.f, long, long, s9.f, androidx.compose.runtime.Composer, int, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Composable
    @ComposableInferredTarget(scheme = "[androidx.compose.ui.UiComposable[_][androidx.compose.ui.UiComposable][_][_]]")
    /* JADX INFO: renamed from: BottomSheetScaffoldLayout-2E65NiM, reason: not valid java name */
    public static final void m1532BottomSheetScaffoldLayout2E65NiM(Modifier modifier, e eVar, e eVar2, e eVar3, e eVar4, final s9.a aVar, final SheetState sheetState, long j10, long j11, Composer composer, int i10) {
        int i11;
        e eVar5;
        char c;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1651214892);
        if ((i10 & 6) == 0) {
            i11 = (composerStartRestartGroup.changed(modifier) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= composerStartRestartGroup.changedInstance(eVar) ? 32 : 16;
        }
        if ((i10 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            eVar5 = eVar2;
            i11 |= composerStartRestartGroup.changedInstance(eVar5) ? 256 : 128;
        } else {
            eVar5 = eVar2;
        }
        if ((i10 & 3072) == 0) {
            i11 |= composerStartRestartGroup.changedInstance(eVar3) ? 2048 : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= composerStartRestartGroup.changedInstance(eVar4) ? 16384 : 8192;
        }
        if ((196608 & i10) == 0) {
            i11 |= composerStartRestartGroup.changedInstance(aVar) ? 131072 : 65536;
        }
        if ((1572864 & i10) == 0) {
            i11 |= composerStartRestartGroup.changed(sheetState) ? 1048576 : 524288;
        }
        if ((12582912 & i10) == 0) {
            i11 |= composerStartRestartGroup.changed(j10) ? 8388608 : 4194304;
        }
        if ((100663296 & i10) == 0) {
            c = 2;
            i11 |= composerStartRestartGroup.changed(j11) ? 67108864 : 33554432;
        } else {
            c = 2;
        }
        char c10 = c;
        if ((i11 & 38347923) == 38347922 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1651214892, i11, -1, "androidx.compose.material3.BottomSheetScaffoldLayout (BottomSheetScaffold.kt:354)");
            }
            e eVarM1698getLambda3$material3_release = eVar == null ? ComposableSingletons$BottomSheetScaffoldKt.INSTANCE.m1698getLambda3$material3_release() : eVar;
            ComposableLambda composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(398963586, true, new BottomSheetScaffoldKt$BottomSheetScaffoldLayout$1(modifier, j10, j11, eVar5), composerStartRestartGroup, 54);
            e[] eVarArr = new e[4];
            eVarArr[0] = eVarM1698getLambda3$material3_release;
            eVarArr[1] = composableLambdaRememberComposableLambda;
            eVarArr[c10] = eVar3;
            eVarArr[3] = eVar4;
            List listI = d0.i(eVarArr);
            boolean z10 = ((3670016 & i11) == 1048576) | ((i11 & 458752) == 131072);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (z10 || objRememberedValue == Composer.Companion.getEmpty()) {
                objRememberedValue = new MultiContentMeasurePolicy() { // from class: androidx.compose.material3.BottomSheetScaffoldKt$BottomSheetScaffoldLayout$2$1

                    /* JADX INFO: renamed from: androidx.compose.material3.BottomSheetScaffoldKt$BottomSheetScaffoldLayout$2$1$1, reason: invalid class name */
                    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
                    public static final class AnonymousClass1 extends t implements s9.c {
                        final /* synthetic */ List<Placeable> $bodyPlaceables;
                        final /* synthetic */ int $layoutHeight;
                        final /* synthetic */ int $layoutWidth;
                        final /* synthetic */ s9.a $sheetOffset;
                        final /* synthetic */ List<Placeable> $sheetPlaceables;
                        final /* synthetic */ SheetState $sheetState;
                        final /* synthetic */ List<Placeable> $snackbarPlaceables;
                        final /* synthetic */ int $topBarHeight;
                        final /* synthetic */ List<Placeable> $topBarPlaceables;

                        /* JADX INFO: renamed from: androidx.compose.material3.BottomSheetScaffoldKt$BottomSheetScaffoldLayout$2$1$1$WhenMappings */
                        /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
                        public /* synthetic */ class WhenMappings {
                            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                            static {
                                int[] iArr = new int[SheetValue.values().length];
                                try {
                                    iArr[SheetValue.PartiallyExpanded.ordinal()] = 1;
                                } catch (NoSuchFieldError unused) {
                                }
                                try {
                                    iArr[SheetValue.Expanded.ordinal()] = 2;
                                } catch (NoSuchFieldError unused2) {
                                }
                                try {
                                    iArr[SheetValue.Hidden.ordinal()] = 3;
                                } catch (NoSuchFieldError unused3) {
                                }
                                $EnumSwitchMapping$0 = iArr;
                            }
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        public AnonymousClass1(List<? extends Placeable> list, int i10, List<? extends Placeable> list2, SheetState sheetState, s9.a aVar, int i11, List<? extends Placeable> list3, List<? extends Placeable> list4, int i12) {
                            super(1);
                            this.$sheetPlaceables = list;
                            this.$layoutWidth = i10;
                            this.$snackbarPlaceables = list2;
                            this.$sheetState = sheetState;
                            this.$sheetOffset = aVar;
                            this.$layoutHeight = i11;
                            this.$bodyPlaceables = list3;
                            this.$topBarPlaceables = list4;
                            this.$topBarHeight = i12;
                        }

                        @Override // s9.c
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((Placeable.PlacementScope) obj);
                            return r0.f1833a;
                        }

                        public final void invoke(Placeable.PlacementScope placementScope) {
                            Integer numValueOf;
                            Integer numValueOf2;
                            int iB;
                            List<Placeable> list = this.$sheetPlaceables;
                            Integer numValueOf3 = null;
                            if (list.isEmpty()) {
                                numValueOf = null;
                            } else {
                                numValueOf = Integer.valueOf(list.get(0).getWidth());
                                int iH = d0.h(list);
                                if (1 <= iH) {
                                    int i10 = 1;
                                    while (true) {
                                        Integer numValueOf4 = Integer.valueOf(list.get(i10).getWidth());
                                        if (numValueOf4.compareTo(numValueOf) > 0) {
                                            numValueOf = numValueOf4;
                                        }
                                        if (i10 == iH) {
                                            break;
                                        } else {
                                            i10++;
                                        }
                                    }
                                }
                            }
                            int iMax = Integer.max(0, (this.$layoutWidth - (numValueOf != null ? numValueOf.intValue() : 0)) / 2);
                            List<Placeable> list2 = this.$snackbarPlaceables;
                            if (list2.isEmpty()) {
                                numValueOf2 = null;
                            } else {
                                numValueOf2 = Integer.valueOf(list2.get(0).getWidth());
                                int iH2 = d0.h(list2);
                                if (1 <= iH2) {
                                    int i11 = 1;
                                    while (true) {
                                        Integer numValueOf5 = Integer.valueOf(list2.get(i11).getWidth());
                                        if (numValueOf5.compareTo(numValueOf2) > 0) {
                                            numValueOf2 = numValueOf5;
                                        }
                                        if (i11 == iH2) {
                                            break;
                                        } else {
                                            i11++;
                                        }
                                    }
                                }
                            }
                            int iIntValue = numValueOf2 != null ? numValueOf2.intValue() : 0;
                            List<Placeable> list3 = this.$snackbarPlaceables;
                            if (!list3.isEmpty()) {
                                numValueOf3 = Integer.valueOf(list3.get(0).getHeight());
                                int iH3 = d0.h(list3);
                                if (1 <= iH3) {
                                    int i12 = 1;
                                    while (true) {
                                        Integer numValueOf6 = Integer.valueOf(list3.get(i12).getHeight());
                                        if (numValueOf6.compareTo(numValueOf3) > 0) {
                                            numValueOf3 = numValueOf6;
                                        }
                                        if (i12 == iH3) {
                                            break;
                                        } else {
                                            i12++;
                                        }
                                    }
                                }
                            }
                            int iIntValue2 = numValueOf3 != null ? numValueOf3.intValue() : 0;
                            int i13 = (this.$layoutWidth - iIntValue) / 2;
                            int i14 = WhenMappings.$EnumSwitchMapping$0[this.$sheetState.getCurrentValue().ordinal()];
                            if (i14 == 1) {
                                iB = u9.c.b(((Number) this.$sheetOffset.invoke()).floatValue());
                            } else {
                                if (i14 != 2 && i14 != 3) {
                                    throw new o();
                                }
                                iB = this.$layoutHeight;
                            }
                            int i15 = iB - iIntValue2;
                            List<Placeable> list4 = this.$bodyPlaceables;
                            int i16 = this.$topBarHeight;
                            int size = list4.size();
                            for (int i17 = 0; i17 < size; i17++) {
                                Placeable.PlacementScope.placeRelative$default(placementScope, list4.get(i17), 0, i16, 0.0f, 4, null);
                            }
                            List<Placeable> list5 = this.$topBarPlaceables;
                            int size2 = list5.size();
                            for (int i18 = 0; i18 < size2; i18++) {
                                Placeable.PlacementScope.placeRelative$default(placementScope, list5.get(i18), 0, 0, 0.0f, 4, null);
                            }
                            List<Placeable> list6 = this.$sheetPlaceables;
                            int size3 = list6.size();
                            for (int i19 = 0; i19 < size3; i19++) {
                                Placeable.PlacementScope.placeRelative$default(placementScope, list6.get(i19), iMax, 0, 0.0f, 4, null);
                            }
                            List<Placeable> list7 = this.$snackbarPlaceables;
                            int size4 = list7.size();
                            for (int i20 = 0; i20 < size4; i20++) {
                                Placeable.PlacementScope.placeRelative$default(placementScope, list7.get(i20), i13, i15, 0.0f, 4, null);
                            }
                        }
                    }

                    @Override // androidx.compose.ui.layout.MultiContentMeasurePolicy
                    /* JADX INFO: renamed from: measure-3p2s80s */
                    public final MeasureResult mo641measure3p2s80s(MeasureScope measureScope, List<? extends List<? extends Measurable>> list, long j12) {
                        Integer numValueOf;
                        List<? extends Measurable> list2 = list.get(0);
                        int i12 = 1;
                        List<? extends Measurable> list3 = list.get(1);
                        List<? extends Measurable> list4 = list.get(2);
                        List<? extends Measurable> list5 = list.get(3);
                        int iM6792getMaxWidthimpl = Constraints.m6792getMaxWidthimpl(j12);
                        int iM6791getMaxHeightimpl = Constraints.m6791getMaxHeightimpl(j12);
                        long jM6782copyZbe2FdA$default = Constraints.m6782copyZbe2FdA$default(j12, 0, 0, 0, 0, 10, null);
                        ArrayList arrayList = new ArrayList(list4.size());
                        int size = list4.size();
                        for (int i13 = 0; i13 < size; i13++) {
                            arrayList.add(list4.get(i13).mo5543measureBRTryo0(jM6782copyZbe2FdA$default));
                        }
                        ArrayList arrayList2 = new ArrayList(list2.size());
                        int size2 = list2.size();
                        for (int i14 = 0; i14 < size2; i14++) {
                            arrayList2.add(list2.get(i14).mo5543measureBRTryo0(jM6782copyZbe2FdA$default));
                        }
                        if (arrayList2.isEmpty()) {
                            numValueOf = null;
                        } else {
                            numValueOf = Integer.valueOf(((Placeable) arrayList2.get(0)).getHeight());
                            int iH = d0.h(arrayList2);
                            if (1 <= iH) {
                                while (true) {
                                    Integer numValueOf2 = Integer.valueOf(((Placeable) arrayList2.get(i12)).getHeight());
                                    if (numValueOf2.compareTo(numValueOf) > 0) {
                                        numValueOf = numValueOf2;
                                    }
                                    if (i12 == iH) {
                                        break;
                                    }
                                    i12++;
                                }
                            }
                        }
                        int iIntValue = numValueOf != null ? numValueOf.intValue() : 0;
                        long jM6782copyZbe2FdA$default2 = Constraints.m6782copyZbe2FdA$default(jM6782copyZbe2FdA$default, 0, 0, 0, iM6791getMaxHeightimpl - iIntValue, 7, null);
                        ArrayList arrayList3 = new ArrayList(list3.size());
                        int size3 = list3.size();
                        for (int i15 = 0; i15 < size3; i15++) {
                            arrayList3.add(list3.get(i15).mo5543measureBRTryo0(jM6782copyZbe2FdA$default2));
                        }
                        ArrayList arrayList4 = new ArrayList(list5.size());
                        int size4 = list5.size();
                        for (int i16 = 0; i16 < size4; i16++) {
                            arrayList4.add(list5.get(i16).mo5543measureBRTryo0(jM6782copyZbe2FdA$default));
                        }
                        return MeasureScope.layout$default(measureScope, iM6792getMaxWidthimpl, iM6791getMaxHeightimpl, null, new AnonymousClass1(arrayList, iM6792getMaxWidthimpl, arrayList4, sheetState, aVar, iM6791getMaxHeightimpl, arrayList3, arrayList2, iIntValue), 4, null);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            MultiContentMeasurePolicy multiContentMeasurePolicy = (MultiContentMeasurePolicy) objRememberedValue;
            Modifier.Companion companion = Modifier.Companion;
            e eVarCombineAsVirtualLayouts = LayoutKt.combineAsVirtualLayouts(listI);
            boolean zChanged = composerStartRestartGroup.changed(multiContentMeasurePolicy);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue2 == Composer.Companion.getEmpty()) {
                objRememberedValue2 = MultiContentMeasurePolicyKt.createMeasurePolicy(multiContentMeasurePolicy);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            MeasurePolicy measurePolicy = (MeasurePolicy) objRememberedValue2;
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion);
            ComposeUiNode.Companion companion2 = ComposeUiNode.Companion;
            s9.a constructor = companion2.getConstructor();
            if (composerStartRestartGroup.getApplier() == null) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM3467constructorimpl = Updater.m3467constructorimpl(composerStartRestartGroup);
            e eVarV = a5.a.v(companion2, composerM3467constructorimpl, measurePolicy, composerM3467constructorimpl, currentCompositionLocalMap);
            if (composerM3467constructorimpl.getInserting() || !s.b(composerM3467constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                a5.a.z(eVarV, currentCompositeKeyHash, composerM3467constructorimpl, currentCompositeKeyHash);
            }
            Updater.m3474setimpl(composerM3467constructorimpl, modifierMaterializeModifier, companion2.getSetModifier());
            eVarCombineAsVirtualLayouts.invoke(composerStartRestartGroup, 0);
            composerStartRestartGroup.endNode();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new BottomSheetScaffoldKt$BottomSheetScaffoldLayout$3(modifier, eVar, eVar2, eVar3, eVar4, aVar, sheetState, j10, j11, i10));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Composable
    @ComposableInferredTarget(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]")
    /* JADX INFO: renamed from: StandardBottomSheet-w7I5h1o, reason: not valid java name */
    public static final void m1533StandardBottomSheetw7I5h1o(SheetState sheetState, float f, float f8, boolean z10, Shape shape, long j10, long j11, float f10, float f11, e eVar, f fVar, Composer composer, int i10, int i11) {
        int i12;
        int i13;
        c0 c0Var;
        int i14;
        Object obj;
        Modifier modifierNestedScroll$default;
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(721467526);
        if ((i10 & 6) == 0) {
            i12 = (composerStartRestartGroup.changed(sheetState) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            i12 |= composerStartRestartGroup.changed(f) ? 32 : 16;
        }
        if ((i10 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i12 |= composerStartRestartGroup.changed(f8) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i12 |= composerStartRestartGroup.changed(z10) ? 2048 : 1024;
        }
        if ((i10 & 24576) == 0) {
            i12 |= composerStartRestartGroup.changed(shape) ? 16384 : 8192;
        }
        if ((196608 & i10) == 0) {
            i12 |= composerStartRestartGroup.changed(j10) ? 131072 : 65536;
        }
        if ((1572864 & i10) == 0) {
            i12 |= composerStartRestartGroup.changed(j11) ? 1048576 : 524288;
        }
        if ((i10 & 12582912) == 0) {
            i12 |= composerStartRestartGroup.changed(f10) ? 8388608 : 4194304;
        }
        if ((i10 & 100663296) == 0) {
            i12 |= composerStartRestartGroup.changed(f11) ? 67108864 : 33554432;
        }
        if ((805306368 & i10) == 0) {
            i12 |= composerStartRestartGroup.changedInstance(eVar) ? C.BUFFER_FLAG_LAST_SAMPLE : 268435456;
        }
        if ((i11 & 6) == 0) {
            i13 = i11 | (composerStartRestartGroup.changedInstance(fVar) ? 4 : 2);
        } else {
            i13 = i11;
        }
        if ((i12 & 306783379) == 306783378 && (i13 & 3) == 2 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(721467526, i12, i13, "androidx.compose.material3.StandardBottomSheet (BottomSheetScaffold.kt:224)");
            }
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            Composer.Companion companion = Composer.Companion;
            if (objRememberedValue == companion.getEmpty()) {
                objRememberedValue = a5.a.e(EffectsKt.createCompositionCoroutineScope(k.f2339j, composerStartRestartGroup), composerStartRestartGroup);
            }
            c0 coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objRememberedValue).getCoroutineScope();
            Orientation orientation = Orientation.Vertical;
            float fMo374toPx0680j_4 = ((Density) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalDensity())).mo374toPx0680j_4(f);
            composerStartRestartGroup.startReplaceGroup(-1831611516);
            if (z10) {
                Modifier.Companion companion2 = Modifier.Companion;
                boolean zChanged = composerStartRestartGroup.changed(sheetState.getAnchoredDraggableState$material3_release());
                Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (zChanged) {
                    i14 = i12;
                } else {
                    i14 = i12;
                    if (objRememberedValue2 == companion.getEmpty()) {
                    }
                    c0Var = coroutineScope;
                    obj = null;
                    modifierNestedScroll$default = NestedScrollModifierKt.nestedScroll$default(companion2, (NestedScrollConnection) objRememberedValue2, null, 2, null);
                }
                objRememberedValue2 = SheetDefaultsKt.ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection(sheetState, orientation, new BottomSheetScaffoldKt$StandardBottomSheet$nestedScroll$1$1(coroutineScope, sheetState));
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                c0Var = coroutineScope;
                obj = null;
                modifierNestedScroll$default = NestedScrollModifierKt.nestedScroll$default(companion2, (NestedScrollConnection) objRememberedValue2, null, 2, null);
            } else {
                c0Var = coroutineScope;
                i14 = i12;
                obj = null;
                modifierNestedScroll$default = Modifier.Companion;
            }
            composerStartRestartGroup.endReplaceGroup();
            Modifier modifierThen = SizeKt.m729requiredHeightInVpY3zN4$default(SizeKt.fillMaxWidth$default(SizeKt.m745widthInVpY3zN4$default(Modifier.Companion, 0.0f, f8, 1, obj), 0.0f, 1, obj), f, 0.0f, 2, obj).then(modifierNestedScroll$default);
            AnchoredDraggableState<SheetValue> anchoredDraggableState$material3_release = sheetState.getAnchoredDraggableState$material3_release();
            boolean zChanged2 = ((i14 & 14) == 4) | composerStartRestartGroup.changed(fMo374toPx0680j_4);
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (zChanged2 || objRememberedValue3 == companion.getEmpty()) {
                objRememberedValue3 = new BottomSheetScaffoldKt$StandardBottomSheet$1$1(sheetState, fMo374toPx0680j_4);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            int i15 = i14 >> 9;
            composer2 = composerStartRestartGroup;
            SurfaceKt.m2307SurfaceT9BRK9s(AnchoredDraggableKt.anchoredDraggable$default(AnchoredDraggableKt.draggableAnchors(modifierThen, anchoredDraggableState$material3_release, orientation, (e) objRememberedValue3), sheetState.getAnchoredDraggableState$material3_release(), orientation, z10, false, null, 24, null), shape, j10, j11, f10, f11, null, ComposableLambdaKt.rememberComposableLambda(390720907, true, new BottomSheetScaffoldKt$StandardBottomSheet$2(eVar, sheetState, z10, c0Var, fVar), composerStartRestartGroup, 54), composer2, (i15 & 112) | 12582912 | (i15 & 896) | (i15 & 7168) | (57344 & i15) | (i15 & 458752), 64);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new BottomSheetScaffoldKt$StandardBottomSheet$3(sheetState, f, f8, z10, shape, j10, j11, f10, f11, eVar, fVar, i10, i11));
        }
    }

    @Composable
    @ExperimentalMaterial3Api
    public static final BottomSheetScaffoldState rememberBottomSheetScaffoldState(SheetState sheetState, SnackbarHostState snackbarHostState, Composer composer, int i10, int i11) {
        Composer composer2;
        if ((i11 & 1) != 0) {
            composer2 = composer;
            sheetState = rememberStandardBottomSheetState(null, null, false, composer2, 0, 7);
        } else {
            composer2 = composer;
        }
        if ((i11 & 2) != 0) {
            Object objRememberedValue = composer2.rememberedValue();
            if (objRememberedValue == Composer.Companion.getEmpty()) {
                objRememberedValue = new SnackbarHostState();
                composer2.updateRememberedValue(objRememberedValue);
            }
            snackbarHostState = (SnackbarHostState) objRememberedValue;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1474606134, i10, -1, "androidx.compose.material3.rememberBottomSheetScaffoldState (BottomSheetScaffold.kt:180)");
        }
        boolean z10 = ((((i10 & 14) ^ 6) > 4 && composer2.changed(sheetState)) || (i10 & 6) == 4) | ((((i10 & 112) ^ 48) > 32 && composer2.changed(snackbarHostState)) || (i10 & 48) == 32);
        Object objRememberedValue2 = composer2.rememberedValue();
        if (z10 || objRememberedValue2 == Composer.Companion.getEmpty()) {
            objRememberedValue2 = new BottomSheetScaffoldState(sheetState, snackbarHostState);
            composer2.updateRememberedValue(objRememberedValue2);
        }
        BottomSheetScaffoldState bottomSheetScaffoldState = (BottomSheetScaffoldState) objRememberedValue2;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return bottomSheetScaffoldState;
    }

    @Composable
    @ExperimentalMaterial3Api
    public static final SheetState rememberStandardBottomSheetState(SheetValue sheetValue, s9.c cVar, boolean z10, Composer composer, int i10, int i11) {
        if ((i11 & 1) != 0) {
            sheetValue = SheetValue.PartiallyExpanded;
        }
        SheetValue sheetValue2 = sheetValue;
        if ((i11 & 2) != 0) {
            cVar = AnonymousClass1.INSTANCE;
        }
        s9.c cVar2 = cVar;
        if ((i11 & 4) != 0) {
            z10 = true;
        }
        boolean z11 = z10;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(678511581, i10, -1, "androidx.compose.material3.rememberStandardBottomSheetState (BottomSheetScaffold.kt:204)");
        }
        SheetState sheetStateRememberSheetState = SheetDefaultsKt.rememberSheetState(false, cVar2, sheetValue2, z11, composer, (i10 & 112) | ((i10 << 6) & 896) | ((i10 << 3) & 7168), 1);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return sheetStateRememberSheetState;
    }
}
