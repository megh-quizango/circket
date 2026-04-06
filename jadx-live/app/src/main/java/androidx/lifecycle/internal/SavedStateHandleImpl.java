package androidx.lifecycle.internal;

import android.os.Bundle;
import androidx.annotation.MainThread;
import androidx.core.os.BundleKt;
import androidx.fragment.app.e;
import androidx.savedstate.SavedStateRegistry;
import androidx.savedstate.SavedStateWriter;
import d9.q;
import e9.a1;
import e9.k1;
import e9.q0;
import ha.l1;
import ha.m;
import ha.n1;
import ha.o1;
import ha.v0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final class SavedStateHandleImpl {
    private final Map<String, v0> flows;
    private final Map<String, v0> mutableFlows;
    private final Map<String, SavedStateRegistry.SavedStateProvider> providers;
    private final Map<String, Object> regular;
    private final SavedStateRegistry.SavedStateProvider savedStateProvider;

    /* JADX WARN: Multi-variable type inference failed */
    public SavedStateHandleImpl() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Bundle savedStateProvider$lambda$0(SavedStateHandleImpl savedStateHandleImpl) {
        q[] qVarArr;
        for (Map.Entry entry : a1.j(savedStateHandleImpl.mutableFlows).entrySet()) {
            savedStateHandleImpl.set((String) entry.getKey(), ((n1) ((v0) entry.getValue())).getValue());
        }
        for (Map.Entry entry2 : a1.j(savedStateHandleImpl.providers).entrySet()) {
            savedStateHandleImpl.set((String) entry2.getKey(), ((SavedStateRegistry.SavedStateProvider) entry2.getValue()).saveState());
        }
        Map<String, Object> map = savedStateHandleImpl.regular;
        if (map.isEmpty()) {
            qVarArr = new q[0];
        } else {
            ArrayList arrayList = new ArrayList(map.size());
            for (Map.Entry<String, Object> entry3 : map.entrySet()) {
                arrayList.add(new q(entry3.getKey(), entry3.getValue()));
            }
            qVarArr = (q[]) arrayList.toArray(new q[0]);
        }
        Bundle bundleBundleOf = BundleKt.bundleOf((q[]) Arrays.copyOf(qVarArr, qVarArr.length));
        SavedStateWriter.m7252constructorimpl(bundleBundleOf);
        return bundleBundleOf;
    }

    @MainThread
    public final void clearSavedStateProvider(String key) {
        s.g(key, "key");
        this.providers.remove(key);
    }

    @MainThread
    public final boolean contains(String key) {
        s.g(key, "key");
        return this.regular.containsKey(key);
    }

    @MainThread
    public final <T> T get(String key) {
        T t2;
        s.g(key, "key");
        try {
            v0 v0Var = this.mutableFlows.get(key);
            if (v0Var != null && (t2 = (T) ((n1) v0Var).getValue()) != null) {
                return t2;
            }
            return (T) this.regular.get(key);
        } catch (ClassCastException unused) {
            remove(key);
            return null;
        }
    }

    public final Map<String, v0> getMutableFlows() {
        return this.mutableFlows;
    }

    @MainThread
    public final <T> v0 getMutableStateFlow(String key, T t2) {
        s.g(key, "key");
        Map<String, v0> map = this.mutableFlows;
        v0 v0VarA = map.get(key);
        if (v0VarA == null) {
            if (!this.regular.containsKey(key)) {
                this.regular.put(key, t2);
            }
            v0VarA = o1.a(this.regular.get(key));
            map.put(key, v0VarA);
        }
        return v0VarA;
    }

    public final Map<String, Object> getRegular() {
        return this.regular;
    }

    public final SavedStateRegistry.SavedStateProvider getSavedStateProvider() {
        return this.savedStateProvider;
    }

    @MainThread
    public final <T> l1 getStateFlow(String key, T t2) {
        s.g(key, "key");
        Map<String, v0> map = this.flows;
        v0 v0VarA = map.get(key);
        if (v0VarA == null) {
            if (!this.regular.containsKey(key)) {
                this.regular.put(key, t2);
            }
            v0VarA = o1.a(this.regular.get(key));
            map.put(key, v0VarA);
        }
        return m.b(v0VarA);
    }

    @MainThread
    public final Set<String> keys() {
        return k1.c(this.regular.keySet(), this.providers.keySet());
    }

    @MainThread
    public final <T> T remove(String key) {
        s.g(key, "key");
        T t2 = (T) this.regular.remove(key);
        this.flows.remove(key);
        this.mutableFlows.remove(key);
        return t2;
    }

    public final SavedStateRegistry.SavedStateProvider savedStateProvider() {
        return this.savedStateProvider;
    }

    @MainThread
    public final <T> void set(String key, T t2) {
        s.g(key, "key");
        this.regular.put(key, t2);
        v0 v0Var = this.flows.get(key);
        if (v0Var != null) {
            ((n1) v0Var).i(t2);
        }
        v0 v0Var2 = this.mutableFlows.get(key);
        if (v0Var2 != null) {
            ((n1) v0Var2).i(t2);
        }
    }

    @MainThread
    public final void setSavedStateProvider(String key, SavedStateRegistry.SavedStateProvider provider) {
        s.g(key, "key");
        s.g(provider, "provider");
        this.providers.put(key, provider);
    }

    public SavedStateHandleImpl(Map<String, ? extends Object> initialState) {
        s.g(initialState, "initialState");
        this.regular = a1.l(initialState);
        this.providers = new LinkedHashMap();
        this.flows = new LinkedHashMap();
        this.mutableFlows = new LinkedHashMap();
        this.savedStateProvider = new e(this, 2);
    }

    public /* synthetic */ SavedStateHandleImpl(Map map, int i10, k kVar) {
        this((i10 & 1) != 0 ? q0.f1917j : map);
    }
}
