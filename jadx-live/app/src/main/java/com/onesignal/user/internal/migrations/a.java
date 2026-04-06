package com.onesignal.user.internal.migrations;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public interface a extends p5.b {
    boolean isInBadState();

    void recover();

    String recoveryMessage();

    @Override // p5.b
    /* synthetic */ void start();
}
