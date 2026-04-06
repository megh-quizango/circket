package la;

import androidx.media3.exoplayer.audio.SilenceSkippingAudioProcessor;
import ea.f0;
import ja.y;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public abstract class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f2577a;
    public static final long b;
    public static final int c;
    public static final int d;
    public static final long e;
    public static final f f;

    static {
        String property;
        int i10 = y.f2441a;
        try {
            property = System.getProperty("kotlinx.coroutines.scheduler.default.name");
        } catch (SecurityException unused) {
            property = null;
        }
        if (property == null) {
            property = "DefaultDispatcher";
        }
        f2577a = property;
        b = f0.Y(SilenceSkippingAudioProcessor.DEFAULT_MINIMUM_SILENCE_DURATION_US, 1L, Long.MAX_VALUE, "kotlinx.coroutines.scheduler.resolution.ns");
        int i11 = y.f2441a;
        if (i11 < 2) {
            i11 = 2;
        }
        c = f0.Z(i11, 8, "kotlinx.coroutines.scheduler.core.pool.size");
        d = f0.Z(2097150, 4, "kotlinx.coroutines.scheduler.max.pool.size");
        e = TimeUnit.SECONDS.toNanos(f0.Y(60L, 1L, Long.MAX_VALUE, "kotlinx.coroutines.scheduler.keep.alive.sec"));
        f = f.f2574a;
    }
}
