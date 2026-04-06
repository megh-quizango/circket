package okhttp3.internal.platform;

import android.content.Context;
import androidx.startup.Initializer;
import e9.p0;
import java.util.List;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class PlatformInitializer implements Initializer<Platform> {
    @Override // androidx.startup.Initializer
    public List<Class<Initializer<?>>> dependencies() {
        return p0.f1915j;
    }

    @Override // androidx.startup.Initializer
    public Platform create(Context context) {
        s.g(context, "context");
        PlatformRegistry.INSTANCE.setApplicationContext(context);
        return Platform.Companion.get();
    }
}
