package com.google.android.gms.internal.ads;

import android.util.Base64;
import androidx.privacysandbox.ads.adservices.topics.GetTopicsResponse;
import androidx.privacysandbox.ads.adservices.topics.Topic;
import u3.f0;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
final /* synthetic */ class zzfbq implements zzgyw {
    static final /* synthetic */ zzfbq zza = new zzfbq();

    private /* synthetic */ zzfbq() {
    }

    @Override // com.google.android.gms.internal.ads.zzgyw
    public final /* synthetic */ f0 zza(Object obj) {
        GetTopicsResponse getTopicsResponse = (GetTopicsResponse) obj;
        if (getTopicsResponse == null) {
            return zzgzo.zza(new zzfbs("", 1, null));
        }
        zzifk zzifkVarZzc = zzifl.zzc();
        for (Topic topic : getTopicsResponse.getTopics()) {
            zzifi zzifiVarZzc = zzifj.zzc();
            zzifiVarZzc.zza(topic.getTopicId());
            zzifiVarZzc.zzb(topic.getModelVersion());
            zzifiVarZzc.zzc(topic.getTaxonomyVersion());
            zzifkVarZzc.zza((zzifj) zzifiVarZzc.zzbu());
        }
        return zzgzo.zza(new zzfbs(Base64.encodeToString(((zzifl) zzifkVarZzc.zzbu()).zzaN(), 1), 1, null));
    }
}
