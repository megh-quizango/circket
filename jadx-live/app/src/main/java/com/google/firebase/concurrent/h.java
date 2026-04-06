package com.google.firebase.concurrent;

import com.google.firebase.abt.component.AbtRegistrar;
import com.google.firebase.components.ComponentContainer;
import com.google.firebase.components.ComponentFactory;
import com.google.firebase.database.DatabaseRegistrar;
import com.google.firebase.datatransport.TransportRegistrar;
import com.google.firebase.installations.FirebaseInstallationsRegistrar;
import com.google.firebase.platforminfo.DefaultUserAgentPublisher;
import com.google.firebase.sessions.FirebaseSessionsRegistrar;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class h implements ComponentFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1486a;

    public /* synthetic */ h(int i10) {
        this.f1486a = i10;
    }

    @Override // com.google.firebase.components.ComponentFactory
    public final Object create(ComponentContainer componentContainer) {
        switch (this.f1486a) {
            case 0:
                return ExecutorsRegistrar.lambda$getComponents$4(componentContainer);
            case 1:
                return ExecutorsRegistrar.lambda$getComponents$5(componentContainer);
            case 2:
                return ExecutorsRegistrar.lambda$getComponents$6(componentContainer);
            case 3:
                return ExecutorsRegistrar.lambda$getComponents$7(componentContainer);
            case 4:
                return DatabaseRegistrar.lambda$getComponents$0(componentContainer);
            case 5:
                return FirebaseInstallationsRegistrar.lambda$getComponents$0(componentContainer);
            case 6:
                return DefaultUserAgentPublisher.lambda$component$0(componentContainer);
            case 7:
                return FirebaseSessionsRegistrar.getComponents$lambda$0(componentContainer);
            case 8:
                return FirebaseSessionsRegistrar.getComponents$lambda$1(componentContainer);
            case 9:
                return AbtRegistrar.lambda$getComponents$0(componentContainer);
            case 10:
                return TransportRegistrar.lambda$getComponents$0(componentContainer);
            case 11:
                return TransportRegistrar.lambda$getComponents$1(componentContainer);
            default:
                return TransportRegistrar.lambda$getComponents$2(componentContainer);
        }
    }
}
