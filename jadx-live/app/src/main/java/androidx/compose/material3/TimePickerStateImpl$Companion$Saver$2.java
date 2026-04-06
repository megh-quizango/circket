package androidx.compose.material3;

import java.util.List;
import kotlin.jvm.internal.s;
import kotlin.jvm.internal.t;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class TimePickerStateImpl$Companion$Saver$2 extends t implements s9.c {
    public static final TimePickerStateImpl$Companion$Saver$2 INSTANCE = new TimePickerStateImpl$Companion$Saver$2();

    public TimePickerStateImpl$Companion$Saver$2() {
        super(1);
    }

    @Override // s9.c
    public final TimePickerStateImpl invoke(List<? extends Object> list) {
        Object obj = list.get(0);
        s.e(obj, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) obj).intValue();
        Object obj2 = list.get(1);
        s.e(obj2, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue2 = ((Integer) obj2).intValue();
        Object obj3 = list.get(2);
        s.e(obj3, "null cannot be cast to non-null type kotlin.Boolean");
        return new TimePickerStateImpl(iIntValue, iIntValue2, ((Boolean) obj3).booleanValue());
    }
}
