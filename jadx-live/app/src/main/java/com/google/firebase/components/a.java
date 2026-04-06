package com.google.firebase.components;

import com.google.firebase.crashlytics.CrashlyticsRegistrar;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class a implements ComponentFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1472a;
    public final /* synthetic */ Object b;

    public /* synthetic */ a(Object obj, int i10) {
        this.f1472a = i10;
        this.b = obj;
    }

    @Override // com.google.firebase.components.ComponentFactory
    public final Object create(ComponentContainer componentContainer) {
        switch (this.f1472a) {
            case 0:
                return Component.lambda$of$2(this.b, componentContainer);
            case 1:
                return Component.lambda$intoSet$4(this.b, componentContainer);
            case 2:
                return Component.lambda$intoSet$3(this.b, componentContainer);
            case 3:
                return Component.lambda$of$0(this.b, componentContainer);
            case 4:
                return Component.lambda$of$1(this.b, componentContainer);
            default:
                return ((CrashlyticsRegistrar) this.b).buildCrashlytics(componentContainer);
        }
    }
}
