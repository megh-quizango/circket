package com.google.firebase.datatransport;

import android.content.Context;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import com.google.firebase.components.Component;
import com.google.firebase.components.ComponentContainer;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.components.Dependency;
import com.google.firebase.components.Qualified;
import com.google.firebase.concurrent.h;
import com.google.firebase.platforminfo.LibraryVersionComponent;
import java.util.Arrays;
import java.util.List;
import k1.j;
import l1.a;
import n1.a0;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
@Keep
public class TransportRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-transport";

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ j lambda$getComponents$0(ComponentContainer componentContainer) {
        a0.b((Context) componentContainer.get(Context.class));
        return a0.a().c(a.f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ j lambda$getComponents$1(ComponentContainer componentContainer) {
        a0.b((Context) componentContainer.get(Context.class));
        return a0.a().c(a.f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ j lambda$getComponents$2(ComponentContainer componentContainer) {
        a0.b((Context) componentContainer.get(Context.class));
        return a0.a().c(a.e);
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    @NonNull
    public List<Component<?>> getComponents() {
        return Arrays.asList(Component.builder(j.class).name(LIBRARY_NAME).add(Dependency.required((Class<?>) Context.class)).factory(new h(10)).build(), Component.builder(Qualified.qualified(LegacyTransportBackend.class, j.class)).add(Dependency.required((Class<?>) Context.class)).factory(new h(11)).build(), Component.builder(Qualified.qualified(TransportBackend.class, j.class)).add(Dependency.required((Class<?>) Context.class)).factory(new h(12)).build(), LibraryVersionComponent.create(LIBRARY_NAME, "19.0.0"));
    }
}
