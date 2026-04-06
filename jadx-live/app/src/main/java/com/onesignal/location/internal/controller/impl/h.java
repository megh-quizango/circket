package com.onesignal.location.internal.controller.impl;

import android.location.Location;
import d9.r0;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class h implements l6.a {
    @Override // l6.a, com.onesignal.common.events.d
    public boolean getHasSubscribers() {
        return false;
    }

    @Override // l6.a
    public Location getLastLocation() {
        return null;
    }

    @Override // l6.a
    public Object start(i9.e<? super Boolean> eVar) {
        return Boolean.FALSE;
    }

    @Override // l6.a
    public Object stop(i9.e<? super r0> eVar) {
        return r0.f1833a;
    }

    @Override // l6.a, com.onesignal.common.events.d
    public void subscribe(l6.b handler) {
        s.g(handler, "handler");
    }

    @Override // l6.a, com.onesignal.common.events.d
    public void unsubscribe(l6.b handler) {
        s.g(handler, "handler");
    }
}
