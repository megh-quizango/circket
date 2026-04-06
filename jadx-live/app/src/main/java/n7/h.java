package n7;

import kotlin.jvm.internal.s;
import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class h extends a {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(f dataRepository, q5.a timeProvider) {
        super(dataRepository, timeProvider);
        s.g(dataRepository, "dataRepository");
        s.g(timeProvider, "timeProvider");
    }

    @Override // n7.a, n7.b
    public void cacheState() {
        f dataRepository = getDataRepository();
        m7.d influenceType = getInfluenceType();
        if (influenceType == null) {
            influenceType = m7.d.UNATTRIBUTED;
        }
        dataRepository.cacheNotificationInfluenceType(influenceType);
        getDataRepository().cacheNotificationOpenId(getDirectId());
    }

    @Override // n7.a
    public int getChannelLimit() {
        return getDataRepository().getNotificationLimit();
    }

    @Override // n7.a, n7.b
    public m7.c getChannelType() {
        return m7.c.NOTIFICATION;
    }

    @Override // n7.a, n7.b
    public String getIdTag() {
        return e.NOTIFICATION_ID_TAG;
    }

    @Override // n7.a
    public int getIndirectAttributionWindow() {
        return getDataRepository().getNotificationIndirectAttributionWindow();
    }

    @Override // n7.a
    public JSONArray getLastChannelObjects() throws JSONException {
        return getDataRepository().getLastNotificationsReceivedData();
    }

    @Override // n7.a
    public JSONArray getLastChannelObjectsReceivedByNewId(String str) {
        try {
            return getLastChannelObjects();
        } catch (JSONException e) {
            com.onesignal.debug.internal.logging.b.error("Generating Notification tracker getLastChannelObjects JSONObject ", e);
            return new JSONArray();
        }
    }

    @Override // n7.a
    public void initInfluencedTypeFromCache() {
        m7.d notificationCachedInfluenceType = getDataRepository().getNotificationCachedInfluenceType();
        if (notificationCachedInfluenceType.isIndirect()) {
            setIndirectIds(getLastReceivedIds());
        } else if (notificationCachedInfluenceType.isDirect()) {
            setDirectId(getDataRepository().getCachedNotificationOpenId());
        }
        setInfluenceType(notificationCachedInfluenceType);
        com.onesignal.debug.internal.logging.b.debug$default("NotificationTracker.initInfluencedTypeFromCache: " + this, null, 2, null);
    }

    @Override // n7.a
    public void saveChannelObjects(JSONArray channelObjects) {
        s.g(channelObjects, "channelObjects");
        getDataRepository().saveNotifications(channelObjects);
    }
}
