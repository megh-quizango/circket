package androidx.compose.material3;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.material3.TimePickerSelectionMode;
import androidx.compose.material3.tokens.TimeInputTokens;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.input.key.KeyInputModifierKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.input.ImeAction;
import androidx.compose.ui.text.input.KeyboardType;
import androidx.compose.ui.text.input.PlatformImeOptions;
import androidx.compose.ui.text.input.TextFieldValue;
import androidx.compose.ui.text.intl.LocaleList;
import d9.r0;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.s;
import kotlin.jvm.internal.t;
import s9.e;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class TimePickerKt$TimeInputImpl$1$1 extends t implements e {
    final /* synthetic */ TimePickerColors $colors;
    final /* synthetic */ MutableState<TextFieldValue> $hourValue$delegate;
    final /* synthetic */ MutableState<TextFieldValue> $minuteValue$delegate;
    final /* synthetic */ TimePickerState $state;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TimePickerKt$TimeInputImpl$1$1(MutableState<TextFieldValue> mutableState, TimePickerState timePickerState, TimePickerColors timePickerColors, MutableState<TextFieldValue> mutableState2) {
        super(2);
        this.$hourValue$delegate = mutableState;
        this.$state = timePickerState;
        this.$colors = timePickerColors;
        this.$minuteValue$delegate = mutableState2;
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
            ComposerKt.traceEventStart(1306700887, i10, -1, "androidx.compose.material3.TimeInputImpl.<anonymous>.<anonymous> (TimePicker.kt:987)");
        }
        MutableState<TextFieldValue> mutableState = this.$hourValue$delegate;
        TimePickerState timePickerState = this.$state;
        TimePickerColors timePickerColors = this.$colors;
        MutableState<TextFieldValue> mutableState2 = this.$minuteValue$delegate;
        Modifier.Companion companion = Modifier.Companion;
        MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.Companion.getTop(), composer, 0);
        int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
        CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
        Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, companion);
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
        e eVarV = a5.a.v(companion2, composerM3467constructorimpl, measurePolicyRowMeasurePolicy, composerM3467constructorimpl, currentCompositionLocalMap);
        if (composerM3467constructorimpl.getInserting() || !s.b(composerM3467constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
            a5.a.z(eVarV, currentCompositeKeyHash, composerM3467constructorimpl, currentCompositeKeyHash);
        }
        Updater.m3474setimpl(composerM3467constructorimpl, modifierMaterializeModifier, companion2.getSetModifier());
        RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
        boolean zChanged = composer.changed(mutableState) | composer.changedInstance(timePickerState);
        Object objRememberedValue = composer.rememberedValue();
        if (zChanged || objRememberedValue == Composer.Companion.getEmpty()) {
            objRememberedValue = new TimePickerKt$TimeInputImpl$1$1$1$1$1(timePickerState, mutableState);
            composer.updateRememberedValue(objRememberedValue);
        }
        Modifier modifierOnKeyEvent = KeyInputModifierKt.onKeyEvent(companion, (s9.c) objRememberedValue);
        TextFieldValue textFieldValueTimeInputImpl$lambda$6 = TimePickerKt.TimeInputImpl$lambda$6(mutableState);
        boolean zChangedInstance = composer.changedInstance(timePickerState) | composer.changed(mutableState);
        Object objRememberedValue2 = composer.rememberedValue();
        if (zChangedInstance || objRememberedValue2 == Composer.Companion.getEmpty()) {
            objRememberedValue2 = new TimePickerKt$TimeInputImpl$1$1$1$2$1(timePickerState, mutableState);
            composer.updateRememberedValue(objRememberedValue2);
        }
        s9.c cVar = (s9.c) objRememberedValue2;
        TimePickerSelectionMode.Companion companion3 = TimePickerSelectionMode.Companion;
        int iM2518getHouryecRtBI = companion3.m2518getHouryecRtBI();
        ImeAction.Companion companion4 = ImeAction.Companion;
        int iM6488getNexteUduSuo = companion4.m6488getNexteUduSuo();
        KeyboardType.Companion companion5 = KeyboardType.Companion;
        KeyboardOptions keyboardOptions = new KeyboardOptions(0, (Boolean) null, companion5.m6542getNumberPjHm6EE(), iM6488getNexteUduSuo, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 115, (k) null);
        boolean zChangedInstance2 = composer.changedInstance(timePickerState);
        Object objRememberedValue3 = composer.rememberedValue();
        if (zChangedInstance2 || objRememberedValue3 == Composer.Companion.getEmpty()) {
            objRememberedValue3 = new TimePickerKt$TimeInputImpl$1$1$1$3$1(timePickerState);
            composer.updateRememberedValue(objRememberedValue3);
        }
        TimePickerKt.m2485TimePickerTextField1vLObsk(modifierOnKeyEvent, textFieldValueTimeInputImpl$lambda$6, cVar, timePickerState, iM2518getHouryecRtBI, keyboardOptions, new KeyboardActions(null, null, (s9.c) objRememberedValue3, null, null, null, 59, null), timePickerColors, composer, 24576, 0);
        TimePickerKt.DisplaySeparator(SizeKt.m740sizeVpY3zN4(companion, TimePickerKt.DisplaySeparatorWidth, TimeInputTokens.INSTANCE.m3303getPeriodSelectorContainerHeightD9Ej5fM()), composer, 6);
        boolean zChanged2 = composer.changed(mutableState2) | composer.changedInstance(timePickerState);
        Object objRememberedValue4 = composer.rememberedValue();
        if (zChanged2 || objRememberedValue4 == Composer.Companion.getEmpty()) {
            objRememberedValue4 = new TimePickerKt$TimeInputImpl$1$1$1$4$1(timePickerState, mutableState2);
            composer.updateRememberedValue(objRememberedValue4);
        }
        Modifier modifierOnPreviewKeyEvent = KeyInputModifierKt.onPreviewKeyEvent(companion, (s9.c) objRememberedValue4);
        TextFieldValue textFieldValueTimeInputImpl$lambda$9 = TimePickerKt.TimeInputImpl$lambda$9(mutableState2);
        boolean zChangedInstance3 = composer.changedInstance(timePickerState) | composer.changed(mutableState2);
        Object objRememberedValue5 = composer.rememberedValue();
        if (zChangedInstance3 || objRememberedValue5 == Composer.Companion.getEmpty()) {
            objRememberedValue5 = new TimePickerKt$TimeInputImpl$1$1$1$5$1(timePickerState, mutableState2);
            composer.updateRememberedValue(objRememberedValue5);
        }
        s9.c cVar2 = (s9.c) objRememberedValue5;
        int iM2519getMinuteyecRtBI = companion3.m2519getMinuteyecRtBI();
        KeyboardOptions keyboardOptions2 = new KeyboardOptions(0, (Boolean) null, companion5.m6542getNumberPjHm6EE(), companion4.m6486getDoneeUduSuo(), (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 115, (k) null);
        boolean zChangedInstance4 = composer.changedInstance(timePickerState);
        Object objRememberedValue6 = composer.rememberedValue();
        if (zChangedInstance4 || objRememberedValue6 == Composer.Companion.getEmpty()) {
            objRememberedValue6 = new TimePickerKt$TimeInputImpl$1$1$1$6$1(timePickerState);
            composer.updateRememberedValue(objRememberedValue6);
        }
        TimePickerKt.m2485TimePickerTextField1vLObsk(modifierOnPreviewKeyEvent, textFieldValueTimeInputImpl$lambda$9, cVar2, timePickerState, iM2519getMinuteyecRtBI, keyboardOptions2, new KeyboardActions(null, null, (s9.c) objRememberedValue6, null, null, null, 59, null), timePickerColors, composer, 24576, 0);
        composer.endNode();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }
}
