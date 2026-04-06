package androidx.compose.material3;

import java.util.List;
import java.util.Locale;
import kotlin.jvm.internal.s;
import kotlin.jvm.internal.t;
import y9.f;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class DateRangePickerStateImpl$Companion$Saver$2 extends t implements s9.c {
    final /* synthetic */ Locale $locale;
    final /* synthetic */ SelectableDates $selectableDates;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DateRangePickerStateImpl$Companion$Saver$2(SelectableDates selectableDates, Locale locale) {
        super(1);
        this.$selectableDates = selectableDates;
        this.$locale = locale;
    }

    @Override // s9.c
    public final DateRangePickerStateImpl invoke(List<? extends Object> list) {
        Long l = (Long) list.get(0);
        Long l4 = (Long) list.get(1);
        Long l10 = (Long) list.get(2);
        Object obj = list.get(3);
        s.e(obj, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) obj).intValue();
        Object obj2 = list.get(4);
        s.e(obj2, "null cannot be cast to non-null type kotlin.Int");
        f fVar = new f(iIntValue, ((Integer) obj2).intValue());
        Object obj3 = list.get(5);
        s.e(obj3, "null cannot be cast to non-null type kotlin.Int");
        return new DateRangePickerStateImpl(l, l4, l10, fVar, DisplayMode.m1809constructorimpl(((Integer) obj3).intValue()), this.$selectableDates, this.$locale, null);
    }
}
