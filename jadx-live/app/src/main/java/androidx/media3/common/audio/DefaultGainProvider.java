package androidx.media3.common.audio;

import android.util.Pair;
import androidx.annotation.IntRange;
import androidx.media3.common.C;
import androidx.media3.common.audio.DefaultGainProvider;
import androidx.media3.common.audio.GainProcessor;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.util.Iterator;
import java.util.Map;
import o3.l;
import p3.b3;
import p3.g0;
import p3.i2;
import p3.y1;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
@UnstableApi
public final class DefaultGainProvider implements GainProcessor.GainProvider {
    private static final float GAIN_UNSET = -3.4028235E38f;
    private final float defaultGain;
    private final b3 gainMap;
    public static final FadeProvider FADE_IN_LINEAR = new androidx.compose.ui.graphics.colorspace.a(21);
    public static final FadeProvider FADE_OUT_LINEAR = new androidx.compose.ui.graphics.colorspace.a(22);
    public static final FadeProvider FADE_IN_EQUAL_POWER = new androidx.compose.ui.graphics.colorspace.a(23);
    public static final FadeProvider FADE_OUT_EQUAL_POWER = new androidx.compose.ui.graphics.colorspace.a(24);

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class Builder {
        private final float defaultGain;
        private final b3 gainMap;

        public Builder(float f) {
            b3 b3Var = new b3();
            this.gainMap = b3Var;
            this.defaultGain = f;
            b3Var.c(i2.l, new androidx.media3.common.b(14));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ Float lambda$addFadeAt$1(long j10, FadeProvider fadeProvider, long j11, Pair pair) {
            int iIntValue = ((Integer) pair.second).intValue();
            return Float.valueOf(fadeProvider.getGainFactorAt(((Long) pair.first).longValue() - Util.durationUsToSampleCount(j10, iIntValue), Util.durationUsToSampleCount(j11, iIntValue)));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ Float lambda$new$0(Pair pair) {
            return Float.valueOf(-3.4028235E38f);
        }

        public Builder addFadeAt(@IntRange(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_LONG) final long j10, @IntRange(from = 1) final long j11, final FadeProvider fadeProvider) {
            com.bumptech.glide.d.m(j10 >= 0);
            com.bumptech.glide.d.m(j11 > 1);
            int i10 = 2;
            this.gainMap.c(new i2(new g0(Long.valueOf(j10), i10), new g0(Long.valueOf(j10 + j11), i10)), new l() { // from class: androidx.media3.common.audio.e
                @Override // o3.l
                public final Object apply(Object obj) {
                    return DefaultGainProvider.Builder.lambda$addFadeAt$1(j10, fadeProvider, j11, (Pair) obj);
                }
            });
            return this;
        }

        public DefaultGainProvider build() {
            return new DefaultGainProvider(this.gainMap, this.defaultGain);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public interface FadeProvider {
        float getGainFactorAt(@IntRange(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_LONG) long j10, @IntRange(from = 1) long j11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ float lambda$static$0(long j10, long j11) {
        return j10 / j11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ float lambda$static$1(long j10, long j11) {
        return (j11 - j10) / j11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ float lambda$static$2(long j10, long j11) {
        return (float) Math.sin((j10 * 1.5707963267948966d) / j11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ float lambda$static$3(long j10, long j11) {
        return (float) Math.cos((j10 * 1.5707963267948966d) / j11);
    }

    @Override // androidx.media3.common.audio.GainProcessor.GainProvider
    public float getGainFactorAtSamplePosition(@IntRange(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_LONG) long j10, @IntRange(from = 1) int i10) {
        com.bumptech.glide.d.z(i10 > 0);
        com.bumptech.glide.d.m(j10 >= 0);
        Map.Entry entryB = this.gainMap.b(Long.valueOf(Util.sampleCountToDurationUs(j10, i10)));
        l lVar = (l) (entryB == null ? null : entryB.getValue());
        lVar.getClass();
        float fFloatValue = ((Float) lVar.apply(Pair.create(Long.valueOf(j10), Integer.valueOf(i10)))).floatValue();
        return fFloatValue == -3.4028235E38f ? this.defaultGain : fFloatValue;
    }

    @Override // androidx.media3.common.audio.GainProcessor.GainProvider
    public long isUnityUntil(@IntRange(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_LONG) long j10, @IntRange(from = 1) int i10) {
        com.bumptech.glide.d.z(i10 > 0);
        com.bumptech.glide.d.m(j10 >= 0);
        Map.Entry entryB = this.gainMap.b(Long.valueOf(Util.sampleCountToDurationUs(j10, i10)));
        entryB.getClass();
        float fFloatValue = ((Float) ((l) entryB.getValue()).apply(Pair.create(Long.valueOf(j10), Integer.valueOf(i10)))).floatValue();
        if (fFloatValue == 1.0f) {
            return j10 + 1;
        }
        if (this.defaultGain != 1.0f || fFloatValue != -3.4028235E38f) {
            return C.TIME_UNSET;
        }
        if (((i2) entryB.getKey()).k != g0.l) {
            return Util.durationUsToSampleCount(((Long) ((i2) entryB.getKey()).k.d()).longValue(), i10);
        }
        return Long.MIN_VALUE;
    }

    private DefaultGainProvider(b3 b3Var, float f) {
        b3 b3Var2 = new b3();
        this.gainMap = b3Var2;
        y1 y1Var = (y1) b3Var.a();
        new p3.e(y1Var, 1);
        Iterator itB = y1Var.b();
        while (itB.hasNext()) {
            Map.Entry entry = (Map.Entry) itB.next();
            b3Var2.c((i2) entry.getKey(), entry.getValue());
        }
        this.defaultGain = f;
    }
}
