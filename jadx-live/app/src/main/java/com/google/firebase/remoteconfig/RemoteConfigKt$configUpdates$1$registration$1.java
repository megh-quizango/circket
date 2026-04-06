package com.google.firebase.remoteconfig;

import ea.f0;
import ga.w;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class RemoteConfigKt$configUpdates$1$registration$1 implements ConfigUpdateListener {
    final /* synthetic */ w $$this$callbackFlow;
    final /* synthetic */ FirebaseRemoteConfig $this_configUpdates;

    public RemoteConfigKt$configUpdates$1$registration$1(FirebaseRemoteConfig firebaseRemoteConfig, w wVar) {
        this.$this_configUpdates = firebaseRemoteConfig;
        this.$$this$callbackFlow = wVar;
    }

    @Override // com.google.firebase.remoteconfig.ConfigUpdateListener
    public void onError(FirebaseRemoteConfigException error) {
        s.g(error, "error");
        com.bumptech.glide.d.k(this.$$this$callbackFlow, f0.a("Error listening for config updates.", error));
    }

    @Override // com.google.firebase.remoteconfig.ConfigUpdateListener
    public void onUpdate(ConfigUpdate configUpdate) {
        s.g(configUpdate, "configUpdate");
        this.$this_configUpdates.schedule(new androidx.browser.trusted.c(20, this.$$this$callbackFlow, configUpdate));
    }
}
