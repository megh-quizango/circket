package com.google.firebase.sessions.settings;

import com.bumptech.glide.d;
import d9.r0;
import ea.c0;
import ha.m;
import j9.a;
import k9.e;
import k9.j;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
@e(c = "com.google.firebase.sessions.settings.SettingsCacheImpl$sessionConfigs$1", f = "SettingsCache.kt", l = {64}, m = "invokeSuspend")
public final class SettingsCacheImpl$sessionConfigs$1 extends j implements s9.e {
    int label;
    final /* synthetic */ SettingsCacheImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SettingsCacheImpl$sessionConfigs$1(SettingsCacheImpl settingsCacheImpl, i9.e<? super SettingsCacheImpl$sessionConfigs$1> eVar) {
        super(2, eVar);
        this.this$0 = settingsCacheImpl;
    }

    @Override // k9.a
    public final i9.e<r0> create(Object obj, i9.e<?> eVar) {
        return new SettingsCacheImpl$sessionConfigs$1(this.this$0, eVar);
    }

    @Override // s9.e
    public final Object invoke(c0 c0Var, i9.e<? super SessionConfigs> eVar) {
        return ((SettingsCacheImpl$sessionConfigs$1) create(c0Var, eVar)).invokeSuspend(r0.f1833a);
    }

    @Override // k9.a
    public final Object invokeSuspend(Object obj) {
        a aVar = a.f2417j;
        int i10 = this.label;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            d.p0(obj);
            return obj;
        }
        d.p0(obj);
        ha.j data = this.this$0.sessionConfigsDataStore.getData();
        this.label = 1;
        Object objI = m.i(data, this);
        return objI == aVar ? aVar : objI;
    }
}
