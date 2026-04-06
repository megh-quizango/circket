package androidx.compose.ui;

import androidx.webkit.Profile;
import kotlin.jvm.internal.k;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class FrameRateCategory {
    private final float value;
    public static final Companion Companion = new Companion(null);
    private static final float Default = m3607constructorimpl(Float.NaN);
    private static final float Normal = m3607constructorimpl(-3.0f);
    private static final float High = m3607constructorimpl(-4.0f);

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class Companion {
        public /* synthetic */ Companion(k kVar) {
            this();
        }

        /* JADX INFO: renamed from: getDefault-NSsRyOo, reason: not valid java name */
        public final float m3613getDefaultNSsRyOo() {
            return FrameRateCategory.Default;
        }

        /* JADX INFO: renamed from: getHigh-NSsRyOo, reason: not valid java name */
        public final float m3614getHighNSsRyOo() {
            return FrameRateCategory.High;
        }

        /* JADX INFO: renamed from: getNormal-NSsRyOo, reason: not valid java name */
        public final float m3615getNormalNSsRyOo() {
            return FrameRateCategory.Normal;
        }

        private Companion() {
        }
    }

    private /* synthetic */ FrameRateCategory(float f) {
        this.value = f;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ FrameRateCategory m3606boximpl(float f) {
        return new FrameRateCategory(f);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    private static float m3607constructorimpl(float f) {
        return f;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m3608equalsimpl(float f, Object obj) {
        return (obj instanceof FrameRateCategory) && Float.compare(f, ((FrameRateCategory) obj).m3612unboximpl()) == 0;
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m3609equalsimpl0(float f, float f8) {
        return Float.compare(f, f8) == 0;
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m3610hashCodeimpl(float f) {
        return Float.hashCode(f);
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m3611toStringimpl(float f) {
        return f == -3.0f ? "Normal" : f == -4.0f ? "High" : Profile.DEFAULT_PROFILE_NAME;
    }

    public boolean equals(Object obj) {
        return m3608equalsimpl(this.value, obj);
    }

    public int hashCode() {
        return m3610hashCodeimpl(this.value);
    }

    public String toString() {
        return m3611toStringimpl(this.value);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ float m3612unboximpl() {
        return this.value;
    }
}
