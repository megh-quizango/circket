package o6;

import androidx.core.app.NotificationCompat;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public interface c extends e, d {
    /* synthetic */ void display();

    @Override // o6.e, o6.f, o6.d
    /* synthetic */ List getActionButtons();

    @Override // o6.e, o6.f, o6.d
    /* synthetic */ JSONObject getAdditionalData();

    @Override // o6.e, o6.f, o6.d
    /* synthetic */ int getAndroidNotificationId();

    @Override // o6.e, o6.f, o6.d
    /* synthetic */ a getBackgroundImageLayout();

    @Override // o6.e, o6.f, o6.d
    /* synthetic */ String getBigPicture();

    @Override // o6.e, o6.f, o6.d
    /* synthetic */ String getBody();

    @Override // o6.e, o6.f, o6.d
    /* synthetic */ String getCollapseId();

    @Override // o6.e, o6.f, o6.d
    /* synthetic */ String getFromProjectNumber();

    @Override // o6.e, o6.f, o6.d
    /* synthetic */ String getGroupKey();

    @Override // o6.e, o6.f, o6.d
    /* synthetic */ String getGroupMessage();

    @Override // o6.e, o6.f, o6.d
    /* synthetic */ List getGroupedNotifications();

    @Override // o6.e, o6.f, o6.d
    /* synthetic */ String getLargeIcon();

    @Override // o6.e, o6.f, o6.d
    /* synthetic */ String getLaunchURL();

    @Override // o6.e, o6.f, o6.d
    /* synthetic */ String getLedColor();

    @Override // o6.e, o6.f, o6.d
    /* synthetic */ int getLockScreenVisibility();

    @Override // o6.e, o6.f, o6.d
    /* synthetic */ String getNotificationId();

    @Override // o6.e, o6.f, o6.d
    /* synthetic */ int getPriority();

    @Override // o6.e, o6.f, o6.d
    /* synthetic */ String getRawPayload();

    @Override // o6.e, o6.f, o6.d
    /* synthetic */ long getSentTime();

    @Override // o6.e, o6.f, o6.d
    /* synthetic */ String getSmallIcon();

    @Override // o6.e, o6.f, o6.d
    /* synthetic */ String getSmallIconAccentColor();

    @Override // o6.e, o6.f, o6.d
    /* synthetic */ String getSound();

    @Override // o6.e, o6.f, o6.d
    /* synthetic */ String getTemplateId();

    @Override // o6.e, o6.f, o6.d
    /* synthetic */ String getTemplateName();

    @Override // o6.e, o6.f, o6.d
    /* synthetic */ String getTitle();

    @Override // o6.e, o6.f, o6.d
    /* synthetic */ int getTtl();

    @Override // o6.e
    /* synthetic */ void setExtender(NotificationCompat.Extender extender);
}
