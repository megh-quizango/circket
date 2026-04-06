package androidx.compose.ui.platform;

import android.adservices.adselection.AdSelectionFromOutcomesConfig;
import android.adservices.adselection.GetAdSelectionDataOutcome;
import android.os.ProfilingManager;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class i {
    public static /* synthetic */ AdSelectionFromOutcomesConfig.Builder d() {
        return new AdSelectionFromOutcomesConfig.Builder();
    }

    public static /* bridge */ /* synthetic */ GetAdSelectionDataOutcome j(Object obj) {
        return (GetAdSelectionDataOutcome) obj;
    }

    public static /* bridge */ /* synthetic */ ProfilingManager l(Object obj) {
        return (ProfilingManager) obj;
    }

    public static /* bridge */ /* synthetic */ Class m() {
        return ProfilingManager.class;
    }
}
