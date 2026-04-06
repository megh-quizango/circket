package b3;

import android.graphics.RectF;
import androidx.annotation.NonNull;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class b implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f843a;
    public final float b;

    public b(float f, @NonNull d dVar) {
        while (dVar instanceof b) {
            dVar = ((b) dVar).f843a;
            f += ((b) dVar).b;
        }
        this.f843a = dVar;
        this.b = f;
    }

    @Override // b3.d
    public final float a(RectF rectF) {
        return Math.max(0.0f, this.f843a.a(rectF) + this.b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f843a.equals(bVar.f843a) && this.b == bVar.b;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f843a, Float.valueOf(this.b)});
    }
}
