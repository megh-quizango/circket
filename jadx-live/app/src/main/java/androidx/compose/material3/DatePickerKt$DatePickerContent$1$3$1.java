package androidx.compose.material3;

import androidx.compose.runtime.MutableState;
import d9.r0;
import kotlin.jvm.internal.t;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class DatePickerKt$DatePickerContent$1$3$1 extends t implements s9.a {
    final /* synthetic */ MutableState<Boolean> $yearPickerVisible$delegate;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DatePickerKt$DatePickerContent$1$3$1(MutableState<Boolean> mutableState) {
        super(0);
        this.$yearPickerVisible$delegate = mutableState;
    }

    @Override // s9.a
    public /* bridge */ /* synthetic */ Object invoke() {
        m1775invoke();
        return r0.f1833a;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m1775invoke() {
        DatePickerKt.DatePickerContent$lambda$9(this.$yearPickerVisible$delegate, !DatePickerKt.DatePickerContent$lambda$8(r0));
    }
}
