package androidx.savedstate.serialization;

import android.os.Bundle;
import androidx.core.os.BundleKt;
import androidx.savedstate.SavedStateWriter;
import d9.e;
import d9.q;
import java.util.Arrays;
import kotlin.jvm.internal.s;
import pa.i;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final class SavedStateEncoderKt {
    @e
    public static final /* synthetic */ Bundle encodeToSavedState(i serializer, Object value) {
        s.g(serializer, "serializer");
        s.g(value, "value");
        return encodeToSavedState$default(serializer, value, null, 4, null);
    }

    public static Bundle encodeToSavedState$default(Object value, SavedStateConfiguration configuration, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            configuration = SavedStateConfiguration.DEFAULT;
        }
        s.g(value, "value");
        s.g(configuration, "configuration");
        configuration.getSerializersModule();
        s.n();
        throw null;
    }

    public static final <T> Bundle encodeToSavedStateNullable(i serializer, T t2) {
        s.g(serializer, "serializer");
        return encodeToSavedStateNullable$default(serializer, t2, null, 4, null);
    }

    public static Bundle encodeToSavedStateNullable$default(Object obj, SavedStateConfiguration configuration, int i10, Object obj2) {
        if ((i10 & 2) != 0) {
            configuration = SavedStateConfiguration.DEFAULT;
        }
        s.g(configuration, "configuration");
        configuration.getSerializersModule();
        s.n();
        throw null;
    }

    @e
    public static final <T> Bundle encodeToSavedState(T value, SavedStateConfiguration configuration) {
        s.g(value, "value");
        s.g(configuration, "configuration");
        configuration.getSerializersModule();
        s.n();
        throw null;
    }

    public static final <T> Bundle encodeToSavedStateNullable(T t2, SavedStateConfiguration configuration) {
        s.g(configuration, "configuration");
        configuration.getSerializersModule();
        s.n();
        throw null;
    }

    @e
    public static final Bundle encodeToSavedState(i serializer, Object value, SavedStateConfiguration configuration) {
        s.g(serializer, "serializer");
        s.g(value, "value");
        s.g(configuration, "configuration");
        q[] qVarArr = new q[0];
        Bundle bundleBundleOf = BundleKt.bundleOf((q[]) Arrays.copyOf(qVarArr, qVarArr.length));
        SavedStateWriter.m7252constructorimpl(bundleBundleOf);
        new SavedStateEncoder(bundleBundleOf, configuration).encodeSerializableValue(serializer, value);
        return bundleBundleOf;
    }

    public static final <T> Bundle encodeToSavedStateNullable(i serializer, T t2, SavedStateConfiguration configuration) {
        s.g(serializer, "serializer");
        s.g(configuration, "configuration");
        q[] qVarArr = new q[0];
        Bundle bundleBundleOf = BundleKt.bundleOf((q[]) Arrays.copyOf(qVarArr, qVarArr.length));
        SavedStateWriter.m7252constructorimpl(bundleBundleOf);
        new SavedStateEncoder(bundleBundleOf, configuration).encodeSerializableValue(serializer, t2);
        return bundleBundleOf;
    }

    public static /* synthetic */ Bundle encodeToSavedState$default(i iVar, Object obj, SavedStateConfiguration savedStateConfiguration, int i10, Object obj2) {
        if ((i10 & 4) != 0) {
            savedStateConfiguration = SavedStateConfiguration.DEFAULT;
        }
        return encodeToSavedState(iVar, obj, savedStateConfiguration);
    }

    public static /* synthetic */ Bundle encodeToSavedStateNullable$default(i iVar, Object obj, SavedStateConfiguration savedStateConfiguration, int i10, Object obj2) {
        if ((i10 & 4) != 0) {
            savedStateConfiguration = SavedStateConfiguration.DEFAULT;
        }
        return encodeToSavedStateNullable(iVar, obj, savedStateConfiguration);
    }
}
