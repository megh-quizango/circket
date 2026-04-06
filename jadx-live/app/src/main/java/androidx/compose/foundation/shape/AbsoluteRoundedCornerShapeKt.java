package androidx.compose.foundation.shape;

import androidx.annotation.IntRange;
import androidx.compose.ui.unit.Dp;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class AbsoluteRoundedCornerShapeKt {
    public static final AbsoluteRoundedCornerShape AbsoluteRoundedCornerShape(CornerSize cornerSize) {
        return new AbsoluteRoundedCornerShape(cornerSize, cornerSize, cornerSize, cornerSize);
    }

    public static /* synthetic */ AbsoluteRoundedCornerShape AbsoluteRoundedCornerShape$default(float f, float f8, float f10, float f11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f = 0.0f;
        }
        if ((i10 & 2) != 0) {
            f8 = 0.0f;
        }
        if ((i10 & 4) != 0) {
            f10 = 0.0f;
        }
        if ((i10 & 8) != 0) {
            f11 = 0.0f;
        }
        return AbsoluteRoundedCornerShape(f, f8, f10, f11);
    }

    /* JADX INFO: renamed from: AbsoluteRoundedCornerShape-0680j_4, reason: not valid java name */
    public static final AbsoluteRoundedCornerShape m968AbsoluteRoundedCornerShape0680j_4(float f) {
        return AbsoluteRoundedCornerShape(CornerSizeKt.m972CornerSize0680j_4(f));
    }

    /* JADX INFO: renamed from: AbsoluteRoundedCornerShape-a9UjIt4, reason: not valid java name */
    public static final AbsoluteRoundedCornerShape m969AbsoluteRoundedCornerShapea9UjIt4(float f, float f8, float f10, float f11) {
        return new AbsoluteRoundedCornerShape(CornerSizeKt.m972CornerSize0680j_4(f), CornerSizeKt.m972CornerSize0680j_4(f8), CornerSizeKt.m972CornerSize0680j_4(f10), CornerSizeKt.m972CornerSize0680j_4(f11));
    }

    /* JADX INFO: renamed from: AbsoluteRoundedCornerShape-a9UjIt4$default, reason: not valid java name */
    public static /* synthetic */ AbsoluteRoundedCornerShape m970AbsoluteRoundedCornerShapea9UjIt4$default(float f, float f8, float f10, float f11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f = Dp.m6839constructorimpl(0);
        }
        if ((i10 & 2) != 0) {
            f8 = Dp.m6839constructorimpl(0);
        }
        if ((i10 & 4) != 0) {
            f10 = Dp.m6839constructorimpl(0);
        }
        if ((i10 & 8) != 0) {
            f11 = Dp.m6839constructorimpl(0);
        }
        return m969AbsoluteRoundedCornerShapea9UjIt4(f, f8, f10, f11);
    }

    public static final AbsoluteRoundedCornerShape AbsoluteRoundedCornerShape(float f) {
        return AbsoluteRoundedCornerShape(CornerSizeKt.CornerSize(f));
    }

    public static /* synthetic */ AbsoluteRoundedCornerShape AbsoluteRoundedCornerShape$default(int i10, int i11, int i12, int i13, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            i10 = 0;
        }
        if ((i14 & 2) != 0) {
            i11 = 0;
        }
        if ((i14 & 4) != 0) {
            i12 = 0;
        }
        if ((i14 & 8) != 0) {
            i13 = 0;
        }
        return AbsoluteRoundedCornerShape(i10, i11, i12, i13);
    }

    public static final AbsoluteRoundedCornerShape AbsoluteRoundedCornerShape(int i10) {
        return AbsoluteRoundedCornerShape(CornerSizeKt.CornerSize(i10));
    }

    public static final AbsoluteRoundedCornerShape AbsoluteRoundedCornerShape(float f, float f8, float f10, float f11) {
        return new AbsoluteRoundedCornerShape(CornerSizeKt.CornerSize(f), CornerSizeKt.CornerSize(f8), CornerSizeKt.CornerSize(f10), CornerSizeKt.CornerSize(f11));
    }

    public static final AbsoluteRoundedCornerShape AbsoluteRoundedCornerShape(@IntRange(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_LONG, to = 100) int i10, @IntRange(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_LONG, to = 100) int i11, @IntRange(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_LONG, to = 100) int i12, @IntRange(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_LONG, to = 100) int i13) {
        return new AbsoluteRoundedCornerShape(CornerSizeKt.CornerSize(i10), CornerSizeKt.CornerSize(i11), CornerSizeKt.CornerSize(i12), CornerSizeKt.CornerSize(i13));
    }
}
