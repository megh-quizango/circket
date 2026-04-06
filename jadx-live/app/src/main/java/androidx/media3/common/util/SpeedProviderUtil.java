package androidx.media3.common.util;

import androidx.media3.common.C;
import androidx.media3.common.audio.SpeedProvider;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
@UnstableApi
public class SpeedProviderUtil {
    private SpeedProviderUtil() {
    }

    public static long getDurationAfterSpeedProviderApplied(SpeedProvider speedProvider, long j10) {
        long j11 = 0;
        double dMin = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        while (j11 < j10) {
            long nextSpeedChangeTimeUs = speedProvider.getNextSpeedChangeTimeUs(j11);
            if (nextSpeedChangeTimeUs == C.TIME_UNSET) {
                nextSpeedChangeTimeUs = Long.MAX_VALUE;
            }
            com.bumptech.glide.d.z(nextSpeedChangeTimeUs > j11);
            dMin += (Math.min(nextSpeedChangeTimeUs, j10) - j11) / ((double) speedProvider.getSpeed(j11));
            j11 = nextSpeedChangeTimeUs;
        }
        return (long) Math.floor(dMin);
    }

    public static long getNextSpeedChangeSamplePosition(SpeedProvider speedProvider, long j10, int i10) {
        com.bumptech.glide.d.m(j10 >= 0);
        com.bumptech.glide.d.m(i10 > 0);
        long nextSpeedChangeTimeUs = speedProvider.getNextSpeedChangeTimeUs(Util.sampleCountToDurationUs(j10, i10));
        if (nextSpeedChangeTimeUs == C.TIME_UNSET) {
            return -1L;
        }
        return Util.durationUsToSampleCount(nextSpeedChangeTimeUs, i10);
    }

    public static float getSampleAlignedSpeed(SpeedProvider speedProvider, long j10, int i10) {
        com.bumptech.glide.d.m(j10 >= 0);
        com.bumptech.glide.d.m(i10 > 0);
        return speedProvider.getSpeed(Util.sampleCountToDurationUs(j10, i10));
    }
}
