package q6;

import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class b implements p6.a {
    @Override // p6.a
    public void trackInfluenceOpenEvent() {
    }

    @Override // p6.a
    public void trackOpenedEvent(String notificationId, String campaign) {
        s.g(notificationId, "notificationId");
        s.g(campaign, "campaign");
    }

    @Override // p6.a
    public void trackReceivedEvent(String notificationId, String campaign) {
        s.g(notificationId, "notificationId");
        s.g(campaign, "campaign");
    }
}
