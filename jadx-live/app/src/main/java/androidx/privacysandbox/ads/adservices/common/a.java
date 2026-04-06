package androidx.privacysandbox.ads.adservices.common;

import android.adservices.common.KeyedFrequencyCap;
import android.adservices.customaudience.FetchAndJoinCustomAudienceRequest;
import android.adservices.signals.UpdateSignalsRequest;
import android.adservices.topics.EncryptedTopic;
import android.net.Uri;
import java.time.Duration;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class a {
    public static /* synthetic */ KeyedFrequencyCap.Builder a(int i10, int i11, Duration duration) {
        return new KeyedFrequencyCap.Builder(i10, i11, duration);
    }

    public static /* synthetic */ FetchAndJoinCustomAudienceRequest.Builder f(Uri uri) {
        return new FetchAndJoinCustomAudienceRequest.Builder(uri);
    }

    public static /* synthetic */ UpdateSignalsRequest.Builder i(Uri uri) {
        return new UpdateSignalsRequest.Builder(uri);
    }

    public static /* bridge */ /* synthetic */ EncryptedTopic k(Object obj) {
        return (EncryptedTopic) obj;
    }

    public static /* synthetic */ void p() {
    }

    public static /* synthetic */ void u() {
    }

    public static /* synthetic */ void w() {
    }
}
