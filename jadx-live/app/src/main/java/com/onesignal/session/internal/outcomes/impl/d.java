package com.onesignal.session.internal.outcomes.impl;

import d9.r0;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public interface d {
    Object cleanCachedUniqueOutcomeEventNotifications(i9.e<? super r0> eVar);

    Object deleteOldOutcomeEvent(f fVar, i9.e<? super r0> eVar);

    Object getAllEventsToSend(i9.e<? super List<f>> eVar);

    Object getNotCachedUniqueInfluencesForOutcome(String str, List<m7.b> list, i9.e<? super List<m7.b>> eVar);

    Object saveOutcomeEvent(f fVar, i9.e<? super r0> eVar);

    Object saveUniqueOutcomeEventParams(f fVar, i9.e<? super r0> eVar);
}
