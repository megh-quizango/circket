package androidx.compose.material3;

import d9.r0;
import kotlin.jvm.internal.t;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class DatePickerKt$YearPicker$1$2$1$1$2$1 extends t implements s9.a {
    final /* synthetic */ s9.c $onYearSelected;
    final /* synthetic */ int $selectedYear;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DatePickerKt$YearPicker$1$2$1$1$2$1(s9.c cVar, int i10) {
        super(0);
        this.$onYearSelected = cVar;
        this.$selectedYear = i10;
    }

    @Override // s9.a
    public /* bridge */ /* synthetic */ Object invoke() {
        m1781invoke();
        return r0.f1833a;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m1781invoke() {
        this.$onYearSelected.invoke(Integer.valueOf(this.$selectedYear));
    }
}
