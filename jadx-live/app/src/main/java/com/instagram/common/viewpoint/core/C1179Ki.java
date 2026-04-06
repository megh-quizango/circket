package com.instagram.common.viewpoint.core;

import androidx.media3.exoplayer.upstream.CmcdData;
import java.util.Comparator;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ki, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets.dex */
public class C1179Ki {
    public static String[] A02 = {"qTeBguUhuyM1MFes5Wth7HwI8JVW0esL", "wy2OEDVCsbs7Li1HpnMScgVTk8nNd5Di", "4", "CU9fduzhq9VQNbJmZcJcyCUxTgO6nbWs", "5", CmcdData.STREAMING_FORMAT_SS, "JcGduWYdz", "iAKvMVZDfF33p8y0i7fbnjg8iQoR6jrx"};
    public static final Comparator<C1179Ki> A03 = new Comparator() { // from class: com.facebook.ads.redexgen.X.Kh
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return Integer.compare(((C1179Ki) obj).A01.A00, ((C1179Ki) obj2).A01.A00);
        }
    };
    public final int A00;
    public final C1180Kj A01;

    public C1179Ki(C1180Kj c1180Kj, int i10) {
        this.A01 = c1180Kj;
        this.A00 = i10;
    }

    public static /* synthetic */ Comparator A03() {
        Comparator<C1179Ki> comparator = A03;
        if (A02[1].charAt(25) != '8') {
            throw new RuntimeException();
        }
        String[] strArr = A02;
        strArr[4] = CmcdData.STREAMING_FORMAT_HLS;
        strArr[5] = "u";
        return comparator;
    }
}
