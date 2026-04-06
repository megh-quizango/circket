package x;

import android.graphics.PointF;
import androidx.annotation.ColorInt;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f3964a;
    public String b;
    public float c;
    public b d;
    public int e;
    public float f;
    public float g;
    public int h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f3965i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f3966j;
    public boolean k;
    public PointF l;
    public PointF m;

    public c(String str, String str2, float f, b bVar, int i10, float f8, float f10, @ColorInt int i11, @ColorInt int i12, float f11, boolean z10, PointF pointF, PointF pointF2) {
        this.f3964a = str;
        this.b = str2;
        this.c = f;
        this.d = bVar;
        this.e = i10;
        this.f = f8;
        this.g = f10;
        this.h = i11;
        this.f3965i = i12;
        this.f3966j = f11;
        this.k = z10;
        this.l = pointF;
        this.m = pointF2;
    }

    public final int hashCode() {
        int iOrdinal = ((this.d.ordinal() + (((int) (androidx.compose.foundation.b.d(this.f3964a.hashCode() * 31, 31, this.b) + this.c)) * 31)) * 31) + this.e;
        long jFloatToRawIntBits = Float.floatToRawIntBits(this.f);
        return (((iOrdinal * 31) + ((int) (jFloatToRawIntBits ^ (jFloatToRawIntBits >>> 32)))) * 31) + this.h;
    }

    public c() {
    }
}
