package com.onesignal.notifications.internal;

import androidx.core.app.NotificationCompat;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.google.firebase.messaging.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.s;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class c implements o6.c {
    private List<? extends o6.b> actionButtons;
    private JSONObject additionalData;
    private int androidNotificationId;
    private o6.a backgroundImageLayout;
    private String bigPicture;
    private String body;
    private String collapseId;
    private final com.onesignal.common.threading.d displayWaiter;
    private String fromProjectNumber;
    private String groupKey;
    private String groupMessage;
    private List<c> groupedNotifications;
    private String largeIcon;
    private String launchURL;
    private String ledColor;
    private int lockScreenVisibility;
    private NotificationCompat.Extender notificationExtender;
    private String notificationId;
    private int priority;
    private String rawPayload;
    private long sentTime;
    private String smallIcon;
    private String smallIconAccentColor;
    private String sound;
    private String templateId;
    private String templateName;
    private String title;
    private int ttl;

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class a implements o6.b {
        private final String icon;
        private final String id;
        private final String text;

        public a() {
            this(null, null, null, 7, null);
        }

        @Override // o6.b
        public String getIcon() {
            return this.icon;
        }

        @Override // o6.b
        public String getId() {
            return this.id;
        }

        @Override // o6.b
        public String getText() {
            return this.text;
        }

        public final JSONObject toJSONObject() {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("id", getId());
                jSONObject.put("text", getText());
                jSONObject.put("icon", getIcon());
                return jSONObject;
            } catch (Throwable th) {
                th.printStackTrace();
                return jSONObject;
            }
        }

        public a(String str, String str2, String str3) {
            this.id = str;
            this.text = str2;
            this.icon = str3;
        }

        public /* synthetic */ a(String str, String str2, String str3, int i10, k kVar) {
            this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public c(JSONObject payload, q5.a time) {
        this(null, payload, 0, time);
        s.g(payload, "payload");
        s.g(time, "time");
    }

    private final void initPayloadData(JSONObject jSONObject, q5.a aVar) {
        try {
            JSONObject customJSONObject = z6.e.INSTANCE.getCustomJSONObject(jSONObject);
            long currentTimeMillis = aVar.getCurrentTimeMillis();
            if (jSONObject.has(Constants.MessagePayloadKeys.TTL)) {
                setSentTime(jSONObject.optLong(Constants.MessagePayloadKeys.SENT_TIME, currentTimeMillis) / ((long) 1000));
                setTtl(jSONObject.optInt(Constants.MessagePayloadKeys.TTL, 259200));
            } else if (jSONObject.has(com.onesignal.notifications.bridges.a.HMS_TTL_KEY)) {
                setSentTime(jSONObject.optLong(com.onesignal.notifications.bridges.a.HMS_SENT_TIME_KEY, currentTimeMillis) / ((long) 1000));
                setTtl(jSONObject.optInt(com.onesignal.notifications.bridges.a.HMS_TTL_KEY, 259200));
            } else {
                setSentTime(currentTimeMillis / ((long) 1000));
                setTtl(259200);
            }
            setNotificationId(com.onesignal.common.e.safeString(customJSONObject, "i"));
            setTemplateId(com.onesignal.common.e.safeString(customJSONObject, "ti"));
            setTemplateName(com.onesignal.common.e.safeString(customJSONObject, "tn"));
            String string = jSONObject.toString();
            s.f(string, "toString(...)");
            setRawPayload(string);
            setAdditionalData(com.onesignal.common.e.safeJSONObject(customJSONObject, "a"));
            setLaunchURL(com.onesignal.common.e.safeString(customJSONObject, "u"));
            setBody(com.onesignal.common.e.safeString(jSONObject, "alert"));
            setTitle(com.onesignal.common.e.safeString(jSONObject, "title"));
            setSmallIcon(com.onesignal.common.e.safeString(jSONObject, "sicon"));
            setBigPicture(com.onesignal.common.e.safeString(jSONObject, "bicon"));
            setLargeIcon(com.onesignal.common.e.safeString(jSONObject, "licon"));
            setSound(com.onesignal.common.e.safeString(jSONObject, "sound"));
            setGroupKey(com.onesignal.common.e.safeString(jSONObject, "grp"));
            setGroupMessage(com.onesignal.common.e.safeString(jSONObject, "grp_msg"));
            setSmallIconAccentColor(com.onesignal.common.e.safeString(jSONObject, "bgac"));
            setLedColor(com.onesignal.common.e.safeString(jSONObject, "ledc"));
            String strSafeString = com.onesignal.common.e.safeString(jSONObject, "vis");
            if (strSafeString != null) {
                setLockScreenVisibility(Integer.parseInt(strSafeString));
            }
            setFromProjectNumber(com.onesignal.common.e.safeString(jSONObject, "from"));
            setPriority(jSONObject.optInt("pri", 0));
            String strSafeString2 = com.onesignal.common.e.safeString(jSONObject, Constants.MessagePayloadKeys.COLLAPSE_KEY);
            if (!"do_not_collapse".equals(strSafeString2)) {
                setCollapseId(strSafeString2);
            }
            try {
                setActionButtonsFromData();
            } catch (Throwable th) {
                com.onesignal.debug.internal.logging.b.error("Error assigning OSNotificationReceivedEvent.actionButtons values!", th);
            }
            try {
                setBackgroundImageLayoutFromData(jSONObject);
            } catch (Throwable th2) {
                com.onesignal.debug.internal.logging.b.error("Error assigning OSNotificationReceivedEvent.backgroundImageLayout values!", th2);
            }
        } catch (Throwable th3) {
            com.onesignal.debug.internal.logging.b.error("Error assigning OSNotificationReceivedEvent payload values!", th3);
        }
    }

    private final void setActionButtonsFromData() throws Throwable {
        if (getAdditionalData() != null) {
            JSONObject additionalData = getAdditionalData();
            s.d(additionalData);
            if (additionalData.has("actionButtons")) {
                JSONObject additionalData2 = getAdditionalData();
                s.d(additionalData2);
                JSONArray jSONArray = additionalData2.getJSONArray("actionButtons");
                ArrayList arrayList = new ArrayList();
                int length = jSONArray.length();
                for (int i10 = 0; i10 < length; i10++) {
                    JSONObject jSONObject = jSONArray.getJSONObject(i10);
                    s.d(jSONObject);
                    arrayList.add(new a(com.onesignal.common.e.safeString(jSONObject, "id"), com.onesignal.common.e.safeString(jSONObject, "text"), com.onesignal.common.e.safeString(jSONObject, "icon")));
                }
                setActionButtons(arrayList);
                JSONObject additionalData3 = getAdditionalData();
                s.d(additionalData3);
                additionalData3.remove("actionId");
                JSONObject additionalData4 = getAdditionalData();
                s.d(additionalData4);
                additionalData4.remove("actionButtons");
            }
        }
    }

    private final void setBackgroundImageLayoutFromData(JSONObject jSONObject) throws Throwable {
        String strSafeString = com.onesignal.common.e.safeString(jSONObject, "bg_img");
        if (strSafeString != null) {
            JSONObject jSONObject2 = new JSONObject(strSafeString);
            setBackgroundImageLayout(new o6.a(com.onesignal.common.e.safeString(jSONObject2, "img"), com.onesignal.common.e.safeString(jSONObject2, "tc"), com.onesignal.common.e.safeString(jSONObject2, "bc")));
        }
    }

    @Override // o6.c, o6.d
    public void display() {
        this.displayWaiter.wake(Boolean.TRUE);
    }

    @Override // o6.c, o6.e, o6.f, o6.d
    public List<o6.b> getActionButtons() {
        return this.actionButtons;
    }

    @Override // o6.c, o6.e, o6.f, o6.d
    public JSONObject getAdditionalData() {
        return this.additionalData;
    }

    @Override // o6.c, o6.e, o6.f, o6.d
    public int getAndroidNotificationId() {
        return this.androidNotificationId;
    }

    @Override // o6.c, o6.e, o6.f, o6.d
    public o6.a getBackgroundImageLayout() {
        return this.backgroundImageLayout;
    }

    @Override // o6.c, o6.e, o6.f, o6.d
    public String getBigPicture() {
        return this.bigPicture;
    }

    @Override // o6.c, o6.e, o6.f, o6.d
    public String getBody() {
        return this.body;
    }

    @Override // o6.c, o6.e, o6.f, o6.d
    public String getCollapseId() {
        return this.collapseId;
    }

    public final com.onesignal.common.threading.d getDisplayWaiter() {
        return this.displayWaiter;
    }

    @Override // o6.c, o6.e, o6.f, o6.d
    public String getFromProjectNumber() {
        return this.fromProjectNumber;
    }

    @Override // o6.c, o6.e, o6.f, o6.d
    public String getGroupKey() {
        return this.groupKey;
    }

    @Override // o6.c, o6.e, o6.f, o6.d
    public String getGroupMessage() {
        return this.groupMessage;
    }

    @Override // o6.c, o6.e, o6.f, o6.d
    public List<c> getGroupedNotifications() {
        return this.groupedNotifications;
    }

    @Override // o6.c, o6.e, o6.f, o6.d
    public String getLargeIcon() {
        return this.largeIcon;
    }

    @Override // o6.c, o6.e, o6.f, o6.d
    public String getLaunchURL() {
        return this.launchURL;
    }

    @Override // o6.c, o6.e, o6.f, o6.d
    public String getLedColor() {
        return this.ledColor;
    }

    @Override // o6.c, o6.e, o6.f, o6.d
    public int getLockScreenVisibility() {
        return this.lockScreenVisibility;
    }

    public final NotificationCompat.Extender getNotificationExtender() {
        return this.notificationExtender;
    }

    @Override // o6.c, o6.e, o6.f, o6.d
    public String getNotificationId() {
        return this.notificationId;
    }

    @Override // o6.c, o6.e, o6.f, o6.d
    public int getPriority() {
        return this.priority;
    }

    @Override // o6.c, o6.e, o6.f, o6.d
    public String getRawPayload() {
        return this.rawPayload;
    }

    @Override // o6.c, o6.e, o6.f, o6.d
    public long getSentTime() {
        return this.sentTime;
    }

    @Override // o6.c, o6.e, o6.f, o6.d
    public String getSmallIcon() {
        return this.smallIcon;
    }

    @Override // o6.c, o6.e, o6.f, o6.d
    public String getSmallIconAccentColor() {
        return this.smallIconAccentColor;
    }

    @Override // o6.c, o6.e, o6.f, o6.d
    public String getSound() {
        return this.sound;
    }

    @Override // o6.c, o6.e, o6.f, o6.d
    public String getTemplateId() {
        return this.templateId;
    }

    @Override // o6.c, o6.e, o6.f, o6.d
    public String getTemplateName() {
        return this.templateName;
    }

    @Override // o6.c, o6.e, o6.f, o6.d
    public String getTitle() {
        return this.title;
    }

    @Override // o6.c, o6.e, o6.f, o6.d
    public int getTtl() {
        return this.ttl;
    }

    public final boolean hasNotificationId() {
        return getAndroidNotificationId() != 0;
    }

    public void setActionButtons(List<? extends o6.b> list) {
        this.actionButtons = list;
    }

    public void setAdditionalData(JSONObject jSONObject) {
        this.additionalData = jSONObject;
    }

    public void setAndroidNotificationId(int i10) {
        this.androidNotificationId = i10;
    }

    public void setBackgroundImageLayout(o6.a aVar) {
        this.backgroundImageLayout = aVar;
    }

    public void setBigPicture(String str) {
        this.bigPicture = str;
    }

    public void setBody(String str) {
        this.body = str;
    }

    public void setCollapseId(String str) {
        this.collapseId = str;
    }

    @Override // o6.c, o6.e
    public void setExtender(NotificationCompat.Extender extender) {
        this.notificationExtender = extender;
    }

    public void setFromProjectNumber(String str) {
        this.fromProjectNumber = str;
    }

    public void setGroupKey(String str) {
        this.groupKey = str;
    }

    public void setGroupMessage(String str) {
        this.groupMessage = str;
    }

    public void setGroupedNotifications(List<c> list) {
        this.groupedNotifications = list;
    }

    public void setLargeIcon(String str) {
        this.largeIcon = str;
    }

    public void setLaunchURL(String str) {
        this.launchURL = str;
    }

    public void setLedColor(String str) {
        this.ledColor = str;
    }

    public void setLockScreenVisibility(int i10) {
        this.lockScreenVisibility = i10;
    }

    public final void setNotificationExtender(NotificationCompat.Extender extender) {
        this.notificationExtender = extender;
    }

    public void setNotificationId(String str) {
        this.notificationId = str;
    }

    public void setPriority(int i10) {
        this.priority = i10;
    }

    public void setRawPayload(String str) {
        s.g(str, "<set-?>");
        this.rawPayload = str;
    }

    public void setSentTime(long j10) {
        this.sentTime = j10;
    }

    public void setSmallIcon(String str) {
        this.smallIcon = str;
    }

    public void setSmallIconAccentColor(String str) {
        this.smallIconAccentColor = str;
    }

    public void setSound(String str) {
        this.sound = str;
    }

    public void setTemplateId(String str) {
        this.templateId = str;
    }

    public void setTemplateName(String str) {
        this.templateName = str;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public void setTtl(int i10) {
        this.ttl = i10;
    }

    public final JSONObject toJSONObject() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("androidNotificationId", getAndroidNotificationId());
            JSONArray jSONArray = new JSONArray();
            if (getGroupedNotifications() != null) {
                List<c> groupedNotifications = getGroupedNotifications();
                s.d(groupedNotifications);
                Iterator<c> it = groupedNotifications.iterator();
                while (it.hasNext()) {
                    jSONArray.put(it.next().toJSONObject());
                }
            }
            jSONObject.put("groupedNotifications", jSONArray);
            jSONObject.put("notificationId", getNotificationId());
            jSONObject.put("templateName", getTemplateName());
            jSONObject.put("templateId", getTemplateId());
            jSONObject.put("title", getTitle());
            jSONObject.put(TtmlNode.TAG_BODY, getBody());
            jSONObject.put("smallIcon", getSmallIcon());
            jSONObject.put("largeIcon", getLargeIcon());
            jSONObject.put("bigPicture", getBigPicture());
            jSONObject.put("smallIconAccentColor", getSmallIconAccentColor());
            jSONObject.put("launchURL", getLaunchURL());
            jSONObject.put("sound", getSound());
            jSONObject.put("ledColor", getLedColor());
            jSONObject.put("lockScreenVisibility", getLockScreenVisibility());
            jSONObject.put("groupKey", getGroupKey());
            jSONObject.put("groupMessage", getGroupMessage());
            jSONObject.put("fromProjectNumber", getFromProjectNumber());
            jSONObject.put("collapseId", getCollapseId());
            jSONObject.put("priority", getPriority());
            if (getAdditionalData() != null) {
                jSONObject.put("additionalData", getAdditionalData());
            }
            if (getActionButtons() != null) {
                JSONArray jSONArray2 = new JSONArray();
                List<o6.b> actionButtons = getActionButtons();
                s.d(actionButtons);
                for (o6.b bVar : actionButtons) {
                    s.e(bVar, "null cannot be cast to non-null type com.onesignal.notifications.internal.Notification.ActionButton");
                    jSONArray2.put(((a) bVar).toJSONObject());
                }
                jSONObject.put("actionButtons", jSONArray2);
            }
            jSONObject.put("rawPayload", getRawPayload());
            return jSONObject;
        } catch (JSONException e) {
            e.printStackTrace();
            return jSONObject;
        }
    }

    public String toString() {
        return "OSNotification{notificationExtender=" + this.notificationExtender + ", groupedNotifications=" + getGroupedNotifications() + ", androidNotificationId=" + getAndroidNotificationId() + ", notificationId='" + getNotificationId() + "', templateName='" + getTemplateName() + "', templateId='" + getTemplateId() + "', title='" + getTitle() + "', body='" + getBody() + "', additionalData=" + getAdditionalData() + ", smallIcon='" + getSmallIcon() + "', largeIcon='" + getLargeIcon() + "', bigPicture='" + getBigPicture() + "', smallIconAccentColor='" + getSmallIconAccentColor() + "', launchURL='" + getLaunchURL() + "', sound='" + getSound() + "', ledColor='" + getLedColor() + "', lockScreenVisibility=" + getLockScreenVisibility() + ", groupKey='" + getGroupKey() + "', groupMessage='" + getGroupMessage() + "', actionButtons=" + getActionButtons() + ", fromProjectNumber='" + getFromProjectNumber() + "', backgroundImageLayout=" + getBackgroundImageLayout() + ", collapseId='" + getCollapseId() + "', priority=" + getPriority() + ", rawPayload='" + getRawPayload() + "'}";
    }

    public c(List<c> list, JSONObject jsonPayload, int i10, q5.a time) {
        s.g(jsonPayload, "jsonPayload");
        s.g(time, "time");
        this.displayWaiter = new com.onesignal.common.threading.d();
        this.lockScreenVisibility = 1;
        this.rawPayload = "";
        initPayloadData(jsonPayload, time);
        setGroupedNotifications(list);
        setAndroidNotificationId(i10);
    }
}
