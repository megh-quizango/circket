package androidx.compose.material3;

import d9.r0;
import kotlin.jvm.internal.t;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class DatePickerKt$Month$1$1$1$1 extends t implements s9.a {
    final /* synthetic */ long $dateInMillis;
    final /* synthetic */ s9.c $onDateSelectionChange;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DatePickerKt$Month$1$1$1$1(s9.c cVar, long j10) {
        super(0);
        this.$onDateSelectionChange = cVar;
        this.$dateInMillis = j10;
    }

    @Override // s9.a
    public /* bridge */ /* synthetic */ Object invoke() {
        m1778invoke();
        return r0.f1833a;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m1778invoke() {
        this.$onDateSelectionChange.invoke(Long.valueOf(this.$dateInMillis));
    }
}
