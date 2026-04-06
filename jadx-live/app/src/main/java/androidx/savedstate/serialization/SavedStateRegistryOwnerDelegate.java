package androidx.savedstate.serialization;

import android.os.Bundle;
import androidx.core.os.BundleKt;
import androidx.savedstate.SavedStateRegistry;
import androidx.savedstate.SavedStateWriter;
import androidx.savedstate.internal.CanonicalName_jvmKt;
import java.util.Arrays;
import kotlin.jvm.internal.m0;
import kotlin.jvm.internal.s;
import s9.a;
import v9.b;
import z9.q;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
final class SavedStateRegistryOwnerDelegate<T> implements b, SavedStateRegistry.SavedStateProvider {
    private Object cachedValue;
    private final SavedStateConfiguration configuration;
    private final a init;
    private final String key;
    private final SavedStateRegistry registry;
    private final pa.b serializer;

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class UNINITIALIZED {
        public static final UNINITIALIZED INSTANCE = new UNINITIALIZED();

        private UNINITIALIZED() {
        }
    }

    public SavedStateRegistryOwnerDelegate(SavedStateRegistry registry, pa.b serializer, String str, SavedStateConfiguration configuration, a init) {
        s.g(registry, "registry");
        s.g(serializer, "serializer");
        s.g(configuration, "configuration");
        s.g(init, "init");
        this.registry = registry;
        this.serializer = serializer;
        this.key = str;
        this.configuration = configuration;
        this.init = init;
        this.cachedValue = UNINITIALIZED.INSTANCE;
    }

    private final String getQualifiedKey(Object obj, q qVar) {
        String str;
        String str2 = this.key;
        if (str2 != null) {
            return str2;
        }
        if (obj != null) {
            str = CanonicalName_jvmKt.getCanonicalName(m0.a(obj.getClass())) + '.';
        } else {
            str = "";
        }
        StringBuilder sbY = androidx.compose.foundation.b.y(str);
        sbY.append(qVar.getName());
        return sbY.toString();
    }

    private final T loadInitialValue(String str) {
        Bundle bundleConsumeRestoredStateForKey = this.registry.consumeRestoredStateForKey(str);
        if (bundleConsumeRestoredStateForKey == null) {
            return (T) this.init.invoke();
        }
        pa.b bVar = this.serializer;
        s.e(bVar, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<{T of androidx.savedstate.serialization.SavedStateRegistryOwnerDelegate & Any}>");
        return (T) SavedStateDecoderKt.decodeFromSavedStateNullable(bVar, bundleConsumeRestoredStateForKey, this.configuration);
    }

    @Override // v9.a
    public T getValue(Object obj, q property) {
        s.g(property, "property");
        if (s.b(this.cachedValue, UNINITIALIZED.INSTANCE)) {
            String qualifiedKey = getQualifiedKey(obj, property);
            this.registry.registerSavedStateProvider(qualifiedKey, this);
            this.cachedValue = loadInitialValue(qualifiedKey);
        }
        return (T) this.cachedValue;
    }

    @Override // androidx.savedstate.SavedStateRegistry.SavedStateProvider
    public Bundle saveState() {
        if (!s.b(this.cachedValue, UNINITIALIZED.INSTANCE)) {
            return SavedStateEncoderKt.encodeToSavedStateNullable(this.serializer, this.cachedValue, this.configuration);
        }
        d9.q[] qVarArr = new d9.q[0];
        Bundle bundleBundleOf = BundleKt.bundleOf((d9.q[]) Arrays.copyOf(qVarArr, qVarArr.length));
        SavedStateWriter.m7252constructorimpl(bundleBundleOf);
        return bundleBundleOf;
    }

    public void setValue(Object obj, q property, T t2) {
        s.g(property, "property");
        if (s.b(this.cachedValue, UNINITIALIZED.INSTANCE)) {
            this.registry.registerSavedStateProvider(getQualifiedKey(obj, property), this);
        }
        this.cachedValue = t2;
    }
}
