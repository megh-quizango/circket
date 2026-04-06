package androidx.compose.material3;

import androidx.compose.runtime.MutableState;
import androidx.compose.ui.input.key.KeyEvent;
import androidx.compose.ui.input.key.KeyEvent_androidKt;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.input.TextFieldValue;
import kotlin.jvm.internal.t;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class TimePickerKt$TimeInputImpl$1$1$1$4$1 extends t implements s9.c {
    final /* synthetic */ MutableState<TextFieldValue> $minuteValue$delegate;
    final /* synthetic */ TimePickerState $state;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TimePickerKt$TimeInputImpl$1$1$1$4$1(TimePickerState timePickerState, MutableState<TextFieldValue> mutableState) {
        super(1);
        this.$state = timePickerState;
        this.$minuteValue$delegate = mutableState;
    }

    @Override // s9.c
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return m2500invokeZmokQxo(((KeyEvent) obj).m5258unboximpl());
    }

    /* JADX INFO: renamed from: invoke-ZmokQxo, reason: not valid java name */
    public final Boolean m2500invokeZmokQxo(android.view.KeyEvent keyEvent) {
        boolean z10 = KeyEvent_androidKt.m5271getUtf16CodePointZmokQxo(keyEvent) == 0 && TextRange.m6306getStartimpl(TimePickerKt.TimeInputImpl$lambda$9(this.$minuteValue$delegate).m6554getSelectiond9O1mEE()) == 0;
        if (z10) {
            this.$state.mo1495setSelection6_8s6DQ(TimePickerSelectionMode.Companion.m2518getHouryecRtBI());
        }
        return Boolean.valueOf(z10);
    }
}
