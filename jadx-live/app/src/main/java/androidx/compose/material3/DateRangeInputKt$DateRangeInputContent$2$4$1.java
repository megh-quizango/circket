package androidx.compose.material3;

import d9.r0;
import kotlin.jvm.internal.t;
import s9.e;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class DateRangeInputKt$DateRangeInputContent$2$4$1 extends t implements s9.c {
    final /* synthetic */ e $onDatesSelectionChange;
    final /* synthetic */ Long $selectedStartDateMillis;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DateRangeInputKt$DateRangeInputContent$2$4$1(e eVar, Long l) {
        super(1);
        this.$onDatesSelectionChange = eVar;
        this.$selectedStartDateMillis = l;
    }

    @Override // s9.c
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((Long) obj);
        return r0.f1833a;
    }

    public final void invoke(Long l) {
        this.$onDatesSelectionChange.invoke(this.$selectedStartDateMillis, l);
    }
}
