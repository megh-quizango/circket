package androidx.compose.material3;

import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.lazy.grid.LazyGridItemScope;
import androidx.compose.foundation.lazy.grid.LazyGridScope;
import androidx.compose.foundation.lazy.grid.LazyGridState;
import androidx.compose.material3.internal.Strings;
import androidx.compose.material3.internal.Strings_androidKt;
import androidx.compose.material3.tokens.DatePickerModalTokens;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import d9.r0;
import ea.c0;
import java.util.Arrays;
import java.util.Collection;
import kotlin.jvm.internal.s;
import kotlin.jvm.internal.t;
import s9.e;
import s9.g;
import y9.f;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class DatePickerKt$YearPicker$1$2$1 extends t implements s9.c {
    final /* synthetic */ DatePickerColors $colors;
    final /* synthetic */ c0 $coroutineScope;
    final /* synthetic */ int $currentYear;
    final /* synthetic */ int $displayedYear;
    final /* synthetic */ LazyGridState $lazyGridState;
    final /* synthetic */ s9.c $onYearSelected;
    final /* synthetic */ String $scrollToEarlierYearsLabel;
    final /* synthetic */ String $scrollToLaterYearsLabel;
    final /* synthetic */ SelectableDates $selectableDates;
    final /* synthetic */ f $yearRange;

    /* JADX INFO: renamed from: androidx.compose.material3.DatePickerKt$YearPicker$1$2$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class AnonymousClass1 extends t implements g {
        final /* synthetic */ DatePickerColors $colors;
        final /* synthetic */ c0 $coroutineScope;
        final /* synthetic */ int $currentYear;
        final /* synthetic */ int $displayedYear;
        final /* synthetic */ LazyGridState $lazyGridState;
        final /* synthetic */ s9.c $onYearSelected;
        final /* synthetic */ String $scrollToEarlierYearsLabel;
        final /* synthetic */ String $scrollToLaterYearsLabel;
        final /* synthetic */ SelectableDates $selectableDates;
        final /* synthetic */ f $yearRange;

        /* JADX INFO: renamed from: androidx.compose.material3.DatePickerKt$YearPicker$1$2$1$1$3, reason: invalid class name */
        /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
        public static final class AnonymousClass3 extends t implements e {
            final /* synthetic */ String $localizedYear;

            /* JADX INFO: renamed from: androidx.compose.material3.DatePickerKt$YearPicker$1$2$1$1$3$1, reason: invalid class name and collision with other inner class name */
            /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
            public static final class C00771 extends t implements s9.c {
                public static final C00771 INSTANCE = new C00771();

                public C00771() {
                    super(1);
                }

                public final void invoke(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                }

                @Override // s9.c
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((SemanticsPropertyReceiver) obj);
                    return r0.f1833a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass3(String str) {
                super(2);
                this.$localizedYear = str;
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
                    ComposerKt.traceEventStart(882189459, i10, -1, "androidx.compose.material3.YearPicker.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DatePicker.kt:2054)");
                }
                TextKt.m2457Text4IGK_g(this.$localizedYear, SemanticsModifierKt.clearAndSetSemantics(Modifier.Companion, C00771.INSTANCE), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m6716boximpl(TextAlign.Companion.m6723getCentere0LSkKk()), 0L, 0, false, 0, 0, (s9.c) null, (TextStyle) null, composer, 0, 0, 130556);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(f fVar, LazyGridState lazyGridState, c0 c0Var, String str, String str2, int i10, int i11, s9.c cVar, SelectableDates selectableDates, DatePickerColors datePickerColors) {
            super(4);
            this.$yearRange = fVar;
            this.$lazyGridState = lazyGridState;
            this.$coroutineScope = c0Var;
            this.$scrollToEarlierYearsLabel = str;
            this.$scrollToLaterYearsLabel = str2;
            this.$displayedYear = i10;
            this.$currentYear = i11;
            this.$onYearSelected = cVar;
            this.$selectableDates = selectableDates;
            this.$colors = datePickerColors;
        }

        @Override // s9.g
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
            invoke((LazyGridItemScope) obj, ((Number) obj2).intValue(), (Composer) obj3, ((Number) obj4).intValue());
            return r0.f1833a;
        }

        @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
        @Composable
        public final void invoke(LazyGridItemScope lazyGridItemScope, int i10, Composer composer, int i11) {
            int i12;
            if ((i11 & 48) == 0) {
                i12 = i11 | (composer.changed(i10) ? 32 : 16);
            } else {
                i12 = i11;
            }
            if ((i12 & 145) == 144 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1040623618, i12, -1, "androidx.compose.material3.YearPicker.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DatePicker.kt:2014)");
            }
            int i13 = i10 + this.$yearRange.f4030j;
            String localString$default = CalendarLocale_jvmKt.toLocalString$default(i13, 0, 0, false, 7, null);
            Modifier.Companion companion = Modifier.Companion;
            DatePickerModalTokens datePickerModalTokens = DatePickerModalTokens.INSTANCE;
            Modifier modifierM732requiredSizeVpY3zN4 = SizeKt.m732requiredSizeVpY3zN4(companion, datePickerModalTokens.m2923getSelectionYearContainerWidthD9Ej5fM(), datePickerModalTokens.m2922getSelectionYearContainerHeightD9Ej5fM());
            boolean zChanged = ((i12 & 112) == 32) | composer.changed(this.$lazyGridState) | composer.changedInstance(this.$coroutineScope) | composer.changed(this.$scrollToEarlierYearsLabel) | composer.changed(this.$scrollToLaterYearsLabel);
            LazyGridState lazyGridState = this.$lazyGridState;
            c0 c0Var = this.$coroutineScope;
            String str = this.$scrollToEarlierYearsLabel;
            String str2 = this.$scrollToLaterYearsLabel;
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.Companion.getEmpty()) {
                DatePickerKt$YearPicker$1$2$1$1$1$1 datePickerKt$YearPicker$1$2$1$1$1$1 = new DatePickerKt$YearPicker$1$2$1$1$1$1(lazyGridState, i10, c0Var, str, str2);
                composer.updateRememberedValue(datePickerKt$YearPicker$1$2$1$1$1$1);
                objRememberedValue = datePickerKt$YearPicker$1$2$1$1$1$1;
            }
            Modifier modifierSemantics$default = SemanticsModifierKt.semantics$default(modifierM732requiredSizeVpY3zN4, false, (s9.c) objRememberedValue, 1, null);
            boolean z10 = i13 == this.$displayedYear;
            boolean z11 = i13 == this.$currentYear;
            boolean zChanged2 = composer.changed(this.$onYearSelected) | composer.changed(i13);
            s9.c cVar = this.$onYearSelected;
            Object objRememberedValue2 = composer.rememberedValue();
            if (zChanged2 || objRememberedValue2 == Composer.Companion.getEmpty()) {
                objRememberedValue2 = new DatePickerKt$YearPicker$1$2$1$1$2$1(cVar, i13);
                composer.updateRememberedValue(objRememberedValue2);
            }
            s9.a aVar = (s9.a) objRememberedValue2;
            boolean zIsSelectableYear = this.$selectableDates.isSelectableYear(i13);
            Strings.Companion companion2 = Strings.Companion;
            DatePickerKt.Year(modifierSemantics$default, z10, z11, aVar, zIsSelectableYear, String.format(Strings_androidKt.m2745getString2EP1pXo(Strings.m2675constructorimpl(R.string.m3c_date_picker_navigate_to_year_description), composer, 0), Arrays.copyOf(new Object[]{localString$default}, 1)), this.$colors, ComposableLambdaKt.rememberComposableLambda(882189459, true, new AnonymousClass3(localString$default), composer, 54), composer, 12582912);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DatePickerKt$YearPicker$1$2$1(f fVar, LazyGridState lazyGridState, c0 c0Var, String str, String str2, int i10, int i11, s9.c cVar, SelectableDates selectableDates, DatePickerColors datePickerColors) {
        super(1);
        this.$yearRange = fVar;
        this.$lazyGridState = lazyGridState;
        this.$coroutineScope = c0Var;
        this.$scrollToEarlierYearsLabel = str;
        this.$scrollToLaterYearsLabel = str2;
        this.$displayedYear = i10;
        this.$currentYear = i11;
        this.$onYearSelected = cVar;
        this.$selectableDates = selectableDates;
        this.$colors = datePickerColors;
    }

    @Override // s9.c
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((LazyGridScope) obj);
        return r0.f1833a;
    }

    public final void invoke(LazyGridScope lazyGridScope) {
        int size;
        Iterable iterable = this.$yearRange;
        s.g(iterable, "<this>");
        if (iterable instanceof Collection) {
            size = ((Collection) iterable).size();
        } else {
            y9.e it = iterable.iterator();
            int i10 = 0;
            while (it.l) {
                it.next();
                i10++;
                if (i10 < 0) {
                    throw new ArithmeticException("Count overflow has happened.");
                }
            }
            size = i10;
        }
        LazyGridScope.items$default(lazyGridScope, size, null, null, null, ComposableLambdaKt.composableLambdaInstance(1040623618, true, new AnonymousClass1(this.$yearRange, this.$lazyGridState, this.$coroutineScope, this.$scrollToEarlierYearsLabel, this.$scrollToLaterYearsLabel, this.$displayedYear, this.$currentYear, this.$onYearSelected, this.$selectableDates, this.$colors)), 14, null);
    }
}
