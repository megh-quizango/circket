package com.google.firebase.components;

import com.google.firebase.components.ComponentRuntime;
import com.google.firebase.inject.Provider;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class c implements Provider {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1474a;
    public final /* synthetic */ ComponentRegistrar b;

    public /* synthetic */ c(ComponentRegistrar componentRegistrar, int i10) {
        this.f1474a = i10;
        this.b = componentRegistrar;
    }

    @Override // com.google.firebase.inject.Provider
    public final Object get() {
        switch (this.f1474a) {
            case 0:
                return ComponentRuntime.lambda$toProviders$1(this.b);
            default:
                return ComponentRuntime.Builder.lambda$addComponentRegistrar$0(this.b);
        }
    }
}
