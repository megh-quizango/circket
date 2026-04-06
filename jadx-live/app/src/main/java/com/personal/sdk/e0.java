package com.personal.sdk;

import android.os.CountDownTimer;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class e0 extends CountDownTimer {
    public e0(long j10) {
        super(j10, 1000L);
    }

    @Override // android.os.CountDownTimer
    public final void onFinish() {
        FlowManage.isNativeTimerFinish = true;
        FlowManage.isNativeTimerStart = false;
    }

    @Override // android.os.CountDownTimer
    public final void onTick(long j10) {
        FlowManage.isNativeTimerFinish = false;
    }
}
