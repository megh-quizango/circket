package com.onesignal.common.threading;

import ga.h;
import ga.k;
import ga.l;
import ga.m;
import ga.n;
import i9.e;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class d {
    private final h channel = com.bumptech.glide.d.a(-1, 6, null);

    public final Object waitForWake(e<Object> eVar) {
        return this.channel.f(eVar);
    }

    public final void wake(Object obj) {
        Object objH = this.channel.h(obj);
        l lVar = n.b;
        if (objH instanceof m) {
            k kVar = objH instanceof k ? (k) objH : null;
            throw new Exception("WaiterWithValue.wait failed", kVar != null ? kVar.f2204a : null);
        }
    }
}
