package androidx.lifecycle;

import android.os.Bundle;
import androidx.core.os.BundleKt;
import androidx.savedstate.SavedStateReader;
import androidx.savedstate.SavedStateRegistry;
import androidx.savedstate.SavedStateWriter;
import d9.l;
import d9.m;
import d9.q;
import java.util.Arrays;
import java.util.Map;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final class SavedStateHandlesProvider implements SavedStateRegistry.SavedStateProvider {
    private boolean restored;
    private Bundle restoredState;
    private final SavedStateRegistry savedStateRegistry;
    private final l viewModel$delegate;

    public SavedStateHandlesProvider(SavedStateRegistry savedStateRegistry, ViewModelStoreOwner viewModelStoreOwner) {
        s.g(savedStateRegistry, "savedStateRegistry");
        s.g(viewModelStoreOwner, "viewModelStoreOwner");
        this.savedStateRegistry = savedStateRegistry;
        this.viewModel$delegate = m.b(new b(viewModelStoreOwner, 1));
    }

    private final SavedStateHandlesVM getViewModel() {
        return (SavedStateHandlesVM) this.viewModel$delegate.getValue();
    }

    public final Bundle consumeRestoredStateForKey(String key) {
        s.g(key, "key");
        performRestore();
        Bundle bundle = this.restoredState;
        if (bundle == null || !SavedStateReader.m7167containsimpl(SavedStateReader.m7166constructorimpl(bundle), key)) {
            return null;
        }
        Bundle bundleM7228getSavedStateOrNullimpl = SavedStateReader.m7228getSavedStateOrNullimpl(SavedStateReader.m7166constructorimpl(bundle), key);
        if (bundleM7228getSavedStateOrNullimpl == null) {
            q[] qVarArr = new q[0];
            bundleM7228getSavedStateOrNullimpl = BundleKt.bundleOf((q[]) Arrays.copyOf(qVarArr, qVarArr.length));
            SavedStateWriter.m7252constructorimpl(bundleM7228getSavedStateOrNullimpl);
        }
        SavedStateWriter.m7288removeimpl(SavedStateWriter.m7252constructorimpl(bundle), key);
        if (SavedStateReader.m7244isEmptyimpl(SavedStateReader.m7166constructorimpl(bundle))) {
            this.restoredState = null;
        }
        return bundleM7228getSavedStateOrNullimpl;
    }

    public final void performRestore() {
        if (this.restored) {
            return;
        }
        Bundle bundleConsumeRestoredStateForKey = this.savedStateRegistry.consumeRestoredStateForKey(SavedStateHandleSupport.SAVED_STATE_KEY);
        q[] qVarArr = new q[0];
        Bundle bundleBundleOf = BundleKt.bundleOf((q[]) Arrays.copyOf(qVarArr, qVarArr.length));
        Bundle bundleM7252constructorimpl = SavedStateWriter.m7252constructorimpl(bundleBundleOf);
        Bundle bundle = this.restoredState;
        if (bundle != null) {
            SavedStateWriter.m7256putAllimpl(bundleM7252constructorimpl, bundle);
        }
        if (bundleConsumeRestoredStateForKey != null) {
            SavedStateWriter.m7256putAllimpl(bundleM7252constructorimpl, bundleConsumeRestoredStateForKey);
        }
        this.restoredState = bundleBundleOf;
        this.restored = true;
        getViewModel();
    }

    @Override // androidx.savedstate.SavedStateRegistry.SavedStateProvider
    public Bundle saveState() {
        Bundle bundleBundleOf = BundleKt.bundleOf((q[]) Arrays.copyOf(new q[0], 0));
        Bundle bundleM7252constructorimpl = SavedStateWriter.m7252constructorimpl(bundleBundleOf);
        Bundle bundle = this.restoredState;
        if (bundle != null) {
            SavedStateWriter.m7256putAllimpl(bundleM7252constructorimpl, bundle);
        }
        for (Map.Entry<String, SavedStateHandle> entry : getViewModel().getHandles().entrySet()) {
            String key = entry.getKey();
            Bundle bundleSaveState = entry.getValue().savedStateProvider().saveState();
            if (!SavedStateReader.m7244isEmptyimpl(SavedStateReader.m7166constructorimpl(bundleSaveState))) {
                SavedStateWriter.m7279putSavedStateimpl(bundleM7252constructorimpl, key, bundleSaveState);
            }
        }
        this.restored = false;
        return bundleBundleOf;
    }
}
