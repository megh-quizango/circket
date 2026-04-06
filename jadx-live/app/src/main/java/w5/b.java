package w5;

import android.content.ComponentName;
import android.content.Context;
import android.net.Uri;
import androidx.browser.customtabs.CustomTabsClient;
import androidx.browser.customtabs.CustomTabsIntent;
import androidx.browser.customtabs.CustomTabsServiceConnection;
import androidx.browser.customtabs.CustomTabsSession;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class b {
    public static final b INSTANCE = new b();

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class a extends CustomTabsServiceConnection {
        private final Context context;
        private final boolean openActivity;
        private final String url;

        public a(String url, boolean z10, Context context) {
            s.g(url, "url");
            s.g(context, "context");
            this.url = url;
            this.openActivity = z10;
            this.context = context;
        }

        @Override // androidx.browser.customtabs.CustomTabsServiceConnection
        public void onCustomTabsServiceConnected(ComponentName componentName, CustomTabsClient customTabsClient) {
            s.g(componentName, "componentName");
            s.g(customTabsClient, "customTabsClient");
            customTabsClient.warmup(0L);
            CustomTabsSession customTabsSessionNewSession = customTabsClient.newSession(null);
            if (customTabsSessionNewSession == null) {
                return;
            }
            Uri uri = Uri.parse(this.url);
            customTabsSessionNewSession.mayLaunchUrl(uri, null, null);
            if (this.openActivity) {
                CustomTabsIntent customTabsIntentBuild = new CustomTabsIntent.Builder(customTabsSessionNewSession).build();
                s.f(customTabsIntentBuild, "build(...)");
                customTabsIntentBuild.intent.setData(uri);
                customTabsIntentBuild.intent.addFlags(268435456);
                this.context.startActivity(customTabsIntentBuild.intent, customTabsIntentBuild.startAnimationBundle);
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName name) {
            s.g(name, "name");
        }
    }

    private b() {
    }

    private final boolean hasChromeTabLibrary() {
        return true;
    }

    public final boolean open$com_onesignal_inAppMessages(String url, boolean z10, Context context) {
        s.g(url, "url");
        s.g(context, "context");
        if (hasChromeTabLibrary()) {
            return CustomTabsClient.bindCustomTabsService(context, "com.android.chrome", new a(url, z10, context));
        }
        return false;
    }
}
