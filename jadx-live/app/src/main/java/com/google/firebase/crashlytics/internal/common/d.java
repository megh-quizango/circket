package com.google.firebase.crashlytics.internal.common;

import com.google.firebase.crashlytics.internal.settings.SettingsProvider;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class d implements Runnable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f1494j;
    public final /* synthetic */ CrashlyticsCore k;
    public final /* synthetic */ SettingsProvider l;

    public /* synthetic */ d(CrashlyticsCore crashlyticsCore, SettingsProvider settingsProvider, int i10) {
        this.f1494j = i10;
        this.k = crashlyticsCore;
        this.l = settingsProvider;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f1494j) {
            case 0:
                this.k.lambda$doBackgroundInitializationAsync$0(this.l);
                break;
            default:
                this.k.lambda$finishInitSynchronously$9(this.l);
                break;
        }
    }
}
