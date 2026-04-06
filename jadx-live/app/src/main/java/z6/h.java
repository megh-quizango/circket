package z6;

import android.content.Context;
import androidx.work.Configuration;
import androidx.work.WorkManager;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class h {
    public static final h INSTANCE = new h();

    private h() {
    }

    private final void initializeWorkManager(Context context) {
        Configuration configurationBuild;
        try {
            Object applicationContext = context.getApplicationContext();
            Configuration.Provider provider = applicationContext instanceof Configuration.Provider ? (Configuration.Provider) applicationContext : null;
            if (provider == null || (configurationBuild = provider.getWorkManagerConfiguration()) == null) {
                configurationBuild = new Configuration.Builder().build();
            }
            s.d(configurationBuild);
            WorkManager.initialize(context, configurationBuild);
        } catch (IllegalStateException e) {
            com.onesignal.debug.internal.logging.b.error("OSWorkManagerHelper initializing WorkManager failed: ", e);
        }
    }

    public final synchronized WorkManager getInstance(Context context) {
        WorkManager workManager;
        s.g(context, "context");
        try {
            workManager = WorkManager.getInstance(context);
            s.d(workManager);
        } catch (IllegalStateException e) {
            com.onesignal.debug.internal.logging.b.error("OSWorkManagerHelper.getInstance failed, attempting to initialize: ", e);
            initializeWorkManager(context);
            workManager = WorkManager.getInstance(context);
            s.d(workManager);
        }
        return workManager;
    }
}
