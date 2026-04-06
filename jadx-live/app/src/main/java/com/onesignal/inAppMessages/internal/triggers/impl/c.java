package com.onesignal.inAppMessages.internal.triggers.impl;

import java.util.Timer;
import java.util.TimerTask;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class c {
    public static final c INSTANCE = new c();

    private c() {
    }

    public final void scheduleTrigger(TimerTask timerTask, String triggerId, long j10) {
        s.g(triggerId, "triggerId");
        com.onesignal.debug.internal.logging.b.debug$default("scheduleTrigger: " + triggerId + " delay: " + j10, null, 2, null);
        new Timer("trigger_timer:".concat(triggerId)).schedule(timerTask, j10);
    }
}
