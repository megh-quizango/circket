package androidx.lifecycle.serialization;

import android.os.Bundle;
import androidx.core.os.BundleKt;
import androidx.lifecycle.SavedStateHandle;
import androidx.lifecycle.internal.CanonicalName_jvmKt;
import androidx.savedstate.SavedStateRegistry;
import androidx.savedstate.SavedStateWriter;
import androidx.savedstate.serialization.SavedStateConfiguration;
import androidx.savedstate.serialization.SavedStateDecoderKt;
import androidx.savedstate.serialization.SavedStateEncoderKt;
import java.util.Arrays;
import kotlin.jvm.internal.m0;
import kotlin.jvm.internal.s;
import s9.a;
import v9.b;
import z9.q;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
final class SavedStateHandleDelegate<T> implements b, SavedStateRegistry.SavedStateProvider {
    private Object cachedValue;
    private final SavedStateConfiguration configuration;
    private final a init;
    private final String key;
    private final SavedStateHandle savedStateHandle;
    private final pa.b serializer;

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class UNINITIALIZED {
        public static final UNINITIALIZED INSTANCE = new UNINITIALIZED();

        private UNINITIALIZED() {
        }
    }

    public SavedStateHandleDelegate(SavedStateHandle savedStateHandle, pa.b serializer, String str, SavedStateConfiguration configuration, a init) {
        s.g(savedStateHandle, "savedStateHandle");
        s.g(serializer, "serializer");
        s.g(configuration, "configuration");
        s.g(init, "init");
        this.savedStateHandle = savedStateHandle;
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
        Bundle bundle = (Bundle) this.savedStateHandle.get(str);
        if (bundle == null) {
            return (T) this.init.invoke();
        }
        pa.b bVar = this.serializer;
        s.e(bVar, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<{T of androidx.lifecycle.serialization.SavedStateHandleDelegate & Any}>");
        return (T) SavedStateDecoderKt.decodeFromSavedStateNullable(bVar, bundle, this.configuration);
    }

    @Override // v9.a
    public T getValue(Object obj, q property) {
        s.g(property, "property");
        if (s.b(this.cachedValue, UNINITIALIZED.INSTANCE)) {
            String qualifiedKey = getQualifiedKey(obj, property);
            this.savedStateHandle.setSavedStateProvider(qualifiedKey, this);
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
            this.savedStateHandle.setSavedStateProvider(getQualifiedKey(obj, property), this);
        }
        this.cachedValue = t2;
    }
}
