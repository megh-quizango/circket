package com.google.firebase.sessions.settings;

import com.bumptech.glide.d;
import d9.r0;
import j9.a;
import k9.e;
import k9.j;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
@e(c = "com.google.firebase.sessions.settings.SettingsCacheImpl$removeConfigs$2", f = "SettingsCache.kt", l = {}, m = "invokeSuspend")
public final class SettingsCacheImpl$removeConfigs$2 extends j implements s9.e {
    int label;

    public SettingsCacheImpl$removeConfigs$2(i9.e<? super SettingsCacheImpl$removeConfigs$2> eVar) {
        super(2, eVar);
    }

    @Override // k9.a
    public final i9.e<r0> create(Object obj, i9.e<?> eVar) {
        return new SettingsCacheImpl$removeConfigs$2(eVar);
    }

    @Override // s9.e
    public final Object invoke(SessionConfigs sessionConfigs, i9.e<? super SessionConfigs> eVar) {
        return ((SettingsCacheImpl$removeConfigs$2) create(sessionConfigs, eVar)).invokeSuspend(r0.f1833a);
    }

    @Override // k9.a
    public final Object invokeSuspend(Object obj) {
        a aVar = a.f2417j;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        d.p0(obj);
        return SessionConfigsSerializer.INSTANCE.getDefaultValue();
    }
}
