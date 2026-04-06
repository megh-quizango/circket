package androidx.compose.material3;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.material3.internal.ProvideContentColorTextStyleKt;
import androidx.compose.material3.tokens.DialogTokens;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.media3.exoplayer.RendererCapabilities;
import d9.r0;
import kotlin.jvm.internal.s;
import kotlin.jvm.internal.t;
import s9.e;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class AlertDialogKt$AlertDialogContent$1 extends t implements e {
    final /* synthetic */ long $buttonContentColor;
    final /* synthetic */ e $buttons;
    final /* synthetic */ e $icon;
    final /* synthetic */ long $iconContentColor;
    final /* synthetic */ e $text;
    final /* synthetic */ long $textContentColor;
    final /* synthetic */ e $title;
    final /* synthetic */ long $titleContentColor;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AlertDialogKt$AlertDialogContent$1(e eVar, e eVar2, e eVar3, long j10, long j11, long j12, long j13, e eVar4) {
        super(2);
        this.$icon = eVar;
        this.$title = eVar2;
        this.$text = eVar3;
        this.$iconContentColor = j10;
        this.$titleContentColor = j11;
        this.$textContentColor = j12;
        this.$buttonContentColor = j13;
        this.$buttons = eVar4;
    }

    @Override // s9.e
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((Composer) obj, ((Number) obj2).intValue());
        return r0.f1833a;
    }

    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r12v2 */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public final void invoke(Composer composer, int i10) {
        ComposeUiNode.Companion companion;
        ?? r12;
        if ((i10 & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-2126308228, i10, -1, "androidx.compose.material3.AlertDialogContent.<anonymous> (AlertDialog.kt:300)");
        }
        Modifier.Companion companion2 = Modifier.Companion;
        Modifier modifierPadding = PaddingKt.padding(companion2, AlertDialogKt.DialogPadding);
        e eVar = this.$icon;
        e eVar2 = this.$title;
        e eVar3 = this.$text;
        long j10 = this.$iconContentColor;
        long j11 = this.$titleContentColor;
        long j12 = this.$textContentColor;
        long j13 = this.$buttonContentColor;
        e eVar4 = this.$buttons;
        Arrangement.Vertical top = Arrangement.INSTANCE.getTop();
        Alignment.Companion companion3 = Alignment.Companion;
        MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(top, companion3.getStart(), composer, 0);
        int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
        CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
        Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierPadding);
        ComposeUiNode.Companion companion4 = ComposeUiNode.Companion;
        s9.a constructor = companion4.getConstructor();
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
        e eVarV = a5.a.v(companion4, composerM3467constructorimpl, measurePolicyColumnMeasurePolicy, composerM3467constructorimpl, currentCompositionLocalMap);
        if (composerM3467constructorimpl.getInserting() || !s.b(composerM3467constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
            a5.a.z(eVarV, currentCompositeKeyHash, composerM3467constructorimpl, currentCompositeKeyHash);
        }
        Updater.m3474setimpl(composerM3467constructorimpl, modifierMaterializeModifier, companion4.getSetModifier());
        ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
        composer.startReplaceGroup(-1924971291);
        if (eVar != null) {
            CompositionLocalKt.CompositionLocalProvider(ContentColorKt.getLocalContentColor().provides(Color.m4122boximpl(j10)), ComposableLambdaKt.rememberComposableLambda(934657765, true, new AlertDialogKt$AlertDialogContent$1$1$1$1(columnScopeInstance, eVar), composer, 54), composer, ProvidedValue.$stable | 48);
        }
        composer.endReplaceGroup();
        composer.startReplaceGroup(-1924961479);
        if (eVar2 == null) {
            companion = companion4;
            r12 = 0;
        } else {
            companion = companion4;
            r12 = 0;
            ProvideContentColorTextStyleKt.m2673ProvideContentColorTextStyle3JVO9M(j11, TypographyKt.getValue(DialogTokens.INSTANCE.getHeadlineFont(), composer, 6), ComposableLambdaKt.rememberComposableLambda(434448772, true, new AlertDialogKt$AlertDialogContent$1$1$2$1(columnScopeInstance, eVar, eVar2), composer, 54), composer, RendererCapabilities.DECODER_SUPPORT_MASK);
        }
        composer.endReplaceGroup();
        composer.startReplaceGroup(-1924936431);
        if (eVar3 != null) {
            ProvideContentColorTextStyleKt.m2673ProvideContentColorTextStyle3JVO9M(j12, TypographyKt.getValue(DialogTokens.INSTANCE.getSupportingTextFont(), composer, 6), ComposableLambdaKt.rememberComposableLambda(-796843771, true, new AlertDialogKt$AlertDialogContent$1$1$3$1(columnScopeInstance, eVar3), composer, 54), composer, RendererCapabilities.DECODER_SUPPORT_MASK);
        }
        composer.endReplaceGroup();
        Modifier modifierAlign = columnScopeInstance.align(companion2, companion3.getEnd());
        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(companion3.getTopStart(), r12);
        int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer, r12);
        CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
        Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer, modifierAlign);
        s9.a constructor2 = companion.getConstructor();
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
        e eVarV2 = a5.a.v(companion, composerM3467constructorimpl2, measurePolicyMaybeCachedBoxMeasurePolicy, composerM3467constructorimpl2, currentCompositionLocalMap2);
        if (composerM3467constructorimpl2.getInserting() || !s.b(composerM3467constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
            a5.a.z(eVarV2, currentCompositeKeyHash2, composerM3467constructorimpl2, currentCompositeKeyHash2);
        }
        Updater.m3474setimpl(composerM3467constructorimpl2, modifierMaterializeModifier2, companion.getSetModifier());
        BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
        ProvideContentColorTextStyleKt.m2673ProvideContentColorTextStyle3JVO9M(j13, TypographyKt.getValue(DialogTokens.INSTANCE.getActionLabelTextFont(), composer, 6), eVar4, composer, 0);
        composer.endNode();
        composer.endNode();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }
}
