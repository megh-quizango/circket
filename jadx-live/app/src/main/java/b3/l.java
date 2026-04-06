package b3;

import android.graphics.RectF;
import androidx.annotation.FloatRange;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class l implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f867a;

    public l(@FloatRange(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, to = 1.0d) float f) {
        this.f867a = f;
    }

    @Override // b3.d
    public final float a(RectF rectF) {
        return Math.min(rectF.width(), rectF.height()) * this.f867a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof l) && this.f867a == ((l) obj).f867a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.f867a)});
    }

    public final String toString() {
        return androidx.compose.foundation.b.u(new StringBuilder(), "%", (int) (this.f867a * 100.0f));
    }
}
