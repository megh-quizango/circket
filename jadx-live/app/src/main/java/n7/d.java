package n7;

import kotlin.jvm.internal.s;
import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class d extends a {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(f dataRepository, q5.a timeProvider) {
        super(dataRepository, timeProvider);
        s.g(dataRepository, "dataRepository");
        s.g(timeProvider, "timeProvider");
    }

    @Override // n7.a, n7.b
    public void cacheState() {
        m7.d influenceType = getInfluenceType();
        if (influenceType == null) {
            influenceType = m7.d.UNATTRIBUTED;
        }
        f dataRepository = getDataRepository();
        if (influenceType == m7.d.DIRECT) {
            influenceType = m7.d.INDIRECT;
        }
        dataRepository.cacheIAMInfluenceType(influenceType);
    }

    @Override // n7.a
    public int getChannelLimit() {
        return getDataRepository().getIamLimit();
    }

    @Override // n7.a, n7.b
    public m7.c getChannelType() {
        return m7.c.IAM;
    }

    @Override // n7.a, n7.b
    public String getIdTag() {
        return e.IAM_ID_TAG;
    }

    @Override // n7.a
    public int getIndirectAttributionWindow() {
        return getDataRepository().getIamIndirectAttributionWindow();
    }

    @Override // n7.a
    public JSONArray getLastChannelObjects() throws JSONException {
        return getDataRepository().getLastIAMsReceivedData();
    }

    @Override // n7.a
    public JSONArray getLastChannelObjectsReceivedByNewId(String str) {
        try {
            JSONArray lastChannelObjects = getLastChannelObjects();
            try {
                JSONArray jSONArray = new JSONArray();
                int length = lastChannelObjects.length();
                for (int i10 = 0; i10 < length; i10++) {
                    if (!s.b(str, lastChannelObjects.getJSONObject(i10).getString(getIdTag()))) {
                        jSONArray.put(lastChannelObjects.getJSONObject(i10));
                    }
                }
                return jSONArray;
            } catch (JSONException e) {
                com.onesignal.debug.internal.logging.b.error("Generating tracker lastChannelObjectReceived get JSONObject ", e);
                return lastChannelObjects;
            }
        } catch (JSONException e10) {
            com.onesignal.debug.internal.logging.b.error("Generating IAM tracker getLastChannelObjects JSONObject ", e10);
            return new JSONArray();
        }
    }

    @Override // n7.a
    public void initInfluencedTypeFromCache() {
        m7.d iamCachedInfluenceType = getDataRepository().getIamCachedInfluenceType();
        if (iamCachedInfluenceType.isIndirect()) {
            setIndirectIds(getLastReceivedIds());
        }
        setInfluenceType(iamCachedInfluenceType);
        com.onesignal.debug.internal.logging.b.debug$default("InAppMessageTracker.initInfluencedTypeFromCache: " + this, null, 2, null);
    }

    @Override // n7.a
    public void saveChannelObjects(JSONArray channelObjects) {
        s.g(channelObjects, "channelObjects");
        getDataRepository().saveIAMs(channelObjects);
    }
}
