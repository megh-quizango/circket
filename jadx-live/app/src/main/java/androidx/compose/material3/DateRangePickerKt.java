package androidx.compose.material3;

import androidx.compose.animation.CrossfadeKt;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.material3.internal.CalendarDate;
import androidx.compose.material3.internal.CalendarModel;
import androidx.compose.material3.internal.CalendarMonth;
import androidx.compose.material3.internal.Strings;
import androidx.compose.material3.internal.Strings_androidKt;
import androidx.compose.material3.tokens.DatePickerModalTokens;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.saveable.RememberSaveableKt;
import androidx.compose.runtime.saveable.Saver;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.geometry.SizeKt;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.semantics.CustomAccessibilityAction;
import androidx.compose.ui.semantics.ScrollAxisRange;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.media3.common.C;
import androidx.media3.exoplayer.RendererCapabilities;
import androidx.profileinstaller.ProfileVerifier;
import d9.r0;
import e9.d0;
import ea.c0;
import i9.k;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.internal.t;
import s9.e;
import y9.f;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class DateRangePickerKt {
    private static final PaddingValues DateRangePickerHeadlinePadding;
    private static final PaddingValues DateRangePickerTitlePadding;
    private static final PaddingValues CalendarMonthSubheadPadding = PaddingKt.m690PaddingValuesa9UjIt4$default(Dp.m6839constructorimpl(24), Dp.m6839constructorimpl(20), 0.0f, Dp.m6839constructorimpl(8), 4, null);
    private static final float HeaderHeightOffset = Dp.m6839constructorimpl(60);

    /* JADX INFO: renamed from: androidx.compose.material3.DateRangePickerKt$DateRangePicker$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class AnonymousClass2 extends t implements e {
        final /* synthetic */ DateRangePickerState $state;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(DateRangePickerState dateRangePickerState) {
            super(2);
            this.$state = dateRangePickerState;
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
                ComposerKt.traceEventStart(-162164694, i10, -1, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:97)");
            }
            DateRangePickerDefaults.INSTANCE.m1787DateRangePickerTitlehOD91z4(this.$state.mo1796getDisplayModejFl4v0(), PaddingKt.padding(Modifier.Companion, DateRangePickerKt.DateRangePickerTitlePadding), composer, 432, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX INFO: renamed from: androidx.compose.material3.DateRangePickerKt$DateRangePicker$3, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class AnonymousClass3 extends t implements e {
        final /* synthetic */ DatePickerFormatter $dateFormatter;
        final /* synthetic */ DateRangePickerState $state;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(DateRangePickerState dateRangePickerState, DatePickerFormatter datePickerFormatter) {
            super(2);
            this.$state = dateRangePickerState;
            this.$dateFormatter = datePickerFormatter;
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
                ComposerKt.traceEventStart(-185279404, i10, -1, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:103)");
            }
            DateRangePickerDefaults.INSTANCE.m1786DateRangePickerHeadlinev84Udv0(this.$state.getSelectedStartDateMillis(), this.$state.getSelectedEndDateMillis(), this.$state.mo1796getDisplayModejFl4v0(), this.$dateFormatter, PaddingKt.padding(Modifier.Companion, DateRangePickerKt.DateRangePickerHeadlinePadding), composer, 221184, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX INFO: renamed from: androidx.compose.material3.DateRangePickerKt$DateRangePicker$4, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class AnonymousClass4 extends t implements e {
        final /* synthetic */ DateRangePickerState $state;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass4(DateRangePickerState dateRangePickerState) {
            super(2);
            this.$state = dateRangePickerState;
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
                ComposerKt.traceEventStart(-1490010652, i10, -1, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:123)");
            }
            Modifier modifierPadding = PaddingKt.padding(Modifier.Companion, DatePickerKt.getDatePickerModeTogglePadding());
            int iMo1796getDisplayModejFl4v0 = this.$state.mo1796getDisplayModejFl4v0();
            boolean zChanged = composer.changed(this.$state);
            DateRangePickerState dateRangePickerState = this.$state;
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.Companion.getEmpty()) {
                objRememberedValue = new DateRangePickerKt$DateRangePicker$4$1$1(dateRangePickerState);
                composer.updateRememberedValue(objRememberedValue);
            }
            DatePickerKt.m1768DisplayModeToggleButtontER2X8s(modifierPadding, iMo1796getDisplayModejFl4v0, (s9.c) objRememberedValue, composer, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX INFO: renamed from: androidx.compose.material3.DateRangePickerKt$DateRangePicker$5, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class AnonymousClass5 extends t implements e {
        final /* synthetic */ CalendarModel $calendarModel;
        final /* synthetic */ DatePickerColors $colors;
        final /* synthetic */ DatePickerFormatter $dateFormatter;
        final /* synthetic */ DateRangePickerState $state;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass5(DateRangePickerState dateRangePickerState, CalendarModel calendarModel, DatePickerFormatter datePickerFormatter, DatePickerColors datePickerColors) {
            super(2);
            this.$state = dateRangePickerState;
            this.$calendarModel = calendarModel;
            this.$dateFormatter = datePickerFormatter;
            this.$colors = datePickerColors;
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
                ComposerKt.traceEventStart(-57534331, i10, -1, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:137)");
            }
            Long selectedStartDateMillis = this.$state.getSelectedStartDateMillis();
            Long selectedEndDateMillis = this.$state.getSelectedEndDateMillis();
            long displayedMonthMillis = this.$state.getDisplayedMonthMillis();
            int iMo1796getDisplayModejFl4v0 = this.$state.mo1796getDisplayModejFl4v0();
            boolean zChanged = composer.changed(this.$state);
            DateRangePickerState dateRangePickerState = this.$state;
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.Companion.getEmpty()) {
                objRememberedValue = new DateRangePickerKt$DateRangePicker$5$1$1(dateRangePickerState);
                composer.updateRememberedValue(objRememberedValue);
            }
            e eVar = (e) objRememberedValue;
            boolean zChanged2 = composer.changed(this.$state);
            DateRangePickerState dateRangePickerState2 = this.$state;
            Object objRememberedValue2 = composer.rememberedValue();
            if (zChanged2 || objRememberedValue2 == Composer.Companion.getEmpty()) {
                objRememberedValue2 = new DateRangePickerKt$DateRangePicker$5$2$1(dateRangePickerState2);
                composer.updateRememberedValue(objRememberedValue2);
            }
            DateRangePickerKt.m1790SwitchableDateEntryContentRN2D1Q(selectedStartDateMillis, selectedEndDateMillis, displayedMonthMillis, iMo1796getDisplayModejFl4v0, eVar, (s9.c) objRememberedValue2, this.$calendarModel, this.$state.getYearRange(), this.$dateFormatter, this.$state.getSelectableDates(), this.$colors, composer, 0, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX INFO: renamed from: androidx.compose.material3.DateRangePickerKt$DateRangePicker$6, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class AnonymousClass6 extends t implements e {
        final /* synthetic */ int $$changed;
        final /* synthetic */ int $$default;
        final /* synthetic */ DatePickerColors $colors;
        final /* synthetic */ DatePickerFormatter $dateFormatter;
        final /* synthetic */ e $headline;
        final /* synthetic */ Modifier $modifier;
        final /* synthetic */ boolean $showModeToggle;
        final /* synthetic */ DateRangePickerState $state;
        final /* synthetic */ e $title;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass6(DateRangePickerState dateRangePickerState, Modifier modifier, DatePickerFormatter datePickerFormatter, e eVar, e eVar2, boolean z10, DatePickerColors datePickerColors, int i10, int i11) {
            super(2);
            this.$state = dateRangePickerState;
            this.$modifier = modifier;
            this.$dateFormatter = datePickerFormatter;
            this.$title = eVar;
            this.$headline = eVar2;
            this.$showModeToggle = z10;
            this.$colors = datePickerColors;
            this.$$changed = i10;
            this.$$default = i11;
        }

        @Override // s9.e
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((Composer) obj, ((Number) obj2).intValue());
            return r0.f1833a;
        }

        public final void invoke(Composer composer, int i10) {
            DateRangePickerKt.DateRangePicker(this.$state, this.$modifier, this.$dateFormatter, this.$title, this.$headline, this.$showModeToggle, this.$colors, composer, RecomposeScopeImplKt.updateChangedFlags(this.$$changed | 1), this.$$default);
        }
    }

    /* JADX INFO: renamed from: androidx.compose.material3.DateRangePickerKt$DateRangePickerContent$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class C05092 extends t implements e {
        final /* synthetic */ int $$changed;
        final /* synthetic */ CalendarModel $calendarModel;
        final /* synthetic */ DatePickerColors $colors;
        final /* synthetic */ DatePickerFormatter $dateFormatter;
        final /* synthetic */ long $displayedMonthMillis;
        final /* synthetic */ e $onDatesSelectionChange;
        final /* synthetic */ s9.c $onDisplayedMonthChange;
        final /* synthetic */ SelectableDates $selectableDates;
        final /* synthetic */ Long $selectedEndDateMillis;
        final /* synthetic */ Long $selectedStartDateMillis;
        final /* synthetic */ f $yearRange;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C05092(Long l, Long l4, long j10, e eVar, s9.c cVar, CalendarModel calendarModel, f fVar, DatePickerFormatter datePickerFormatter, SelectableDates selectableDates, DatePickerColors datePickerColors, int i10) {
            super(2);
            this.$selectedStartDateMillis = l;
            this.$selectedEndDateMillis = l4;
            this.$displayedMonthMillis = j10;
            this.$onDatesSelectionChange = eVar;
            this.$onDisplayedMonthChange = cVar;
            this.$calendarModel = calendarModel;
            this.$yearRange = fVar;
            this.$dateFormatter = datePickerFormatter;
            this.$selectableDates = selectableDates;
            this.$colors = datePickerColors;
            this.$$changed = i10;
        }

        @Override // s9.e
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((Composer) obj, ((Number) obj2).intValue());
            return r0.f1833a;
        }

        public final void invoke(Composer composer, int i10) {
            DateRangePickerKt.DateRangePickerContent(this.$selectedStartDateMillis, this.$selectedEndDateMillis, this.$displayedMonthMillis, this.$onDatesSelectionChange, this.$onDisplayedMonthChange, this.$calendarModel, this.$yearRange, this.$dateFormatter, this.$selectableDates, this.$colors, composer, RecomposeScopeImplKt.updateChangedFlags(this.$$changed | 1));
        }
    }

    /* JADX INFO: renamed from: androidx.compose.material3.DateRangePickerKt$VerticalMonthsList$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class AnonymousClass1 extends t implements e {
        final /* synthetic */ CalendarModel $calendarModel;
        final /* synthetic */ DatePickerColors $colors;
        final /* synthetic */ DatePickerFormatter $dateFormatter;
        final /* synthetic */ CalendarMonth $firstMonth;
        final /* synthetic */ LazyListState $lazyListState;
        final /* synthetic */ e $onDatesSelectionChange;
        final /* synthetic */ SelectableDates $selectableDates;
        final /* synthetic */ Long $selectedEndDateMillis;
        final /* synthetic */ Long $selectedStartDateMillis;
        final /* synthetic */ CalendarDate $today;
        final /* synthetic */ f $yearRange;

        /* JADX INFO: renamed from: androidx.compose.material3.DateRangePickerKt$VerticalMonthsList$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
        public static final class C00781 extends t implements s9.c {
            public static final C00781 INSTANCE = new C00781();

            /* JADX INFO: renamed from: androidx.compose.material3.DateRangePickerKt$VerticalMonthsList$1$1$1, reason: invalid class name and collision with other inner class name */
            /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
            public static final class C00791 extends t implements s9.a {
                public static final C00791 INSTANCE = new C00791();

                public C00791() {
                    super(0);
                }

                @Override // s9.a
                public final Float invoke() {
                    return Float.valueOf(0.0f);
                }
            }

            /* JADX INFO: renamed from: androidx.compose.material3.DateRangePickerKt$VerticalMonthsList$1$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
            public static final class AnonymousClass2 extends t implements s9.a {
                public static final AnonymousClass2 INSTANCE = new AnonymousClass2();

                public AnonymousClass2() {
                    super(0);
                }

                @Override // s9.a
                public final Float invoke() {
                    return Float.valueOf(0.0f);
                }
            }

            public C00781() {
                super(1);
            }

            @Override // s9.c
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((SemanticsPropertyReceiver) obj);
                return r0.f1833a;
            }

            public final void invoke(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                SemanticsPropertiesKt.setVerticalScrollAxisRange(semanticsPropertyReceiver, new ScrollAxisRange(C00791.INSTANCE, AnonymousClass2.INSTANCE, false, 4, null));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Long l, Long l4, e eVar, LazyListState lazyListState, f fVar, CalendarModel calendarModel, CalendarMonth calendarMonth, DatePickerFormatter datePickerFormatter, DatePickerColors datePickerColors, CalendarDate calendarDate, SelectableDates selectableDates) {
            super(2);
            this.$selectedStartDateMillis = l;
            this.$selectedEndDateMillis = l4;
            this.$onDatesSelectionChange = eVar;
            this.$lazyListState = lazyListState;
            this.$yearRange = fVar;
            this.$calendarModel = calendarModel;
            this.$firstMonth = calendarMonth;
            this.$dateFormatter = datePickerFormatter;
            this.$colors = datePickerColors;
            this.$today = calendarDate;
            this.$selectableDates = selectableDates;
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
                ComposerKt.traceEventStart(1090773432, i10, -1, "androidx.compose.material3.VerticalMonthsList.<anonymous> (DateRangePicker.kt:763)");
            }
            Object objRememberedValue = composer.rememberedValue();
            Composer.Companion companion = Composer.Companion;
            if (objRememberedValue == companion.getEmpty()) {
                objRememberedValue = a5.a.e(EffectsKt.createCompositionCoroutineScope(k.f2339j, composer), composer);
            }
            c0 coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objRememberedValue).getCoroutineScope();
            Strings.Companion companion2 = Strings.Companion;
            String strM2745getString2EP1pXo = Strings_androidKt.m2745getString2EP1pXo(Strings.m2675constructorimpl(R.string.m3c_date_range_picker_scroll_to_previous_month), composer, 0);
            String strM2745getString2EP1pXo2 = Strings_androidKt.m2745getString2EP1pXo(Strings.m2675constructorimpl(R.string.m3c_date_range_picker_scroll_to_next_month), composer, 0);
            boolean zChanged = composer.changed(this.$selectedStartDateMillis) | composer.changed(this.$selectedEndDateMillis) | composer.changed(this.$onDatesSelectionChange);
            Long l = this.$selectedStartDateMillis;
            Long l4 = this.$selectedEndDateMillis;
            e eVar = this.$onDatesSelectionChange;
            Object objRememberedValue2 = composer.rememberedValue();
            if (zChanged || objRememberedValue2 == companion.getEmpty()) {
                objRememberedValue2 = new DateRangePickerKt$VerticalMonthsList$1$onDateSelectionChange$1$1(l, l4, eVar);
                composer.updateRememberedValue(objRememberedValue2);
            }
            s9.c cVar = (s9.c) objRememberedValue2;
            List listCustomScrollActions = DateRangePickerKt.customScrollActions(this.$lazyListState, coroutineScope, strM2745getString2EP1pXo, strM2745getString2EP1pXo2);
            Modifier modifierSemantics$default = SemanticsModifierKt.semantics$default(Modifier.Companion, false, C00781.INSTANCE, 1, null);
            LazyListState lazyListState = this.$lazyListState;
            boolean zChangedInstance = composer.changedInstance(this.$yearRange) | composer.changedInstance(this.$calendarModel) | composer.changed(this.$firstMonth) | composer.changedInstance(this.$dateFormatter) | composer.changedInstance(listCustomScrollActions) | composer.changed(this.$colors) | composer.changed(this.$selectedStartDateMillis) | composer.changed(this.$selectedEndDateMillis) | composer.changed(cVar) | composer.changed(this.$today) | composer.changed(this.$selectableDates);
            f fVar = this.$yearRange;
            CalendarModel calendarModel = this.$calendarModel;
            CalendarMonth calendarMonth = this.$firstMonth;
            Long l10 = this.$selectedStartDateMillis;
            Long l11 = this.$selectedEndDateMillis;
            CalendarDate calendarDate = this.$today;
            DatePickerFormatter datePickerFormatter = this.$dateFormatter;
            SelectableDates selectableDates = this.$selectableDates;
            DatePickerColors datePickerColors = this.$colors;
            Object objRememberedValue3 = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue3 == companion.getEmpty()) {
                Object dateRangePickerKt$VerticalMonthsList$1$2$1 = new DateRangePickerKt$VerticalMonthsList$1$2$1(fVar, calendarModel, calendarMonth, l10, l11, cVar, calendarDate, datePickerFormatter, selectableDates, datePickerColors, listCustomScrollActions);
                composer.updateRememberedValue(dateRangePickerKt$VerticalMonthsList$1$2$1);
                objRememberedValue3 = dateRangePickerKt$VerticalMonthsList$1$2$1;
            }
            LazyDslKt.LazyColumn(modifierSemantics$default, lazyListState, null, false, null, null, null, false, (s9.c) objRememberedValue3, composer, 0, 252);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX INFO: renamed from: androidx.compose.material3.DateRangePickerKt$VerticalMonthsList$3, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class C05103 extends t implements e {
        final /* synthetic */ int $$changed;
        final /* synthetic */ CalendarModel $calendarModel;
        final /* synthetic */ DatePickerColors $colors;
        final /* synthetic */ DatePickerFormatter $dateFormatter;
        final /* synthetic */ LazyListState $lazyListState;
        final /* synthetic */ e $onDatesSelectionChange;
        final /* synthetic */ s9.c $onDisplayedMonthChange;
        final /* synthetic */ SelectableDates $selectableDates;
        final /* synthetic */ Long $selectedEndDateMillis;
        final /* synthetic */ Long $selectedStartDateMillis;
        final /* synthetic */ f $yearRange;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C05103(LazyListState lazyListState, Long l, Long l4, e eVar, s9.c cVar, CalendarModel calendarModel, f fVar, DatePickerFormatter datePickerFormatter, SelectableDates selectableDates, DatePickerColors datePickerColors, int i10) {
            super(2);
            this.$lazyListState = lazyListState;
            this.$selectedStartDateMillis = l;
            this.$selectedEndDateMillis = l4;
            this.$onDatesSelectionChange = eVar;
            this.$onDisplayedMonthChange = cVar;
            this.$calendarModel = calendarModel;
            this.$yearRange = fVar;
            this.$dateFormatter = datePickerFormatter;
            this.$selectableDates = selectableDates;
            this.$colors = datePickerColors;
            this.$$changed = i10;
        }

        @Override // s9.e
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((Composer) obj, ((Number) obj2).intValue());
            return r0.f1833a;
        }

        public final void invoke(Composer composer, int i10) {
            DateRangePickerKt.VerticalMonthsList(this.$lazyListState, this.$selectedStartDateMillis, this.$selectedEndDateMillis, this.$onDatesSelectionChange, this.$onDisplayedMonthChange, this.$calendarModel, this.$yearRange, this.$dateFormatter, this.$selectableDates, this.$colors, composer, RecomposeScopeImplKt.updateChangedFlags(this.$$changed | 1));
        }
    }

    static {
        float f = 64;
        float f8 = 12;
        DateRangePickerTitlePadding = PaddingKt.m690PaddingValuesa9UjIt4$default(Dp.m6839constructorimpl(f), 0.0f, Dp.m6839constructorimpl(f8), 0.0f, 10, null);
        DateRangePickerHeadlinePadding = PaddingKt.m690PaddingValuesa9UjIt4$default(Dp.m6839constructorimpl(f), 0.0f, Dp.m6839constructorimpl(f8), Dp.m6839constructorimpl(f8), 2, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x020c  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x021d  */
    /* JADX WARN: Removed duplicated region for block: B:139:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00e8  */
    @androidx.compose.runtime.Composable
    @androidx.compose.material3.ExperimentalMaterial3Api
    @androidx.compose.runtime.ComposableInferredTarget(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void DateRangePicker(androidx.compose.material3.DateRangePickerState r25, androidx.compose.ui.Modifier r26, androidx.compose.material3.DatePickerFormatter r27, s9.e r28, s9.e r29, boolean r30, androidx.compose.material3.DatePickerColors r31, androidx.compose.runtime.Composer r32, int r33, int r34) {
        /*
            Method dump skipped, instruction units count: 552
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.DateRangePickerKt.DateRangePicker(androidx.compose.material3.DateRangePickerState, androidx.compose.ui.Modifier, androidx.compose.material3.DatePickerFormatter, s9.e, s9.e, boolean, androidx.compose.material3.DatePickerColors, androidx.compose.runtime.Composer, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:105:0x01cf  */
    @androidx.compose.runtime.ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @androidx.compose.runtime.Composable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void DateRangePickerContent(java.lang.Long r18, java.lang.Long r19, long r20, s9.e r22, s9.c r23, androidx.compose.material3.internal.CalendarModel r24, y9.f r25, androidx.compose.material3.DatePickerFormatter r26, androidx.compose.material3.SelectableDates r27, androidx.compose.material3.DatePickerColors r28, androidx.compose.runtime.Composer r29, int r30) {
        /*
            Method dump skipped, instruction units count: 503
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.DateRangePickerKt.DateRangePickerContent(java.lang.Long, java.lang.Long, long, s9.e, s9.c, androidx.compose.material3.internal.CalendarModel, y9.f, androidx.compose.material3.DatePickerFormatter, androidx.compose.material3.SelectableDates, androidx.compose.material3.DatePickerColors, androidx.compose.runtime.Composer, int):void");
    }

    @ExperimentalMaterial3Api
    /* JADX INFO: renamed from: DateRangePickerState-HVP43zI, reason: not valid java name */
    public static final DateRangePickerState m1788DateRangePickerStateHVP43zI(Locale locale, Long l, Long l4, Long l10, f fVar, int i10, SelectableDates selectableDates) {
        return new DateRangePickerStateImpl(l, l4, l10, fVar, i10, selectableDates, locale, null);
    }

    /* JADX INFO: renamed from: DateRangePickerState-HVP43zI$default, reason: not valid java name */
    public static /* synthetic */ DateRangePickerState m1789DateRangePickerStateHVP43zI$default(Locale locale, Long l, Long l4, Long l10, f fVar, int i10, SelectableDates selectableDates, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            l = null;
        }
        if ((i11 & 4) != 0) {
            l4 = null;
        }
        if ((i11 & 8) != 0) {
            l10 = l;
        }
        if ((i11 & 16) != 0) {
            fVar = DatePickerDefaults.INSTANCE.getYearRange();
        }
        if ((i11 & 32) != 0) {
            i10 = DisplayMode.Companion.m1816getPickerjFl4v0();
        }
        if ((i11 & 64) != 0) {
            selectableDates = DatePickerDefaults.INSTANCE.getAllDates();
        }
        return m1788DateRangePickerStateHVP43zI(locale, l, l4, l10, fVar, i10, selectableDates);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    /* JADX INFO: renamed from: SwitchableDateEntryContent-RN-2D1Q, reason: not valid java name */
    public static final void m1790SwitchableDateEntryContentRN2D1Q(Long l, Long l4, long j10, int i10, e eVar, s9.c cVar, CalendarModel calendarModel, f fVar, DatePickerFormatter datePickerFormatter, SelectableDates selectableDates, DatePickerColors datePickerColors, Composer composer, int i11, int i12) {
        int i13;
        Long l10;
        long j11;
        e eVar2;
        s9.c cVar2;
        CalendarModel calendarModel2;
        f fVar2;
        int i14;
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-532789335);
        if ((i11 & 6) == 0) {
            i13 = (composerStartRestartGroup.changed(l) ? 4 : 2) | i11;
        } else {
            i13 = i11;
        }
        if ((i11 & 48) == 0) {
            l10 = l4;
            i13 |= composerStartRestartGroup.changed(l10) ? 32 : 16;
        } else {
            l10 = l4;
        }
        if ((i11 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            j11 = j10;
            i13 |= composerStartRestartGroup.changed(j11) ? 256 : 128;
        } else {
            j11 = j10;
        }
        if ((i11 & 3072) == 0) {
            i13 |= composerStartRestartGroup.changed(i10) ? 2048 : 1024;
        }
        if ((i11 & 24576) == 0) {
            eVar2 = eVar;
            i13 |= composerStartRestartGroup.changedInstance(eVar2) ? 16384 : 8192;
        } else {
            eVar2 = eVar;
        }
        if ((196608 & i11) == 0) {
            cVar2 = cVar;
            i13 |= composerStartRestartGroup.changedInstance(cVar2) ? 131072 : 65536;
        } else {
            cVar2 = cVar;
        }
        if ((1572864 & i11) == 0) {
            calendarModel2 = calendarModel;
            i13 |= composerStartRestartGroup.changedInstance(calendarModel2) ? 1048576 : 524288;
        } else {
            calendarModel2 = calendarModel;
        }
        if ((12582912 & i11) == 0) {
            fVar2 = fVar;
            i13 |= composerStartRestartGroup.changedInstance(fVar2) ? 8388608 : 4194304;
        } else {
            fVar2 = fVar;
        }
        if ((i11 & 100663296) == 0) {
            i13 |= (i11 & C.BUFFER_FLAG_FIRST_SAMPLE) == 0 ? composerStartRestartGroup.changed(datePickerFormatter) : composerStartRestartGroup.changedInstance(datePickerFormatter) ? 67108864 : 33554432;
        }
        if ((i11 & 805306368) == 0) {
            i13 |= composerStartRestartGroup.changed(selectableDates) ? C.BUFFER_FLAG_LAST_SAMPLE : 268435456;
        }
        if ((i12 & 6) == 0) {
            i14 = i12 | (composerStartRestartGroup.changed(datePickerColors) ? 4 : 2);
        } else {
            i14 = i12;
        }
        if ((i13 & 306783379) == 306783378 && (i14 & 3) == 2 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-532789335, i13, i14, "androidx.compose.material3.SwitchableDateEntryContent (DateRangePicker.kt:661)");
            }
            composer2 = composerStartRestartGroup;
            CrossfadeKt.Crossfade(DisplayMode.m1808boximpl(i10), SemanticsModifierKt.semantics$default(Modifier.Companion, false, DateRangePickerKt$SwitchableDateEntryContent$1.INSTANCE, 1, null), AnimationSpecKt.spring$default(0.0f, 0.0f, null, 7, null), (String) null, ComposableLambdaKt.rememberComposableLambda(-1026642619, true, new DateRangePickerKt$SwitchableDateEntryContent$2(l, l10, j11, eVar2, cVar2, calendarModel2, fVar2, datePickerFormatter, selectableDates, datePickerColors), composerStartRestartGroup, 54), composer2, ((i13 >> 9) & 14) | 24960, 8);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new DateRangePickerKt$SwitchableDateEntryContent$3(l, l4, j10, i10, eVar, cVar, calendarModel, fVar, datePickerFormatter, selectableDates, datePickerColors, i11, i12));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void VerticalMonthsList(LazyListState lazyListState, Long l, Long l4, e eVar, s9.c cVar, CalendarModel calendarModel, f fVar, DatePickerFormatter datePickerFormatter, SelectableDates selectableDates, DatePickerColors datePickerColors, Composer composer, int i10) {
        int i11;
        Long l10;
        Long l11;
        e eVar2;
        Object dateRangePickerKt$VerticalMonthsList$2$1;
        LazyListState lazyListState2 = lazyListState;
        Composer composerStartRestartGroup = composer.startRestartGroup(1257365001);
        if ((i10 & 6) == 0) {
            i11 = (composerStartRestartGroup.changed(lazyListState2) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            l10 = l;
            i11 |= composerStartRestartGroup.changed(l10) ? 32 : 16;
        } else {
            l10 = l;
        }
        if ((i10 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            l11 = l4;
            i11 |= composerStartRestartGroup.changed(l11) ? 256 : 128;
        } else {
            l11 = l4;
        }
        if ((i10 & 3072) == 0) {
            eVar2 = eVar;
            i11 |= composerStartRestartGroup.changedInstance(eVar2) ? 2048 : 1024;
        } else {
            eVar2 = eVar;
        }
        if ((i10 & 24576) == 0) {
            i11 |= composerStartRestartGroup.changedInstance(cVar) ? 16384 : 8192;
        }
        if ((196608 & i10) == 0) {
            i11 |= composerStartRestartGroup.changedInstance(calendarModel) ? 131072 : 65536;
        }
        if ((1572864 & i10) == 0) {
            i11 |= composerStartRestartGroup.changedInstance(fVar) ? 1048576 : 524288;
        }
        if ((12582912 & i10) == 0) {
            i11 |= (16777216 & i10) == 0 ? composerStartRestartGroup.changed(datePickerFormatter) : composerStartRestartGroup.changedInstance(datePickerFormatter) ? 8388608 : 4194304;
        }
        if ((100663296 & i10) == 0) {
            i11 |= composerStartRestartGroup.changed(selectableDates) ? 67108864 : 33554432;
        }
        if ((805306368 & i10) == 0) {
            i11 |= composerStartRestartGroup.changed(datePickerColors) ? C.BUFFER_FLAG_LAST_SAMPLE : 268435456;
        }
        if ((i11 & 306783379) == 306783378 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1257365001, i11, -1, "androidx.compose.material3.VerticalMonthsList (DateRangePicker.kt:753)");
            }
            CalendarDate today = calendarModel.getToday();
            boolean zChanged = composerStartRestartGroup.changed(fVar);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue == Composer.Companion.getEmpty()) {
                objRememberedValue = calendarModel.getMonth(fVar.f4030j, 1);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            CalendarMonth calendarMonth = (CalendarMonth) objRememberedValue;
            int i12 = i11;
            TextKt.ProvideTextStyle(TypographyKt.getValue(DatePickerModalTokens.INSTANCE.getDateLabelTextFont(), composerStartRestartGroup, 6), ComposableLambdaKt.rememberComposableLambda(1090773432, true, new AnonymousClass1(l10, l11, eVar2, lazyListState2, fVar, calendarModel, calendarMonth, datePickerFormatter, datePickerColors, today, selectableDates), composerStartRestartGroup, 54), composerStartRestartGroup, 48);
            int i13 = i12 & 14;
            boolean zChangedInstance = (i13 == 4) | ((57344 & i12) == 16384) | composerStartRestartGroup.changedInstance(calendarModel) | composerStartRestartGroup.changedInstance(fVar);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue2 == Composer.Companion.getEmpty()) {
                lazyListState2 = lazyListState;
                dateRangePickerKt$VerticalMonthsList$2$1 = new DateRangePickerKt$VerticalMonthsList$2$1(lazyListState2, cVar, calendarModel, fVar, null);
                composerStartRestartGroup.updateRememberedValue(dateRangePickerKt$VerticalMonthsList$2$1);
            } else {
                dateRangePickerKt$VerticalMonthsList$2$1 = objRememberedValue2;
                lazyListState2 = lazyListState;
            }
            EffectsKt.LaunchedEffect(lazyListState2, (e) dateRangePickerKt$VerticalMonthsList$2$1, composerStartRestartGroup, i13);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new C05103(lazyListState2, l, l4, eVar, cVar, calendarModel, fVar, datePickerFormatter, selectableDates, datePickerColors, i10));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<CustomAccessibilityAction> customScrollActions(LazyListState lazyListState, c0 c0Var, String str, String str2) {
        return d0.i(new CustomAccessibilityAction(str, new DateRangePickerKt$customScrollActions$scrollUpAction$1(lazyListState, c0Var)), new CustomAccessibilityAction(str2, new DateRangePickerKt$customScrollActions$scrollDownAction$1(lazyListState, c0Var)));
    }

    /* JADX INFO: renamed from: drawRangeBackground-mxwnekA, reason: not valid java name */
    public static final void m1792drawRangeBackgroundmxwnekA(ContentDrawScope contentDrawScope, SelectedRangeInfo selectedRangeInfo, long j10) {
        float fMo374toPx0680j_4 = contentDrawScope.mo374toPx0680j_4(DatePickerKt.getRecommendedSizeForAccessibility());
        float fMo374toPx0680j_42 = contentDrawScope.mo374toPx0680j_4(DatePickerKt.getRecommendedSizeForAccessibility());
        float fMo374toPx0680j_43 = contentDrawScope.mo374toPx0680j_4(DatePickerModalTokens.INSTANCE.m2914getDateStateLayerHeightD9Ej5fM());
        float f = 2;
        float f8 = (fMo374toPx0680j_42 - fMo374toPx0680j_43) / f;
        float f10 = 7;
        float fM3957getWidthimpl = (Size.m3957getWidthimpl(contentDrawScope.mo4700getSizeNHjbRc()) - (f10 * fMo374toPx0680j_4)) / f10;
        long jM2230getGridStartCoordinatesnOccac = selectedRangeInfo.m2230getGridStartCoordinatesnOccac();
        int iM6967getXimpl = IntOffset.m6967getXimpl(jM2230getGridStartCoordinatesnOccac);
        int iM6968getYimpl = IntOffset.m6968getYimpl(jM2230getGridStartCoordinatesnOccac);
        long jM2229getGridEndCoordinatesnOccac = selectedRangeInfo.m2229getGridEndCoordinatesnOccac();
        int iM6967getXimpl2 = IntOffset.m6967getXimpl(jM2229getGridEndCoordinatesnOccac);
        int iM6968getYimpl2 = IntOffset.m6968getYimpl(jM2229getGridEndCoordinatesnOccac);
        float f11 = iM6967getXimpl;
        float f12 = fMo374toPx0680j_4 + fM3957getWidthimpl;
        float f13 = fM3957getWidthimpl / f;
        float fM3957getWidthimpl2 = (f11 * f12) + (selectedRangeInfo.getFirstIsSelectionStart() ? fMo374toPx0680j_4 / f : 0.0f) + f13;
        float f14 = (iM6968getYimpl * fMo374toPx0680j_42) + f8;
        float f15 = iM6967getXimpl2 * f12;
        if (selectedRangeInfo.getLastIsSelectionEnd()) {
            fMo374toPx0680j_4 /= f;
        }
        float fM3957getWidthimpl3 = f15 + fMo374toPx0680j_4 + f13;
        float f16 = (iM6968getYimpl2 * fMo374toPx0680j_42) + f8;
        boolean z10 = contentDrawScope.getLayoutDirection() == LayoutDirection.Rtl;
        if (z10) {
            fM3957getWidthimpl2 = Size.m3957getWidthimpl(contentDrawScope.mo4700getSizeNHjbRc()) - fM3957getWidthimpl2;
            fM3957getWidthimpl3 = Size.m3957getWidthimpl(contentDrawScope.mo4700getSizeNHjbRc()) - fM3957getWidthimpl3;
        }
        float fM3957getWidthimpl4 = fM3957getWidthimpl3;
        DrawScope.m4694drawRectnJ9OG0$default(contentDrawScope, j10, OffsetKt.Offset(fM3957getWidthimpl2, f14), SizeKt.Size(iM6968getYimpl == iM6968getYimpl2 ? fM3957getWidthimpl4 - fM3957getWidthimpl2 : z10 ? -fM3957getWidthimpl2 : Size.m3957getWidthimpl(contentDrawScope.mo4700getSizeNHjbRc()) - fM3957getWidthimpl2, fMo374toPx0680j_43), 0.0f, null, null, 0, MenuKt.InTransitionDuration, null);
        if (iM6968getYimpl != iM6968getYimpl2) {
            for (int i10 = (iM6968getYimpl2 - iM6968getYimpl) - 1; i10 > 0; i10--) {
                DrawScope.m4694drawRectnJ9OG0$default(contentDrawScope, j10, OffsetKt.Offset(0.0f, (i10 * fMo374toPx0680j_42) + f14), SizeKt.Size(Size.m3957getWidthimpl(contentDrawScope.mo4700getSizeNHjbRc()), fMo374toPx0680j_43), 0.0f, null, null, 0, MenuKt.InTransitionDuration, null);
            }
            long jOffset = OffsetKt.Offset(contentDrawScope.getLayoutDirection() == LayoutDirection.Ltr ? 0.0f : Size.m3957getWidthimpl(contentDrawScope.mo4700getSizeNHjbRc()), f16);
            if (z10) {
                fM3957getWidthimpl4 -= Size.m3957getWidthimpl(contentDrawScope.mo4700getSizeNHjbRc());
            }
            DrawScope.m4694drawRectnJ9OG0$default(contentDrawScope, j10, jOffset, SizeKt.Size(fM3957getWidthimpl4, fMo374toPx0680j_43), 0.0f, null, null, 0, MenuKt.InTransitionDuration, null);
        }
    }

    public static final PaddingValues getCalendarMonthSubheadPadding() {
        return CalendarMonthSubheadPadding;
    }

    @Composable
    @ExperimentalMaterial3Api
    /* JADX INFO: renamed from: rememberDateRangePickerState-IlFM19s, reason: not valid java name */
    public static final DateRangePickerState m1793rememberDateRangePickerStateIlFM19s(Long l, Long l4, Long l10, f fVar, int i10, SelectableDates selectableDates, Composer composer, int i11, int i12) {
        Long l11 = (i12 & 1) != 0 ? null : l;
        Long l12 = (i12 & 2) != 0 ? null : l4;
        Long l13 = (i12 & 4) != 0 ? l11 : l10;
        f yearRange = (i12 & 8) != 0 ? DatePickerDefaults.INSTANCE.getYearRange() : fVar;
        int iM1816getPickerjFl4v0 = (i12 & 16) != 0 ? DisplayMode.Companion.m1816getPickerjFl4v0() : i10;
        SelectableDates allDates = (i12 & 32) != 0 ? DatePickerDefaults.INSTANCE.getAllDates() : selectableDates;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-2012087461, i11, -1, "androidx.compose.material3.rememberDateRangePickerState (DateRangePicker.kt:261)");
        }
        Locale localeDefaultLocale = CalendarLocale_androidKt.defaultLocale(composer, 0);
        Object[] objArr = new Object[0];
        Saver<DateRangePickerStateImpl, Object> Saver = DateRangePickerStateImpl.Companion.Saver(allDates, localeDefaultLocale);
        boolean zChangedInstance = ((((i11 & 112) ^ 48) > 32 && composer.changed(l12)) || (i11 & 48) == 32) | ((((i11 & 14) ^ 6) > 4 && composer.changed(l11)) || (i11 & 6) == 4) | ((((i11 & 896) ^ RendererCapabilities.DECODER_SUPPORT_MASK) > 256 && composer.changed(l13)) || (i11 & RendererCapabilities.DECODER_SUPPORT_MASK) == 256) | composer.changedInstance(yearRange) | ((((57344 & i11) ^ 24576) > 16384 && composer.changed(iM1816getPickerjFl4v0)) || (i11 & 24576) == 16384) | ((((458752 & i11) ^ ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) > 131072 && composer.changed(allDates)) || (i11 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 131072) | composer.changedInstance(localeDefaultLocale);
        Object objRememberedValue = composer.rememberedValue();
        if (zChangedInstance || objRememberedValue == Composer.Companion.getEmpty()) {
            Object dateRangePickerKt$rememberDateRangePickerState$1$1 = new DateRangePickerKt$rememberDateRangePickerState$1$1(l11, l12, l13, yearRange, iM1816getPickerjFl4v0, allDates, localeDefaultLocale);
            composer.updateRememberedValue(dateRangePickerKt$rememberDateRangePickerState$1$1);
            objRememberedValue = dateRangePickerKt$rememberDateRangePickerState$1$1;
        }
        DateRangePickerStateImpl dateRangePickerStateImpl = (DateRangePickerStateImpl) RememberSaveableKt.m3583rememberSaveable(objArr, (Saver) Saver, (String) null, (s9.a) objRememberedValue, composer, 0, 4);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return dateRangePickerStateImpl;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void updateDateSelection(long j10, Long l, Long l4, e eVar) {
        if ((l == null && l4 == null) || (l != null && l4 != null)) {
            eVar.invoke(Long.valueOf(j10), null);
        } else if (l == null || j10 < l.longValue()) {
            eVar.invoke(Long.valueOf(j10), null);
        } else {
            eVar.invoke(l, Long.valueOf(j10));
        }
    }
}
