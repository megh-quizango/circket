package com.onesignal.user.internal.migrations;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public abstract class b implements a {
    @Override // com.onesignal.user.internal.migrations.a
    public abstract /* synthetic */ boolean isInBadState();

    @Override // com.onesignal.user.internal.migrations.a
    public abstract /* synthetic */ void recover();

    @Override // com.onesignal.user.internal.migrations.a
    public abstract /* synthetic */ String recoveryMessage();

    @Override // com.onesignal.user.internal.migrations.a, p5.b
    public void start() {
        if (isInBadState()) {
            com.onesignal.debug.internal.logging.b.warn$default(recoveryMessage(), null, 2, null);
            recover();
        }
    }
}
