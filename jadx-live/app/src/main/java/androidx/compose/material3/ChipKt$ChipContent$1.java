package androidx.compose.material3;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.internal.TextFieldImplKt;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.layout.LayoutIdKt;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.Dp;
import com.google.firebase.messaging.Constants;
import d9.r0;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.s;
import kotlin.jvm.internal.t;
import s9.e;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class ChipKt$ChipContent$1 extends t implements e {
    final /* synthetic */ e $avatar;
    final /* synthetic */ e $label;
    final /* synthetic */ e $leadingIcon;
    final /* synthetic */ long $leadingIconColor;
    final /* synthetic */ float $minHeight;
    final /* synthetic */ PaddingValues $paddingValues;
    final /* synthetic */ e $trailingIcon;
    final /* synthetic */ long $trailingIconColor;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChipKt$ChipContent$1(float f, PaddingValues paddingValues, e eVar, e eVar2, e eVar3, long j10, e eVar4, long j11) {
        super(2);
        this.$minHeight = f;
        this.$paddingValues = paddingValues;
        this.$avatar = eVar;
        this.$leadingIcon = eVar2;
        this.$trailingIcon = eVar3;
        this.$leadingIconColor = j10;
        this.$label = eVar4;
        this.$trailingIconColor = j11;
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
            ComposerKt.traceEventStart(1748799148, i10, -1, "androidx.compose.material3.ChipContent.<anonymous> (Chip.kt:2056)");
        }
        Modifier.Companion companion = Modifier.Companion;
        Modifier modifierPadding = PaddingKt.padding(SizeKt.m723defaultMinSizeVpY3zN4$default(companion, 0.0f, this.$minHeight, 1, null), this.$paddingValues);
        AnonymousClass1 anonymousClass1 = new MeasurePolicy() { // from class: androidx.compose.material3.ChipKt$ChipContent$1.1

            /* JADX INFO: renamed from: androidx.compose.material3.ChipKt$ChipContent$1$1$1, reason: invalid class name and collision with other inner class name */
            /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
            public static final class C00711 extends t implements s9.c {
                final /* synthetic */ int $height;
                final /* synthetic */ Placeable $labelPlaceable;
                final /* synthetic */ int $leadingIconHeight;
                final /* synthetic */ Placeable $leadingIconPlaceable;
                final /* synthetic */ int $leadingIconWidth;
                final /* synthetic */ int $trailingIconHeight;
                final /* synthetic */ Placeable $trailingIconPlaceable;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C00711(Placeable placeable, int i10, int i11, Placeable placeable2, int i12, Placeable placeable3, int i13) {
                    super(1);
                    this.$leadingIconPlaceable = placeable;
                    this.$leadingIconHeight = i10;
                    this.$height = i11;
                    this.$labelPlaceable = placeable2;
                    this.$leadingIconWidth = i12;
                    this.$trailingIconPlaceable = placeable3;
                    this.$trailingIconHeight = i13;
                }

                @Override // s9.c
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((Placeable.PlacementScope) obj);
                    return r0.f1833a;
                }

                public final void invoke(Placeable.PlacementScope placementScope) {
                    Placeable.PlacementScope placementScope2;
                    Placeable placeable = this.$leadingIconPlaceable;
                    if (placeable != null) {
                        Placeable.PlacementScope.placeRelative$default(placementScope, placeable, 0, Alignment.Companion.getCenterVertically().align(this.$leadingIconHeight, this.$height), 0.0f, 4, null);
                        placementScope2 = placementScope;
                    } else {
                        placementScope2 = placementScope;
                    }
                    Placeable.PlacementScope.placeRelative$default(placementScope2, this.$labelPlaceable, this.$leadingIconWidth, 0, 0.0f, 4, null);
                    Placeable placeable2 = this.$trailingIconPlaceable;
                    if (placeable2 != null) {
                        Placeable.PlacementScope.placeRelative$default(placementScope2, placeable2, this.$labelPlaceable.getWidth() + this.$leadingIconWidth, Alignment.Companion.getCenterVertically().align(this.$trailingIconHeight, this.$height), 0.0f, 4, null);
                    }
                }
            }

            @Override // androidx.compose.ui.layout.MeasurePolicy
            /* JADX INFO: renamed from: measure-3p2s80s */
            public final MeasureResult mo30measure3p2s80s(MeasureScope measureScope, List<? extends Measurable> list, long j10) {
                Measurable measurable;
                Measurable measurable2;
                int size = list.size();
                int i11 = 0;
                while (true) {
                    if (i11 >= size) {
                        measurable = null;
                        break;
                    }
                    measurable = list.get(i11);
                    if (s.b(LayoutIdKt.getLayoutId(measurable), "leadingIcon")) {
                        break;
                    }
                    i11++;
                }
                Measurable measurable3 = measurable;
                Placeable placeableMo5543measureBRTryo0 = measurable3 != null ? measurable3.mo5543measureBRTryo0(Constraints.m6782copyZbe2FdA$default(j10, 0, 0, 0, 0, 10, null)) : null;
                int iWidthOrZero = TextFieldImplKt.widthOrZero(placeableMo5543measureBRTryo0);
                int iHeightOrZero = TextFieldImplKt.heightOrZero(placeableMo5543measureBRTryo0);
                int size2 = list.size();
                int i12 = 0;
                while (true) {
                    if (i12 >= size2) {
                        measurable2 = null;
                        break;
                    }
                    measurable2 = list.get(i12);
                    if (s.b(LayoutIdKt.getLayoutId(measurable2), "trailingIcon")) {
                        break;
                    }
                    i12++;
                }
                Measurable measurable4 = measurable2;
                Placeable placeableMo5543measureBRTryo02 = measurable4 != null ? measurable4.mo5543measureBRTryo0(Constraints.m6782copyZbe2FdA$default(j10, 0, 0, 0, 0, 10, null)) : null;
                int iWidthOrZero2 = TextFieldImplKt.widthOrZero(placeableMo5543measureBRTryo02);
                int iHeightOrZero2 = TextFieldImplKt.heightOrZero(placeableMo5543measureBRTryo02);
                int size3 = list.size();
                for (int i13 = 0; i13 < size3; i13++) {
                    Measurable measurable5 = list.get(i13);
                    if (s.b(LayoutIdKt.getLayoutId(measurable5), Constants.ScionAnalytics.PARAM_LABEL)) {
                        Placeable placeableMo5543measureBRTryo03 = measurable5.mo5543measureBRTryo0(ConstraintsKt.m6812offsetNN6EwU$default(j10, -(iWidthOrZero + iWidthOrZero2), 0, 2, null));
                        int width = placeableMo5543measureBRTryo03.getWidth() + iWidthOrZero + iWidthOrZero2;
                        int iMax = Math.max(iHeightOrZero, Math.max(placeableMo5543measureBRTryo03.getHeight(), iHeightOrZero2));
                        return MeasureScope.layout$default(measureScope, width, iMax, null, new C00711(placeableMo5543measureBRTryo0, iHeightOrZero, iMax, placeableMo5543measureBRTryo03, iWidthOrZero, placeableMo5543measureBRTryo02, iHeightOrZero2), 4, null);
                    }
                }
                throw new NoSuchElementException("Collection contains no element matching the predicate.");
            }
        };
        e eVar = this.$avatar;
        e eVar2 = this.$leadingIcon;
        e eVar3 = this.$trailingIcon;
        long j10 = this.$leadingIconColor;
        e eVar4 = this.$label;
        long j11 = this.$trailingIconColor;
        int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
        CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
        Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierPadding);
        ComposeUiNode.Companion companion2 = ComposeUiNode.Companion;
        s9.a constructor = companion2.getConstructor();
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
        Updater.m3474setimpl(composerM3467constructorimpl, anonymousClass1, companion2.getSetMeasurePolicy());
        Updater.m3474setimpl(composerM3467constructorimpl, currentCompositionLocalMap, companion2.getSetResolvedCompositionLocals());
        e setCompositeKeyHash = companion2.getSetCompositeKeyHash();
        if (composerM3467constructorimpl.getInserting() || !s.b(composerM3467constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
            a5.a.z(setCompositeKeyHash, currentCompositeKeyHash, composerM3467constructorimpl, currentCompositeKeyHash);
        }
        Updater.m3474setimpl(composerM3467constructorimpl, modifierMaterializeModifier, companion2.getSetModifier());
        composer.startReplaceGroup(-1293169671);
        if (eVar != null || eVar2 != null) {
            Modifier modifierLayoutId = LayoutIdKt.layoutId(companion, "leadingIcon");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getCenter(), false);
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer, modifierLayoutId);
            s9.a constructor2 = companion2.getConstructor();
            if (composer.getApplier() == null) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor2);
            } else {
                composer.useNode();
            }
            Composer composerM3467constructorimpl2 = Updater.m3467constructorimpl(composer);
            e eVarV = a5.a.v(companion2, composerM3467constructorimpl2, measurePolicyMaybeCachedBoxMeasurePolicy, composerM3467constructorimpl2, currentCompositionLocalMap2);
            if (composerM3467constructorimpl2.getInserting() || !s.b(composerM3467constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                a5.a.z(eVarV, currentCompositeKeyHash2, composerM3467constructorimpl2, currentCompositeKeyHash2);
            }
            Updater.m3474setimpl(composerM3467constructorimpl2, modifierMaterializeModifier2, companion2.getSetModifier());
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            if (eVar != null) {
                composer.startReplaceGroup(832680499);
                eVar.invoke(composer, 0);
                composer.endReplaceGroup();
            } else if (eVar2 != null) {
                composer.startReplaceGroup(832788565);
                CompositionLocalKt.CompositionLocalProvider(ContentColorKt.getLocalContentColor().provides(Color.m4122boximpl(j10)), eVar2, composer, ProvidedValue.$stable);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(833040347);
                composer.endReplaceGroup();
            }
            composer.endNode();
        }
        composer.endReplaceGroup();
        Modifier modifierM694paddingVpY3zN4 = PaddingKt.m694paddingVpY3zN4(LayoutIdKt.layoutId(companion, Constants.ScionAnalytics.PARAM_LABEL), ChipKt.HorizontalElementsPadding, Dp.m6839constructorimpl(0));
        Arrangement.Horizontal start = Arrangement.INSTANCE.getStart();
        Alignment.Companion companion3 = Alignment.Companion;
        MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(start, companion3.getCenterVertically(), composer, 54);
        int currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
        CompositionLocalMap currentCompositionLocalMap3 = composer.getCurrentCompositionLocalMap();
        Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer, modifierM694paddingVpY3zN4);
        s9.a constructor3 = companion2.getConstructor();
        if (composer.getApplier() == null) {
            ComposablesKt.invalidApplier();
        }
        composer.startReusableNode();
        if (composer.getInserting()) {
            composer.createNode(constructor3);
        } else {
            composer.useNode();
        }
        Composer composerM3467constructorimpl3 = Updater.m3467constructorimpl(composer);
        e eVarV2 = a5.a.v(companion2, composerM3467constructorimpl3, measurePolicyRowMeasurePolicy, composerM3467constructorimpl3, currentCompositionLocalMap3);
        if (composerM3467constructorimpl3.getInserting() || !s.b(composerM3467constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
            a5.a.z(eVarV2, currentCompositeKeyHash3, composerM3467constructorimpl3, currentCompositeKeyHash3);
        }
        Updater.m3474setimpl(composerM3467constructorimpl3, modifierMaterializeModifier3, companion2.getSetModifier());
        RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
        eVar4.invoke(composer, 0);
        composer.endNode();
        composer.startReplaceGroup(-1293135324);
        if (eVar3 != null) {
            Modifier modifierLayoutId2 = LayoutIdKt.layoutId(companion, "trailingIcon");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(companion3.getCenter(), false);
            int currentCompositeKeyHash4 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap4 = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composer, modifierLayoutId2);
            s9.a constructor4 = companion2.getConstructor();
            if (composer.getApplier() == null) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor4);
            } else {
                composer.useNode();
            }
            Composer composerM3467constructorimpl4 = Updater.m3467constructorimpl(composer);
            e eVarV3 = a5.a.v(companion2, composerM3467constructorimpl4, measurePolicyMaybeCachedBoxMeasurePolicy2, composerM3467constructorimpl4, currentCompositionLocalMap4);
            if (composerM3467constructorimpl4.getInserting() || !s.b(composerM3467constructorimpl4.rememberedValue(), Integer.valueOf(currentCompositeKeyHash4))) {
                a5.a.z(eVarV3, currentCompositeKeyHash4, composerM3467constructorimpl4, currentCompositeKeyHash4);
            }
            Updater.m3474setimpl(composerM3467constructorimpl4, modifierMaterializeModifier4, companion2.getSetModifier());
            BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
            CompositionLocalKt.CompositionLocalProvider(ContentColorKt.getLocalContentColor().provides(Color.m4122boximpl(j11)), eVar3, composer, ProvidedValue.$stable);
            composer.endNode();
        }
        if (a5.a.B(composer)) {
            ComposerKt.traceEventEnd();
        }
    }
}
