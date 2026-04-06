package androidx.media3.extractor.mp4;

import androidx.annotation.Nullable;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import androidx.media3.extractor.SniffFailure;
import com.bumptech.glide.d;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
@UnstableApi
public final class UnsupportedBrandsSniffFailure implements SniffFailure {
    public final t3.a compatibleBrands;
    public final int majorBrand;

    public UnsupportedBrandsSniffFailure(int i10, @Nullable int[] iArr) {
        t3.a aVar;
        this.majorBrand = i10;
        if (iArr != null) {
            t3.a aVar2 = t3.a.l;
            aVar = iArr.length == 0 ? t3.a.l : new t3.a(Arrays.copyOf(iArr, iArr.length));
        } else {
            aVar = t3.a.l;
        }
        this.compatibleBrands = aVar;
    }

    public String toString() {
        ArrayList arrayList = new ArrayList(this.compatibleBrands.k);
        int i10 = 0;
        while (true) {
            t3.a aVar = this.compatibleBrands;
            int i11 = aVar.k;
            if (i10 >= i11) {
                return "UnsupportedBrands{major=" + Util.toFourccString(this.majorBrand) + ", compatible=" + arrayList + "}";
            }
            d.t(i10, i11);
            arrayList.add(Util.toFourccString(aVar.f3658j[i10]));
            i10++;
        }
    }
}
