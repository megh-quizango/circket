package androidx.compose.material3;

import androidx.annotation.VisibleForTesting;
import androidx.compose.material3.ListItemType;
import androidx.compose.material3.internal.ProvideContentColorTextStyleKt;
import androidx.compose.material3.internal.TextFieldImplKt;
import androidx.compose.material3.tokens.ListTokens;
import androidx.compose.material3.tokens.TypographyKeyTokens;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableInferredTarget;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.IntrinsicMeasureScope;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.MultiContentMeasurePolicyKt;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.media3.exoplayer.RendererCapabilities;
import d9.r0;
import e9.d0;
import java.util.List;
import kotlin.jvm.internal.s;
import kotlin.jvm.internal.t;
import s9.e;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class ListItemKt {
    private static final float LeadingContentEndPadding;
    private static final float ListItemEndPadding;
    private static final float ListItemStartPadding;
    private static final float TrailingContentStartPadding;
    private static final float ListItemVerticalPadding = Dp.m6839constructorimpl(8);
    private static final float ListItemThreeLineVerticalPadding = Dp.m6839constructorimpl(12);

    /* JADX INFO: renamed from: androidx.compose.material3.ListItemKt$ListItemLayout$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class AnonymousClass1 extends t implements e {
        final /* synthetic */ int $$changed;
        final /* synthetic */ e $headline;
        final /* synthetic */ e $leading;
        final /* synthetic */ e $overline;
        final /* synthetic */ e $supporting;
        final /* synthetic */ e $trailing;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(e eVar, e eVar2, e eVar3, e eVar4, e eVar5, int i10) {
            super(2);
            this.$leading = eVar;
            this.$trailing = eVar2;
            this.$headline = eVar3;
            this.$overline = eVar4;
            this.$supporting = eVar5;
            this.$$changed = i10;
        }

        @Override // s9.e
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((Composer) obj, ((Number) obj2).intValue());
            return r0.f1833a;
        }

        public final void invoke(Composer composer, int i10) {
            ListItemKt.ListItemLayout(this.$leading, this.$trailing, this.$headline, this.$overline, this.$supporting, composer, RecomposeScopeImplKt.updateChangedFlags(this.$$changed | 1));
        }
    }

    /* JADX INFO: renamed from: androidx.compose.material3.ListItemKt$place$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class C05311 extends t implements s9.c {
        final /* synthetic */ int $endPadding;
        final /* synthetic */ Placeable $headlinePlaceable;
        final /* synthetic */ int $height;
        final /* synthetic */ boolean $isThreeLine;
        final /* synthetic */ Placeable $leadingPlaceable;
        final /* synthetic */ Placeable $overlinePlaceable;
        final /* synthetic */ int $startPadding;
        final /* synthetic */ Placeable $supportingPlaceable;
        final /* synthetic */ int $topPadding;
        final /* synthetic */ Placeable $trailingPlaceable;
        final /* synthetic */ int $width;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C05311(Placeable placeable, Placeable placeable2, int i10, boolean z10, int i11, Placeable placeable3, Placeable placeable4, Placeable placeable5, int i12, int i13, int i14) {
            super(1);
            this.$leadingPlaceable = placeable;
            this.$trailingPlaceable = placeable2;
            this.$startPadding = i10;
            this.$isThreeLine = z10;
            this.$topPadding = i11;
            this.$headlinePlaceable = placeable3;
            this.$overlinePlaceable = placeable4;
            this.$supportingPlaceable = placeable5;
            this.$height = i12;
            this.$width = i13;
            this.$endPadding = i14;
        }

        @Override // s9.c
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((Placeable.PlacementScope) obj);
            return r0.f1833a;
        }

        public final void invoke(Placeable.PlacementScope placementScope) {
            Placeable.PlacementScope placementScope2;
            int iAlign;
            Placeable placeable = this.$leadingPlaceable;
            if (placeable != null) {
                int i10 = this.$startPadding;
                boolean z10 = this.$isThreeLine;
                int iAlign2 = this.$topPadding;
                int i11 = this.$height;
                if (!z10) {
                    iAlign2 = Alignment.Companion.getCenterVertically().align(placeable.getHeight(), i11);
                }
                Placeable.PlacementScope.placeRelative$default(placementScope, placeable, i10, iAlign2, 0.0f, 4, null);
                placementScope2 = placementScope;
            } else {
                placementScope2 = placementScope;
            }
            Placeable placeable2 = this.$trailingPlaceable;
            if (placeable2 != null) {
                int i12 = this.$width;
                int i13 = this.$endPadding;
                boolean z11 = this.$isThreeLine;
                int iAlign3 = this.$topPadding;
                int i14 = this.$height;
                int width = (i12 - i13) - placeable2.getWidth();
                if (!z11) {
                    iAlign3 = Alignment.Companion.getCenterVertically().align(placeable2.getHeight(), i14);
                }
                Placeable.PlacementScope.placeRelative$default(placementScope2, placeable2, width, iAlign3, 0.0f, 4, null);
            }
            int iWidthOrZero = TextFieldImplKt.widthOrZero(this.$leadingPlaceable) + this.$startPadding;
            if (this.$isThreeLine) {
                iAlign = this.$topPadding;
            } else {
                iAlign = Alignment.Companion.getCenterVertically().align(TextFieldImplKt.heightOrZero(this.$supportingPlaceable) + TextFieldImplKt.heightOrZero(this.$overlinePlaceable) + TextFieldImplKt.heightOrZero(this.$headlinePlaceable), this.$height);
            }
            int i15 = iAlign;
            Placeable placeable3 = this.$overlinePlaceable;
            if (placeable3 != null) {
                Placeable.PlacementScope.placeRelative$default(placementScope2, placeable3, iWidthOrZero, i15, 0.0f, 4, null);
            }
            int iHeightOrZero = i15 + TextFieldImplKt.heightOrZero(this.$overlinePlaceable);
            Placeable placeable4 = this.$headlinePlaceable;
            if (placeable4 != null) {
                Placeable.PlacementScope.placeRelative$default(placementScope2, placeable4, iWidthOrZero, iHeightOrZero, 0.0f, 4, null);
            }
            int iHeightOrZero2 = iHeightOrZero + TextFieldImplKt.heightOrZero(this.$headlinePlaceable);
            Placeable placeable5 = this.$supportingPlaceable;
            if (placeable5 != null) {
                Placeable.PlacementScope.placeRelative$default(placementScope2, placeable5, iWidthOrZero, iHeightOrZero2, 0.0f, 4, null);
            }
        }
    }

    static {
        float f = 16;
        ListItemStartPadding = Dp.m6839constructorimpl(f);
        ListItemEndPadding = Dp.m6839constructorimpl(f);
        LeadingContentEndPadding = Dp.m6839constructorimpl(f);
        TrailingContentStartPadding = Dp.m6839constructorimpl(f);
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01ed  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0204  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0207  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x021e  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0223  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x023c  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x023f  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x02aa  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x02be  */
    /* JADX WARN: Removed duplicated region for block: B:165:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x00f9  */
    @androidx.compose.runtime.Composable
    @androidx.compose.runtime.ComposableInferredTarget(scheme = "[androidx.compose.ui.UiComposable[_][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]")
    /* JADX INFO: renamed from: ListItem-HXNGIdc, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m1947ListItemHXNGIdc(s9.e r36, androidx.compose.ui.Modifier r37, s9.e r38, s9.e r39, s9.e r40, s9.e r41, androidx.compose.material3.ListItemColors r42, float r43, float r44, androidx.compose.runtime.Composer r45, int r46, int r47) {
        /*
            Method dump skipped, instruction units count: 713
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.ListItemKt.m1947ListItemHXNGIdc(s9.e, androidx.compose.ui.Modifier, s9.e, s9.e, s9.e, s9.e, androidx.compose.material3.ListItemColors, float, float, androidx.compose.runtime.Composer, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Composable
    @ComposableInferredTarget(scheme = "[androidx.compose.ui.UiComposable[_][_][_][_][_]]")
    public static final void ListItemLayout(e eVar, e eVar2, e eVar3, e eVar4, e eVar5, Composer composer, int i10) {
        int i11;
        Composer composerStartRestartGroup = composer.startRestartGroup(2052297037);
        if ((i10 & 6) == 0) {
            i11 = (composerStartRestartGroup.changedInstance(eVar) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= composerStartRestartGroup.changedInstance(eVar2) ? 32 : 16;
        }
        if ((i10 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i11 |= composerStartRestartGroup.changedInstance(eVar3) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= composerStartRestartGroup.changedInstance(eVar4) ? 2048 : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= composerStartRestartGroup.changedInstance(eVar5) ? 16384 : 8192;
        }
        if ((i11 & 9363) == 9362 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2052297037, i11, -1, "androidx.compose.material3.ListItemLayout (ListItem.kt:180)");
            }
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            Composer.Companion companion = Composer.Companion;
            if (objRememberedValue == companion.getEmpty()) {
                objRememberedValue = new ListItemMeasurePolicy();
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            ListItemMeasurePolicy listItemMeasurePolicy = (ListItemMeasurePolicy) objRememberedValue;
            List listI = d0.i(eVar3, eVar4 == null ? ComposableSingletons$ListItemKt.INSTANCE.m1704getLambda1$material3_release() : eVar4, eVar5 == null ? ComposableSingletons$ListItemKt.INSTANCE.m1705getLambda2$material3_release() : eVar5, eVar == null ? ComposableSingletons$ListItemKt.INSTANCE.m1706getLambda3$material3_release() : eVar, eVar2 == null ? ComposableSingletons$ListItemKt.INSTANCE.m1707getLambda4$material3_release() : eVar2);
            Modifier.Companion companion2 = Modifier.Companion;
            e eVarCombineAsVirtualLayouts = LayoutKt.combineAsVirtualLayouts(listI);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == companion.getEmpty()) {
                objRememberedValue2 = MultiContentMeasurePolicyKt.createMeasurePolicy(listItemMeasurePolicy);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            MeasurePolicy measurePolicy = (MeasurePolicy) objRememberedValue2;
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion2);
            ComposeUiNode.Companion companion3 = ComposeUiNode.Companion;
            s9.a constructor = companion3.getConstructor();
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
            e eVarV = a5.a.v(companion3, composerM3467constructorimpl, measurePolicy, composerM3467constructorimpl, currentCompositionLocalMap);
            if (composerM3467constructorimpl.getInserting() || !s.b(composerM3467constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                a5.a.z(eVarV, currentCompositeKeyHash, composerM3467constructorimpl, currentCompositeKeyHash);
            }
            Updater.m3474setimpl(composerM3467constructorimpl, modifierMaterializeModifier, companion3.getSetModifier());
            eVarCombineAsVirtualLayouts.invoke(composerStartRestartGroup, 0);
            composerStartRestartGroup.endNode();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new AnonymousClass1(eVar, eVar2, eVar3, eVar4, eVar5, i10));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Composable
    @ComposableInferredTarget(scheme = "[0[0]]")
    /* JADX INFO: renamed from: ProvideTextStyleFromToken-3J-VO9M, reason: not valid java name */
    public static final void m1948ProvideTextStyleFromToken3JVO9M(long j10, TypographyKeyTokens typographyKeyTokens, e eVar, Composer composer, int i10) {
        int i11;
        long j11;
        e eVar2;
        Composer composerStartRestartGroup = composer.startRestartGroup(1133967795);
        if ((i10 & 6) == 0) {
            i11 = (composerStartRestartGroup.changed(j10) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= composerStartRestartGroup.changed(typographyKeyTokens) ? 32 : 16;
        }
        if ((i10 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i11 |= composerStartRestartGroup.changedInstance(eVar) ? 256 : 128;
        }
        if ((i11 & 147) == 146 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            j11 = j10;
            eVar2 = eVar;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1133967795, i11, -1, "androidx.compose.material3.ProvideTextStyleFromToken (ListItem.kt:657)");
            }
            j11 = j10;
            ProvideContentColorTextStyleKt.m2673ProvideContentColorTextStyle3JVO9M(j11, TypographyKt.getValue(typographyKeyTokens, composerStartRestartGroup, (i11 >> 3) & 14), eVar, composerStartRestartGroup, i11 & 910);
            eVar2 = eVar;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new ListItemKt$ProvideTextStyleFromToken$1(j11, typographyKeyTokens, eVar2, i10));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: calculateHeight-N4Jib3Y, reason: not valid java name */
    public static final int m1953calculateHeightN4Jib3Y(IntrinsicMeasureScope intrinsicMeasureScope, int i10, int i11, int i12, int i13, int i14, int i15, int i16, long j10) {
        ListItemType.Companion companion = ListItemType.Companion;
        int iMax = Math.max(Math.max(Constraints.m6793getMinHeightimpl(j10), intrinsicMeasureScope.mo368roundToPx0680j_4(ListItemType.m1960equalsimpl0(i15, companion.m1965getOneLineAlXitO8()) ? ListTokens.INSTANCE.m3081getListItemOneLineContainerHeightD9Ej5fM() : ListItemType.m1960equalsimpl0(i15, companion.m1967getTwoLineAlXitO8()) ? ListTokens.INSTANCE.m3086getListItemTwoLineContainerHeightD9Ej5fM() : ListTokens.INSTANCE.m3083getListItemThreeLineContainerHeightD9Ej5fM())), Math.max(i10, Math.max(i12 + i13 + i14, i11)) + i16);
        int iM6791getMaxHeightimpl = Constraints.m6791getMaxHeightimpl(j10);
        return iMax > iM6791getMaxHeightimpl ? iM6791getMaxHeightimpl : iMax;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: calculateWidth-yeHjK3Y, reason: not valid java name */
    public static final int m1954calculateWidthyeHjK3Y(IntrinsicMeasureScope intrinsicMeasureScope, int i10, int i11, int i12, int i13, int i14, int i15, long j10) {
        return Constraints.m6788getHasBoundedWidthimpl(j10) ? Constraints.m6792getMaxWidthimpl(j10) : a5.a.c(i15, i10, Math.max(i12, Math.max(i13, i14)), i11);
    }

    public static final float getLeadingContentEndPadding() {
        return LeadingContentEndPadding;
    }

    @VisibleForTesting
    public static /* synthetic */ void getLeadingContentEndPadding$annotations() {
    }

    public static final float getListItemEndPadding() {
        return ListItemEndPadding;
    }

    @VisibleForTesting
    public static /* synthetic */ void getListItemEndPadding$annotations() {
    }

    public static final float getListItemStartPadding() {
        return ListItemStartPadding;
    }

    @VisibleForTesting
    public static /* synthetic */ void getListItemStartPadding$annotations() {
    }

    public static final float getListItemThreeLineVerticalPadding() {
        return ListItemThreeLineVerticalPadding;
    }

    @VisibleForTesting
    public static /* synthetic */ void getListItemThreeLineVerticalPadding$annotations() {
    }

    public static final float getListItemVerticalPadding() {
        return ListItemVerticalPadding;
    }

    @VisibleForTesting
    public static /* synthetic */ void getListItemVerticalPadding$annotations() {
    }

    public static final float getTrailingContentStartPadding() {
        return TrailingContentStartPadding;
    }

    @VisibleForTesting
    public static /* synthetic */ void getTrailingContentStartPadding$annotations() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean isSupportingMultilineHeuristic(Density density, int i10) {
        return i10 > density.mo367roundToPxR2X_6o(TextUnitKt.getSp(30));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MeasureResult place(MeasureScope measureScope, int i10, int i11, Placeable placeable, Placeable placeable2, Placeable placeable3, Placeable placeable4, Placeable placeable5, boolean z10, int i12, int i13, int i14) {
        return MeasureScope.layout$default(measureScope, i10, i11, null, new C05311(placeable, placeable2, i12, z10, i14, placeable3, placeable4, placeable5, i11, i10, i13), 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int subtractConstraintSafely(int i10, int i11) {
        return i10 == Integer.MAX_VALUE ? i10 : i10 - i11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: verticalPadding-yh95HIg, reason: not valid java name */
    public static final float m1955verticalPaddingyh95HIg(int i10) {
        return ListItemType.m1960equalsimpl0(i10, ListItemType.Companion.m1966getThreeLineAlXitO8()) ? ListItemThreeLineVerticalPadding : ListItemVerticalPadding;
    }
}
