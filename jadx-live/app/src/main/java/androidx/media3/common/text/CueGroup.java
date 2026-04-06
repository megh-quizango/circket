package androidx.media3.common.text;

import android.os.Bundle;
import androidx.media3.common.b;
import androidx.media3.common.util.BundleCollectionUtil;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import java.util.ArrayList;
import java.util.List;
import p3.e2;
import p3.h2;
import p3.k2;
import p3.p0;
import p3.q0;
import p3.s0;
import p3.u;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final class CueGroup {
    private static final h2 CUES_PRIORITY_COMPARATOR = new u(new b(15), e2.k);

    @UnstableApi
    public static final CueGroup EMPTY_TIME_ZERO;
    private static final String FIELD_CUES;
    private static final String FIELD_PRESENTATION_TIME_US;
    public final s0 cues;

    @UnstableApi
    public final long presentationTimeUs;

    static {
        q0 q0Var = s0.k;
        EMPTY_TIME_ZERO = new CueGroup(k2.n, 0L);
        FIELD_CUES = Util.intToStringMaxRadix(0);
        FIELD_PRESENTATION_TIME_US = Util.intToStringMaxRadix(1);
    }

    @UnstableApi
    public CueGroup(List<Cue> list, long j10) {
        this.cues = s0.q(list, CUES_PRIORITY_COMPARATOR);
        this.presentationTimeUs = j10;
    }

    private static s0 filterOutBitmapCues(List<Cue> list) {
        q0 q0Var = s0.k;
        p0 p0Var = new p0();
        for (int i10 = 0; i10 < list.size(); i10++) {
            if (list.get(i10).bitmap == null) {
                p0Var.c(list.get(i10));
            }
        }
        return p0Var.g();
    }

    @UnstableApi
    public static CueGroup fromBundle(Bundle bundle) {
        ArrayList parcelableArrayList = bundle.getParcelableArrayList(FIELD_CUES);
        return new CueGroup(parcelableArrayList == null ? k2.n : BundleCollectionUtil.fromBundleList(new b(16), parcelableArrayList), bundle.getLong(FIELD_PRESENTATION_TIME_US));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Integer lambda$static$0(Cue cue) {
        return Integer.valueOf(cue.zIndex);
    }

    @UnstableApi
    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList(FIELD_CUES, BundleCollectionUtil.toBundleArrayList(filterOutBitmapCues(this.cues), new b(17)));
        bundle.putLong(FIELD_PRESENTATION_TIME_US, this.presentationTimeUs);
        return bundle;
    }
}
