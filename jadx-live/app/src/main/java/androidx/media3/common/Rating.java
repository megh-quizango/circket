package androidx.media3.common;

import android.os.Bundle;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public abstract class Rating {
    static final String FIELD_RATING_TYPE = Util.intToStringMaxRadix(0);
    static final int RATING_TYPE_HEART = 0;
    static final int RATING_TYPE_PERCENTAGE = 1;
    static final int RATING_TYPE_STAR = 2;
    static final int RATING_TYPE_THUMB = 3;
    static final int RATING_TYPE_UNSET = -1;
    static final float RATING_UNSET = -1.0f;

    @UnstableApi
    public static Rating fromBundle(Bundle bundle) {
        int i10 = bundle.getInt(FIELD_RATING_TYPE, -1);
        if (i10 == 0) {
            return HeartRating.fromBundle(bundle);
        }
        if (i10 == 1) {
            return PercentageRating.fromBundle(bundle);
        }
        if (i10 == 2) {
            return StarRating.fromBundle(bundle);
        }
        if (i10 == 3) {
            return ThumbRating.fromBundle(bundle);
        }
        throw new IllegalArgumentException(a5.a.h(i10, "Unknown RatingType: "));
    }

    public abstract boolean isRated();

    @UnstableApi
    public abstract Bundle toBundle();
}
