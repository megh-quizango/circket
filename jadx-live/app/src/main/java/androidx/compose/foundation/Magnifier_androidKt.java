package androidx.compose.foundation;

import android.os.Build;
import androidx.annotation.ChecksSdkIntAtLeast;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.semantics.SemanticsPropertyKey;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.DpSize;
import kotlin.jvm.internal.k;
import s9.c;
import s9.e;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class Magnifier_androidKt {
    private static final SemanticsPropertyKey<s9.a> MagnifierPositionInRoot = new SemanticsPropertyKey<>("MagnifierPositionInRoot", (e) null, 2, (k) null);

    public static final boolean equalsIncludingNaN(float f, float f8) {
        return (Float.isNaN(f) && Float.isNaN(f8)) || f == f8;
    }

    public static final SemanticsPropertyKey<s9.a> getMagnifierPositionInRoot() {
        return MagnifierPositionInRoot;
    }

    @ChecksSdkIntAtLeast(api = 28)
    public static final boolean isPlatformMagnifierSupported(int i10) {
        return i10 >= 28;
    }

    public static /* synthetic */ boolean isPlatformMagnifierSupported$default(int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = Build.VERSION.SDK_INT;
        }
        return isPlatformMagnifierSupported(i10);
    }

    /* JADX INFO: renamed from: magnifier-UpNRX3w, reason: not valid java name */
    public static final Modifier m303magnifierUpNRX3w(Modifier modifier, c cVar, c cVar2, c cVar3, float f, long j10, float f8, float f10, boolean z10) {
        return m306magnifierjPUL71Q$default(modifier, cVar, cVar2, cVar3, f, false, j10, f8, f10, z10, null, 512, null);
    }

    /* JADX INFO: renamed from: magnifier-UpNRX3w$default, reason: not valid java name */
    public static /* synthetic */ Modifier m304magnifierUpNRX3w$default(Modifier modifier, c cVar, c cVar2, c cVar3, float f, long j10, float f8, float f10, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            cVar2 = null;
        }
        if ((i10 & 4) != 0) {
            cVar3 = null;
        }
        if ((i10 & 8) != 0) {
            f = Float.NaN;
        }
        if ((i10 & 16) != 0) {
            j10 = DpSize.Companion.m6946getUnspecifiedMYxV2XQ();
        }
        if ((i10 & 32) != 0) {
            f8 = Dp.Companion.m6859getUnspecifiedD9Ej5fM();
        }
        if ((i10 & 64) != 0) {
            f10 = Dp.Companion.m6859getUnspecifiedD9Ej5fM();
        }
        if ((i10 & 128) != 0) {
            z10 = true;
        }
        return m303magnifierUpNRX3w(modifier, cVar, cVar2, cVar3, f, j10, f8, f10, z10);
    }

    /* JADX INFO: renamed from: magnifier-jPUL71Q, reason: not valid java name */
    public static final Modifier m305magnifierjPUL71Q(Modifier modifier, c cVar, c cVar2, c cVar3, float f, boolean z10, long j10, float f8, float f10, boolean z11, PlatformMagnifierFactory platformMagnifierFactory) {
        if (isPlatformMagnifierSupported$default(0, 1, null)) {
            return modifier.then(new MagnifierElement(cVar, cVar2, cVar3, f, z10, j10, f8, f10, z11, platformMagnifierFactory == null ? PlatformMagnifierFactory.Companion.getForCurrentPlatform() : platformMagnifierFactory, null));
        }
        return modifier;
    }

    /* JADX INFO: renamed from: magnifier-jPUL71Q$default, reason: not valid java name */
    public static /* synthetic */ Modifier m306magnifierjPUL71Q$default(Modifier modifier, c cVar, c cVar2, c cVar3, float f, boolean z10, long j10, float f8, float f10, boolean z11, PlatformMagnifierFactory platformMagnifierFactory, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            cVar2 = null;
        }
        if ((i10 & 4) != 0) {
            cVar3 = null;
        }
        if ((i10 & 8) != 0) {
            f = Float.NaN;
        }
        if ((i10 & 16) != 0) {
            z10 = false;
        }
        if ((i10 & 32) != 0) {
            j10 = DpSize.Companion.m6946getUnspecifiedMYxV2XQ();
        }
        if ((i10 & 64) != 0) {
            f8 = Dp.Companion.m6859getUnspecifiedD9Ej5fM();
        }
        if ((i10 & 128) != 0) {
            f10 = Dp.Companion.m6859getUnspecifiedD9Ej5fM();
        }
        if ((i10 & 256) != 0) {
            z11 = true;
        }
        if ((i10 & 512) != 0) {
            platformMagnifierFactory = null;
        }
        return m305magnifierjPUL71Q(modifier, cVar, cVar2, cVar3, f, z10, j10, f8, f10, z11, platformMagnifierFactory);
    }
}
