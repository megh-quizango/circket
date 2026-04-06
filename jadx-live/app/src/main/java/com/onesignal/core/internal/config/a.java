package com.onesignal.core.internal.config;

import androidx.compose.material3.internal.CalendarModelKt;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.work.WorkRequest;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import okhttp3.internal.url._UrlKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class a extends com.onesignal.common.modeling.i {

    /* JADX INFO: renamed from: com.onesignal.core.internal.config.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class C0166a extends kotlin.jvm.internal.t implements s9.a {
        public static final C0166a INSTANCE = new C0166a();

        public C0166a() {
            super(0);
        }

        @Override // s9.a
        public final String invoke() {
            return "https://api.onesignal.com/";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class a0 extends kotlin.jvm.internal.t implements s9.a {
        public static final a0 INSTANCE = new a0();

        public a0() {
            super(0);
        }

        @Override // s9.a
        public final Boolean invoke() {
            return Boolean.FALSE;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class b extends kotlin.jvm.internal.t implements s9.a {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // s9.a
        public final Long invoke() {
            return Long.valueOf(CalendarModelKt.MillisecondsIn24Hours);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class c extends kotlin.jvm.internal.t implements s9.a {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // s9.a
        public final Boolean invoke() {
            return Boolean.TRUE;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class d extends kotlin.jvm.internal.t implements s9.a {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // s9.a
        public final Boolean invoke() {
            return Boolean.FALSE;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class e extends kotlin.jvm.internal.t implements s9.a {
        public static final e INSTANCE = new e();

        public e() {
            super(0);
        }

        @Override // s9.a
        public final Boolean invoke() {
            return Boolean.FALSE;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class f extends kotlin.jvm.internal.t implements s9.a {
        public f() {
            super(0);
        }

        @Override // s9.a
        public final Object invoke() {
            return new com.onesignal.core.internal.config.c(a.this, "fcmParams");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class g extends kotlin.jvm.internal.t implements s9.a {
        public static final g INSTANCE = new g();

        public g() {
            super(0);
        }

        @Override // s9.a
        public final Long invoke() {
            return Long.valueOf(WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class h extends kotlin.jvm.internal.t implements s9.a {
        public static final h INSTANCE = new h();

        public h() {
            super(0);
        }

        @Override // s9.a
        public final Boolean invoke() {
            return Boolean.FALSE;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class i extends kotlin.jvm.internal.t implements s9.a {
        public static final i INSTANCE = new i();

        public i() {
            super(0);
        }

        @Override // s9.a
        public final Long invoke() {
            return 1000L;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class j extends kotlin.jvm.internal.t implements s9.a {
        public static final j INSTANCE = new j();

        public j() {
            super(0);
        }

        @Override // s9.a
        public final Integer invoke() {
            return Integer.valueOf(ExoPlayer.DEFAULT_STUCK_PLAYING_NOT_ENDING_TIMEOUT_MS);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class k extends kotlin.jvm.internal.t implements s9.a {
        public static final k INSTANCE = new k();

        public k() {
            super(0);
        }

        @Override // s9.a
        public final Integer invoke() {
            return 60;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class l extends kotlin.jvm.internal.t implements s9.a {
        public static final l INSTANCE = new l();

        public l() {
            super(0);
        }

        @Override // s9.a
        public final Integer invoke() {
            return 120000;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class m extends kotlin.jvm.internal.t implements s9.a {
        public m() {
            super(0);
        }

        @Override // s9.a
        public final Object invoke() {
            return new com.onesignal.core.internal.config.d(a.this, "influenceParams");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class n extends kotlin.jvm.internal.t implements s9.a {
        public static final n INSTANCE = new n();

        public n() {
            super(0);
        }

        @Override // s9.a
        public final Boolean invoke() {
            return Boolean.FALSE;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class o extends kotlin.jvm.internal.t implements s9.a {
        public static final o INSTANCE = new o();

        public o() {
            super(0);
        }

        @Override // s9.a
        public final Boolean invoke() {
            return Boolean.FALSE;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class p extends kotlin.jvm.internal.t implements s9.a {
        public static final p INSTANCE = new p();

        public p() {
            super(0);
        }

        @Override // s9.a
        public final String invoke() {
            return null;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class q extends kotlin.jvm.internal.t implements s9.a {
        public static final q INSTANCE = new q();

        public q() {
            super(0);
        }

        @Override // s9.a
        public final Long invoke() {
            return 15000L;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class r extends kotlin.jvm.internal.t implements s9.a {
        public static final r INSTANCE = new r();

        public r() {
            super(0);
        }

        @Override // s9.a
        public final Long invoke() {
            return 5000L;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class s extends kotlin.jvm.internal.t implements s9.a {
        public static final s INSTANCE = new s();

        public s() {
            super(0);
        }

        @Override // s9.a
        public final Long invoke() {
            return 5000L;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class t extends kotlin.jvm.internal.t implements s9.a {
        public static final t INSTANCE = new t();

        public t() {
            super(0);
        }

        @Override // s9.a
        public final Long invoke() {
            return 60000L;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class u extends kotlin.jvm.internal.t implements s9.a {
        public static final u INSTANCE = new u();

        public u() {
            super(0);
        }

        @Override // s9.a
        public final Long invoke() {
            return 200L;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class v extends kotlin.jvm.internal.t implements s9.a {
        public static final v INSTANCE = new v();

        public v() {
            super(0);
        }

        @Override // s9.a
        public final Boolean invoke() {
            return Boolean.FALSE;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class w extends kotlin.jvm.internal.t implements s9.a {
        public static final w INSTANCE = new w();

        public w() {
            super(0);
        }

        @Override // s9.a
        public final Boolean invoke() {
            return Boolean.TRUE;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class x extends kotlin.jvm.internal.t implements s9.a {
        public static final x INSTANCE = new x();

        public x() {
            super(0);
        }

        @Override // s9.a
        public final Long invoke() {
            return Long.valueOf(WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class y extends kotlin.jvm.internal.t implements s9.a {
        public static final y INSTANCE = new y();

        public y() {
            super(0);
        }

        @Override // s9.a
        public final Boolean invoke() {
            return Boolean.FALSE;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class z extends kotlin.jvm.internal.t implements s9.a {
        public static final z INSTANCE = new z();

        public z() {
            super(0);
        }

        @Override // s9.a
        public final Boolean invoke() {
            return Boolean.FALSE;
        }
    }

    public a() {
        super(null, null, 3, null);
    }

    @Override // com.onesignal.common.modeling.i
    public com.onesignal.common.modeling.i createModelForProperty(String property, JSONObject jsonObject) {
        kotlin.jvm.internal.s.g(property, "property");
        kotlin.jvm.internal.s.g(jsonObject, "jsonObject");
        if (property.equals("influenceParams")) {
            com.onesignal.core.internal.config.d dVar = new com.onesignal.core.internal.config.d(this, "influenceParams");
            dVar.initializeFromJson(jsonObject);
            return dVar;
        }
        if (!property.equals("fcmParams")) {
            return null;
        }
        com.onesignal.core.internal.config.c cVar = new com.onesignal.core.internal.config.c(this, "influenceParams");
        cVar.initializeFromJson(jsonObject);
        return cVar;
    }

    public final String getApiUrl() {
        return getStringProperty("apiUrl", C0166a.INSTANCE);
    }

    public final String getAppId() {
        return com.onesignal.common.modeling.i.getStringProperty$default(this, RemoteConfigConstants.RequestFieldKey.APP_ID, null, 2, null);
    }

    public final long getBackgroundFetchNotificationPermissionInterval() {
        return getLongProperty("backgroundFetchNotificationPermissionInterval", b.INSTANCE);
    }

    public final boolean getClearGroupOnSummaryClick() {
        return getBooleanProperty("clearGroupOnSummaryClick", c.INSTANCE);
    }

    public final Boolean getConsentGiven() {
        return com.onesignal.common.modeling.i.getOptBooleanProperty$default(this, "consentGiven", null, 2, null);
    }

    public final Boolean getConsentRequired() {
        return com.onesignal.common.modeling.i.getOptBooleanProperty$default(this, "consentRequired", null, 2, null);
    }

    public final boolean getDisableGMSMissingPrompt() {
        return getBooleanProperty("disableGMSMissingPrompt", d.INSTANCE);
    }

    public final boolean getEnterprise() {
        return getBooleanProperty("enterprise", e.INSTANCE);
    }

    public final com.onesignal.core.internal.config.c getFcmParams() {
        Object anyProperty = getAnyProperty("fcmParams", new f());
        kotlin.jvm.internal.s.e(anyProperty, "null cannot be cast to non-null type com.onesignal.core.internal.config.FCMConfigModel");
        return (com.onesignal.core.internal.config.c) anyProperty;
    }

    public final long getFetchIAMMinInterval() {
        return getLongProperty("fetchIAMMinInterval", g.INSTANCE);
    }

    public final boolean getFirebaseAnalytics() {
        return getBooleanProperty("firebaseAnalytics", h.INSTANCE);
    }

    public final long getForegroundFetchNotificationPermissionInterval() {
        return getLongProperty("foregroundFetchNotificationPermissionInterval", i.INSTANCE);
    }

    public final String getGoogleProjectNumber() {
        return com.onesignal.common.modeling.i.getOptStringProperty$default(this, "googleProjectNumber", null, 2, null);
    }

    public final int getHttpGetTimeout() {
        return getIntProperty("httpGetTimeout", j.INSTANCE);
    }

    public final int getHttpRetryAfterParseFailFallback() {
        return getIntProperty("httpRetryAfterParseFailFallback", k.INSTANCE);
    }

    public final int getHttpTimeout() {
        return getIntProperty("httpTimeout", l.INSTANCE);
    }

    public final com.onesignal.core.internal.config.d getInfluenceParams() {
        Object anyProperty = getAnyProperty("influenceParams", new m());
        kotlin.jvm.internal.s.e(anyProperty, "null cannot be cast to non-null type com.onesignal.core.internal.config.InfluenceConfigModel");
        return (com.onesignal.core.internal.config.d) anyProperty;
    }

    public final boolean getLocationShared() {
        return getBooleanProperty("locationShared", o.INSTANCE);
    }

    public final JSONArray getNotificationChannels() {
        String optStringProperty = getOptStringProperty("notificationChannels", p.INSTANCE);
        if (optStringProperty == null) {
            optStringProperty = _UrlKt.PATH_SEGMENT_ENCODE_SET_URI;
        }
        return new JSONArray(optStringProperty);
    }

    public final long getOpRepoDefaultFailRetryBackoff() {
        return getLongProperty("opRepoDefaultFailRetryBackoff", q.INSTANCE);
    }

    public final long getOpRepoExecutionInterval() {
        return getLongProperty("opRepoExecutionInterval", r.INSTANCE);
    }

    public final long getOpRepoPostCreateDelay() {
        return getLongProperty("opRepoPostCreateDelay", s.INSTANCE);
    }

    public final long getOpRepoPostCreateRetryUpTo() {
        return getLongProperty("opRepoPostCreateRetryUpTo", t.INSTANCE);
    }

    public final long getOpRepoPostWakeDelay() {
        return getLongProperty("opRepoPostWakeDelay", u.INSTANCE);
    }

    public final String getPushSubscriptionId() {
        return com.onesignal.common.modeling.i.getOptStringProperty$default(this, "pushSubscriptionId", null, 2, null);
    }

    public final boolean getReceiveReceiptEnabled() {
        return getBooleanProperty("receiveReceiptEnabled", v.INSTANCE);
    }

    public final boolean getRestoreTTLFilter() {
        return getBooleanProperty("restoreTTLFilter", w.INSTANCE);
    }

    public final long getSessionFocusTimeout() {
        return getLongProperty("sessionFocusTimeout", x.INSTANCE);
    }

    public final boolean getUnsubscribeWhenNotificationsDisabled() {
        return getBooleanProperty("unsubscribeWhenNotificationsDisabled", y.INSTANCE);
    }

    public final boolean getUseIdentityVerification() {
        return getBooleanProperty("useIdentityVerification", z.INSTANCE);
    }

    public final boolean getUserRejectedGMSUpdate() {
        return getBooleanProperty("userRejectedGMSUpdate", a0.INSTANCE);
    }

    public final boolean isInitializedWithRemote() {
        return getBooleanProperty("isInitializedWithRemote", n.INSTANCE);
    }

    public final void setApiUrl(String value) {
        kotlin.jvm.internal.s.g(value, "value");
        com.onesignal.common.modeling.i.setStringProperty$default(this, "apiUrl", value, null, false, 12, null);
    }

    public final void setAppId(String value) {
        kotlin.jvm.internal.s.g(value, "value");
        com.onesignal.common.modeling.i.setStringProperty$default(this, RemoteConfigConstants.RequestFieldKey.APP_ID, value, null, false, 12, null);
    }

    public final void setBackgroundFetchNotificationPermissionInterval(long j10) {
        com.onesignal.common.modeling.i.setLongProperty$default(this, "backgroundFetchNotificationPermissionInterval", j10, null, false, 12, null);
    }

    public final void setClearGroupOnSummaryClick(boolean z10) {
        com.onesignal.common.modeling.i.setBooleanProperty$default(this, "clearGroupOnSummaryClick", z10, null, false, 12, null);
    }

    public final void setConsentGiven(Boolean bool) {
        com.onesignal.common.modeling.i.setOptBooleanProperty$default(this, "consentGiven", bool, null, false, 12, null);
    }

    public final void setConsentRequired(Boolean bool) {
        com.onesignal.common.modeling.i.setOptBooleanProperty$default(this, "consentRequired", bool, null, false, 12, null);
    }

    public final void setDisableGMSMissingPrompt(boolean z10) {
        com.onesignal.common.modeling.i.setBooleanProperty$default(this, "disableGMSMissingPrompt", z10, null, false, 12, null);
    }

    public final void setEnterprise(boolean z10) {
        com.onesignal.common.modeling.i.setBooleanProperty$default(this, "enterprise", z10, null, false, 12, null);
    }

    public final void setFetchIAMMinInterval(long j10) {
        com.onesignal.common.modeling.i.setLongProperty$default(this, "fetchIAMMinInterval", j10, null, false, 12, null);
    }

    public final void setFirebaseAnalytics(boolean z10) {
        com.onesignal.common.modeling.i.setBooleanProperty$default(this, "firebaseAnalytics", z10, null, false, 12, null);
    }

    public final void setForegroundFetchNotificationPermissionInterval(long j10) {
        com.onesignal.common.modeling.i.setLongProperty$default(this, "foregroundFetchNotificationPermissionInterval", j10, null, false, 12, null);
    }

    public final void setGoogleProjectNumber(String str) {
        com.onesignal.common.modeling.i.setOptStringProperty$default(this, "googleProjectNumber", str, null, false, 12, null);
    }

    public final void setHttpGetTimeout(int i10) {
        com.onesignal.common.modeling.i.setIntProperty$default(this, "httpGetTimeout", i10, null, false, 12, null);
    }

    public final void setHttpRetryAfterParseFailFallback(int i10) {
        com.onesignal.common.modeling.i.setIntProperty$default(this, "httpRetryAfterParseFailFallback", i10, null, false, 12, null);
    }

    public final void setHttpTimeout(int i10) {
        com.onesignal.common.modeling.i.setIntProperty$default(this, "httpTimeout", i10, null, false, 12, null);
    }

    public final void setInitializedWithRemote(boolean z10) {
        com.onesignal.common.modeling.i.setBooleanProperty$default(this, "isInitializedWithRemote", z10, null, false, 12, null);
    }

    public final void setLocationShared(boolean z10) {
        com.onesignal.common.modeling.i.setBooleanProperty$default(this, "locationShared", z10, null, false, 12, null);
    }

    public final void setNotificationChannels(JSONArray jSONArray) {
        com.onesignal.common.modeling.i.setOptStringProperty$default(this, "notificationChannels", jSONArray != null ? jSONArray.toString() : null, null, false, 12, null);
    }

    public final void setOpRepoDefaultFailRetryBackoff(long j10) {
        com.onesignal.common.modeling.i.setLongProperty$default(this, "opRepoDefaultFailRetryBackoff", j10, null, false, 12, null);
    }

    public final void setOpRepoExecutionInterval(long j10) {
        com.onesignal.common.modeling.i.setLongProperty$default(this, "opRepoExecutionInterval", j10, null, false, 12, null);
    }

    public final void setOpRepoPostCreateDelay(long j10) {
        com.onesignal.common.modeling.i.setLongProperty$default(this, "opRepoPostCreateDelay", j10, null, false, 12, null);
    }

    public final void setOpRepoPostCreateRetryUpTo(long j10) {
        com.onesignal.common.modeling.i.setLongProperty$default(this, "opRepoPostCreateRetryUpTo", j10, null, false, 12, null);
    }

    public final void setOpRepoPostWakeDelay(long j10) {
        com.onesignal.common.modeling.i.setLongProperty$default(this, "opRepoPostWakeDelay", j10, null, false, 12, null);
    }

    public final void setPushSubscriptionId(String str) {
        com.onesignal.common.modeling.i.setOptStringProperty$default(this, "pushSubscriptionId", str, null, false, 12, null);
    }

    public final void setReceiveReceiptEnabled(boolean z10) {
        com.onesignal.common.modeling.i.setBooleanProperty$default(this, "receiveReceiptEnabled", z10, null, false, 12, null);
    }

    public final void setRestoreTTLFilter(boolean z10) {
        com.onesignal.common.modeling.i.setBooleanProperty$default(this, "restoreTTLFilter", z10, null, false, 12, null);
    }

    public final void setSessionFocusTimeout(long j10) {
        com.onesignal.common.modeling.i.setLongProperty$default(this, "sessionFocusTimeout", j10, null, false, 12, null);
    }

    public final void setUnsubscribeWhenNotificationsDisabled(boolean z10) {
        com.onesignal.common.modeling.i.setBooleanProperty$default(this, "unsubscribeWhenNotificationsDisabled", z10, null, false, 12, null);
    }

    public final void setUseIdentityVerification(boolean z10) {
        com.onesignal.common.modeling.i.setBooleanProperty$default(this, "useIdentityVerification", z10, null, false, 12, null);
    }

    public final void setUserRejectedGMSUpdate(boolean z10) {
        com.onesignal.common.modeling.i.setBooleanProperty$default(this, "userRejectedGMSUpdate", z10, null, false, 12, null);
    }
}
