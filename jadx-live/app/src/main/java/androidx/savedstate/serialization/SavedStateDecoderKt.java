package androidx.savedstate.serialization;

import android.os.Bundle;
import d9.e;
import kotlin.jvm.internal.s;
import pa.a;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final class SavedStateDecoderKt {
    @e
    public static final /* synthetic */ Object decodeFromSavedState(a deserializer, Bundle savedState) {
        s.g(deserializer, "deserializer");
        s.g(savedState, "savedState");
        return decodeFromSavedState$default(deserializer, savedState, null, 4, null);
    }

    public static Object decodeFromSavedState$default(Bundle savedState, SavedStateConfiguration configuration, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            configuration = SavedStateConfiguration.DEFAULT;
        }
        s.g(savedState, "savedState");
        s.g(configuration, "configuration");
        configuration.getSerializersModule();
        s.n();
        throw null;
    }

    public static final <T> T decodeFromSavedStateNullable(a deserializer, Bundle savedState) {
        s.g(deserializer, "deserializer");
        s.g(savedState, "savedState");
        return (T) decodeFromSavedStateNullable$default(deserializer, savedState, null, 4, null);
    }

    public static Object decodeFromSavedStateNullable$default(Bundle savedState, SavedStateConfiguration configuration, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            configuration = SavedStateConfiguration.DEFAULT;
        }
        s.g(savedState, "savedState");
        s.g(configuration, "configuration");
        configuration.getSerializersModule();
        s.n();
        throw null;
    }

    @e
    public static final <T> T decodeFromSavedState(Bundle savedState, SavedStateConfiguration configuration) {
        s.g(savedState, "savedState");
        s.g(configuration, "configuration");
        configuration.getSerializersModule();
        s.n();
        throw null;
    }

    public static final <T> T decodeFromSavedStateNullable(Bundle savedState, SavedStateConfiguration configuration) {
        s.g(savedState, "savedState");
        s.g(configuration, "configuration");
        configuration.getSerializersModule();
        s.n();
        throw null;
    }

    @e
    public static final /* synthetic */ Object decodeFromSavedState(a deserializer, Bundle savedState, SavedStateConfiguration configuration) {
        s.g(deserializer, "deserializer");
        s.g(savedState, "savedState");
        s.g(configuration, "configuration");
        return new SavedStateDecoder(savedState, configuration).decodeSerializableValue(deserializer);
    }

    public static final <T> T decodeFromSavedStateNullable(a deserializer, Bundle savedState, SavedStateConfiguration configuration) {
        s.g(deserializer, "deserializer");
        s.g(savedState, "savedState");
        s.g(configuration, "configuration");
        return (T) new SavedStateDecoder(savedState, configuration).decodeSerializableValue(deserializer);
    }

    public static /* synthetic */ Object decodeFromSavedState$default(a aVar, Bundle bundle, SavedStateConfiguration savedStateConfiguration, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            savedStateConfiguration = SavedStateConfiguration.DEFAULT;
        }
        return decodeFromSavedState(aVar, bundle, savedStateConfiguration);
    }

    public static /* synthetic */ Object decodeFromSavedStateNullable$default(a aVar, Bundle bundle, SavedStateConfiguration savedStateConfiguration, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            savedStateConfiguration = SavedStateConfiguration.DEFAULT;
        }
        return decodeFromSavedStateNullable(aVar, bundle, savedStateConfiguration);
    }
}
