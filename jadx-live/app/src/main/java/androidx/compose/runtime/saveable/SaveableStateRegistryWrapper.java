package androidx.compose.runtime.saveable;

import android.os.Bundle;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.runtime.saveable.SaveableStateRegistry;
import androidx.core.os.BundleKt;
import androidx.lifecycle.LifecycleRegistry;
import androidx.savedstate.SavedStateReader;
import androidx.savedstate.SavedStateRegistry;
import androidx.savedstate.SavedStateRegistryController;
import androidx.savedstate.SavedStateRegistryOwner;
import androidx.savedstate.SavedStateWriter;
import d9.q;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred(parameters = 0)
public final class SaveableStateRegistryWrapper implements SaveableStateRegistry, SavedStateRegistryOwner {
    public static final int $stable = 8;
    private final /* synthetic */ SaveableStateRegistry $$delegate_0;
    private final SavedStateRegistryController controller;
    private final LifecycleRegistry lifecycle;
    private final SavedStateRegistry savedStateRegistry;

    public SaveableStateRegistryWrapper(SaveableStateRegistry saveableStateRegistry) {
        this.$$delegate_0 = saveableStateRegistry;
        SavedStateRegistryController savedStateRegistryControllerCreate = SavedStateRegistryController.Companion.create(this);
        this.controller = savedStateRegistryControllerCreate;
        this.lifecycle = LifecycleRegistry.Companion.createUnsafe(this);
        this.savedStateRegistry = savedStateRegistryControllerCreate.getSavedStateRegistry();
        Object objConsumeRestored = consumeRestored("androidx.savedstate.SavedStateRegistry");
        savedStateRegistryControllerCreate.performRestore(objConsumeRestored instanceof Bundle ? (Bundle) objConsumeRestored : null);
        registerProvider("androidx.savedstate.SavedStateRegistry", new c(this, 1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object _init_$lambda$1(SaveableStateRegistryWrapper saveableStateRegistryWrapper) {
        q[] qVarArr = new q[0];
        Bundle bundleBundleOf = BundleKt.bundleOf((q[]) Arrays.copyOf(qVarArr, qVarArr.length));
        SavedStateWriter.m7252constructorimpl(bundleBundleOf);
        saveableStateRegistryWrapper.controller.performSave(bundleBundleOf);
        if (SavedStateReader.m7244isEmptyimpl(SavedStateReader.m7166constructorimpl(bundleBundleOf))) {
            return null;
        }
        return bundleBundleOf;
    }

    public static /* synthetic */ void getLifecycle$annotations() {
    }

    @Override // androidx.compose.runtime.saveable.SaveableStateRegistry
    public boolean canBeSaved(Object obj) {
        return this.$$delegate_0.canBeSaved(obj);
    }

    @Override // androidx.compose.runtime.saveable.SaveableStateRegistry
    public Object consumeRestored(String str) {
        return this.$$delegate_0.consumeRestored(str);
    }

    public final SavedStateRegistryController getController() {
        return this.controller;
    }

    @Override // androidx.savedstate.SavedStateRegistryOwner
    public SavedStateRegistry getSavedStateRegistry() {
        return this.savedStateRegistry;
    }

    @Override // androidx.compose.runtime.saveable.SaveableStateRegistry
    public Map<String, List<Object>> performSave() {
        return this.$$delegate_0.performSave();
    }

    @Override // androidx.compose.runtime.saveable.SaveableStateRegistry
    public SaveableStateRegistry.Entry registerProvider(String str, s9.a aVar) {
        return this.$$delegate_0.registerProvider(str, aVar);
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public LifecycleRegistry getLifecycle() {
        return this.lifecycle;
    }
}
