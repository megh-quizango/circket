package com.instagram.common.viewpoint.core;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Dl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets.dex */
public class C1002Dl extends AbstractRunnableC1477Wc {
    public static String[] A02 = {"8bjSuFnY7Px2kfd2c5FIfhC79mNHlBDm", "1JhoOK1lCeFzNpWXu7eAiStn9xCsTPmH", "7NMloe4KmVhX4mabvoc5ZBvAFXalYV3E", "rfM3ikXL5SaocWaOB9TmjD2vsiJkKlJd", "sACTLZEyycWa5kMyrq", "mxP57EI80C5Gyk8oclCuNkT0toI", "e5qOGa2bHvCngaVTbxNZ2TaAb3gIhyF7", "QbLt5R1wGXlKwPtnoTvKgxPj8Dj"};
    public final /* synthetic */ int A00;
    public final /* synthetic */ C1890f6 A01;

    public C1002Dl(C1890f6 c1890f6, int i10) {
        this.A01 = c1890f6;
        this.A00 = i10;
    }

    @Override // com.instagram.common.viewpoint.core.AbstractRunnableC1477Wc
    public final void A07() {
        if (this.A01.A00.A00.getVideoView() != null && this.A00 <= 0) {
            C1890f6 c1890f6 = this.A01;
            String[] strArr = A02;
            if (strArr[6].charAt(3) == strArr[2].charAt(3)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A02;
            strArr2[5] = "CD7DGdNDLCY4UALZZjKA1HiDkec";
            strArr2[7] = "uQvfAiBAn4mqA7tCqZPrCPt4Ck3";
            c1890f6.A00.A00.getVideoView().A0i(false, 9);
        }
    }
}
