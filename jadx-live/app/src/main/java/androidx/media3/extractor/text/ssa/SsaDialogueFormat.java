package androidx.media3.extractor.text.ssa;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.bumptech.glide.d;
import ea.f0;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
final class SsaDialogueFormat {
    public final int endTimeIndex;
    public final int layerIndex;
    public final int length;
    public final int startTimeIndex;
    public final int styleIndex;
    public final int textIndex;

    private SsaDialogueFormat(int i10, int i11, int i12, int i13, int i14, int i15) {
        this.layerIndex = i10;
        this.startTimeIndex = i11;
        this.endTimeIndex = i12;
        this.styleIndex = i13;
        this.textIndex = i14;
        this.length = i15;
    }

    @Nullable
    public static SsaDialogueFormat fromFormatLine(String str) {
        d.m(str.startsWith("Format:"));
        String[] strArrSplit = TextUtils.split(str.substring(7), ",");
        int i10 = -1;
        int i11 = -1;
        int i12 = -1;
        int i13 = -1;
        int i14 = -1;
        for (int i15 = 0; i15 < strArrSplit.length; i15++) {
            String strF0 = f0.f0(strArrSplit[i15].trim());
            strF0.getClass();
            switch (strF0) {
                case "end":
                    i12 = i15;
                    break;
                case "text":
                    i14 = i15;
                    break;
                case "layer":
                    i10 = i15;
                    break;
                case "start":
                    i11 = i15;
                    break;
                case "style":
                    i13 = i15;
                    break;
            }
        }
        if (i11 == -1 || i12 == -1 || i14 == -1) {
            return null;
        }
        return new SsaDialogueFormat(i10, i11, i12, i13, i14, strArrSplit.length);
    }
}
