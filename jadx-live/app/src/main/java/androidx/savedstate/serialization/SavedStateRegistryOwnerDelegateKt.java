package androidx.savedstate.serialization;

import androidx.savedstate.SavedStateRegistryOwner;
import d9.e;
import kotlin.jvm.internal.s;
import s9.a;
import v9.b;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final class SavedStateRegistryOwnerDelegateKt {
    @e
    public static final <T> b saved(SavedStateRegistryOwner savedStateRegistryOwner, String str, SavedStateConfiguration configuration, a init) {
        s.g(savedStateRegistryOwner, "<this>");
        s.g(configuration, "configuration");
        s.g(init, "init");
        configuration.getSerializersModule();
        s.n();
        throw null;
    }

    public static b saved$default(SavedStateRegistryOwner savedStateRegistryOwner, String str, SavedStateConfiguration configuration, a init, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            configuration = SavedStateConfiguration.DEFAULT;
        }
        s.g(savedStateRegistryOwner, "<this>");
        s.g(configuration, "configuration");
        s.g(init, "init");
        configuration.getSerializersModule();
        s.n();
        throw null;
    }

    public static final <T> b savedNullable(SavedStateRegistryOwner savedStateRegistryOwner, String str, SavedStateConfiguration configuration, a init) {
        s.g(savedStateRegistryOwner, "<this>");
        s.g(configuration, "configuration");
        s.g(init, "init");
        configuration.getSerializersModule();
        s.n();
        throw null;
    }

    public static b savedNullable$default(SavedStateRegistryOwner savedStateRegistryOwner, String str, SavedStateConfiguration configuration, a init, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            configuration = SavedStateConfiguration.DEFAULT;
        }
        s.g(savedStateRegistryOwner, "<this>");
        s.g(configuration, "configuration");
        s.g(init, "init");
        configuration.getSerializersModule();
        s.n();
        throw null;
    }

    @e
    public static final /* synthetic */ b saved(SavedStateRegistryOwner savedStateRegistryOwner, pa.b serializer, String str, SavedStateConfiguration configuration, a init) {
        s.g(savedStateRegistryOwner, "<this>");
        s.g(serializer, "serializer");
        s.g(configuration, "configuration");
        s.g(init, "init");
        return new SavedStateRegistryOwnerDelegate(savedStateRegistryOwner.getSavedStateRegistry(), serializer, str, configuration, init);
    }

    public static final <T> b savedNullable(SavedStateRegistryOwner savedStateRegistryOwner, pa.b serializer, String str, SavedStateConfiguration configuration, a init) {
        s.g(savedStateRegistryOwner, "<this>");
        s.g(serializer, "serializer");
        s.g(configuration, "configuration");
        s.g(init, "init");
        return new SavedStateRegistryOwnerDelegate(savedStateRegistryOwner.getSavedStateRegistry(), serializer, str, configuration, init);
    }

    public static /* synthetic */ b saved$default(SavedStateRegistryOwner savedStateRegistryOwner, pa.b bVar, String str, SavedStateConfiguration savedStateConfiguration, a aVar, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str = null;
        }
        if ((i10 & 4) != 0) {
            savedStateConfiguration = SavedStateConfiguration.DEFAULT;
        }
        return saved(savedStateRegistryOwner, bVar, str, savedStateConfiguration, aVar);
    }

    public static /* synthetic */ b savedNullable$default(SavedStateRegistryOwner savedStateRegistryOwner, pa.b bVar, String str, SavedStateConfiguration savedStateConfiguration, a aVar, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str = null;
        }
        if ((i10 & 4) != 0) {
            savedStateConfiguration = SavedStateConfiguration.DEFAULT;
        }
        return savedNullable(savedStateRegistryOwner, bVar, str, savedStateConfiguration, aVar);
    }
}
