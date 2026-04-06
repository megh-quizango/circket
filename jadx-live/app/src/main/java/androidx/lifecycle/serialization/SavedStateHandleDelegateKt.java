package androidx.lifecycle.serialization;

import androidx.lifecycle.SavedStateHandle;
import androidx.savedstate.serialization.SavedStateConfiguration;
import d9.e;
import kotlin.jvm.internal.s;
import s9.a;
import v9.b;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final class SavedStateHandleDelegateKt {
    @e
    public static final <T> b saved(SavedStateHandle savedStateHandle, String str, SavedStateConfiguration configuration, a init) {
        s.g(savedStateHandle, "<this>");
        s.g(configuration, "configuration");
        s.g(init, "init");
        configuration.getSerializersModule();
        s.n();
        throw null;
    }

    public static b saved$default(SavedStateHandle savedStateHandle, String str, SavedStateConfiguration configuration, a init, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            configuration = SavedStateConfiguration.DEFAULT;
        }
        s.g(savedStateHandle, "<this>");
        s.g(configuration, "configuration");
        s.g(init, "init");
        configuration.getSerializersModule();
        s.n();
        throw null;
    }

    public static final <T> b savedNullable(SavedStateHandle savedStateHandle, String str, SavedStateConfiguration configuration, a init) {
        s.g(savedStateHandle, "<this>");
        s.g(configuration, "configuration");
        s.g(init, "init");
        configuration.getSerializersModule();
        s.n();
        throw null;
    }

    public static b savedNullable$default(SavedStateHandle savedStateHandle, String str, SavedStateConfiguration configuration, a init, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            configuration = SavedStateConfiguration.DEFAULT;
        }
        s.g(savedStateHandle, "<this>");
        s.g(configuration, "configuration");
        s.g(init, "init");
        configuration.getSerializersModule();
        s.n();
        throw null;
    }

    @e
    public static final /* synthetic */ b saved(SavedStateHandle savedStateHandle, pa.b serializer, String str, SavedStateConfiguration configuration, a init) {
        s.g(savedStateHandle, "<this>");
        s.g(serializer, "serializer");
        s.g(configuration, "configuration");
        s.g(init, "init");
        return new SavedStateHandleDelegate(savedStateHandle, serializer, str, configuration, init);
    }

    public static final <T> b savedNullable(SavedStateHandle savedStateHandle, pa.b serializer, String str, SavedStateConfiguration configuration, a init) {
        s.g(savedStateHandle, "<this>");
        s.g(serializer, "serializer");
        s.g(configuration, "configuration");
        s.g(init, "init");
        return new SavedStateHandleDelegate(savedStateHandle, serializer, str, configuration, init);
    }

    public static /* synthetic */ b saved$default(SavedStateHandle savedStateHandle, pa.b bVar, String str, SavedStateConfiguration savedStateConfiguration, a aVar, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str = null;
        }
        if ((i10 & 4) != 0) {
            savedStateConfiguration = SavedStateConfiguration.DEFAULT;
        }
        return saved(savedStateHandle, bVar, str, savedStateConfiguration, aVar);
    }

    public static /* synthetic */ b savedNullable$default(SavedStateHandle savedStateHandle, pa.b bVar, String str, SavedStateConfiguration savedStateConfiguration, a aVar, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str = null;
        }
        if ((i10 & 4) != 0) {
            savedStateConfiguration = SavedStateConfiguration.DEFAULT;
        }
        return savedNullable(savedStateHandle, bVar, str, savedStateConfiguration, aVar);
    }
}
