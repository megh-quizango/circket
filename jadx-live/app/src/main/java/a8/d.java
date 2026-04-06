package a8;

import androidx.core.app.NotificationCompat;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.onesignal.common.modeling.i;
import kotlin.jvm.internal.s;
import kotlin.jvm.internal.t;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class d extends i {

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class a extends t implements s9.a {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // s9.a
        public final String invoke() {
            return "";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class b extends t implements s9.a {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // s9.a
        public final String invoke() {
            return "";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class c extends t implements s9.a {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // s9.a
        public final String invoke() {
            return "";
        }
    }

    /* JADX INFO: renamed from: a8.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class C0000d extends t implements s9.a {
        public static final C0000d INSTANCE = new C0000d();

        public C0000d() {
            super(0);
        }

        @Override // s9.a
        public final String invoke() {
            return "";
        }
    }

    public d() {
        super(null, null, 3, null);
    }

    public final String getAddress() {
        return i.getStringProperty$default(this, "address", null, 2, null);
    }

    public final String getAppVersion() {
        return getStringProperty(RemoteConfigConstants.RequestFieldKey.APP_VERSION, a.INSTANCE);
    }

    public final String getCarrier() {
        return getStringProperty("carrier", b.INSTANCE);
    }

    public final String getDeviceOS() {
        return getStringProperty("deviceOS", c.INSTANCE);
    }

    public final boolean getOptedIn() {
        return i.getBooleanProperty$default(this, "optedIn", null, 2, null);
    }

    public final String getSdk() {
        return getStringProperty("sdk", C0000d.INSTANCE);
    }

    public final f getStatus() {
        if (!hasProperty(NotificationCompat.CATEGORY_STATUS)) {
            f fVar = f.SUBSCRIBED;
            setOptAnyProperty(NotificationCompat.CATEGORY_STATUS, fVar != null ? fVar.toString() : null, "NORMAL", false);
        }
        Object optAnyProperty$default = i.getOptAnyProperty$default(this, NotificationCompat.CATEGORY_STATUS, null, 2, null);
        Enum enumValueOf = optAnyProperty$default != null ? optAnyProperty$default instanceof f ? (Enum) optAnyProperty$default : optAnyProperty$default instanceof String ? f.valueOf((String) optAnyProperty$default) : (f) optAnyProperty$default : null;
        if (enumValueOf != null) {
            return (f) enumValueOf;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.onesignal.user.internal.subscriptions.SubscriptionStatus");
    }

    public final g getType() {
        Object optAnyProperty$default = i.getOptAnyProperty$default(this, "type", null, 2, null);
        Enum enumValueOf = optAnyProperty$default != null ? optAnyProperty$default instanceof g ? (Enum) optAnyProperty$default : optAnyProperty$default instanceof String ? g.valueOf((String) optAnyProperty$default) : (g) optAnyProperty$default : null;
        if (enumValueOf != null) {
            return (g) enumValueOf;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.onesignal.user.internal.subscriptions.SubscriptionType");
    }

    public final void setAddress(String value) {
        s.g(value, "value");
        i.setStringProperty$default(this, "address", value, null, false, 12, null);
    }

    public final void setAppVersion(String value) {
        s.g(value, "value");
        i.setStringProperty$default(this, RemoteConfigConstants.RequestFieldKey.APP_VERSION, value, null, false, 12, null);
    }

    public final void setCarrier(String value) {
        s.g(value, "value");
        i.setStringProperty$default(this, "carrier", value, null, false, 12, null);
    }

    public final void setDeviceOS(String value) {
        s.g(value, "value");
        i.setStringProperty$default(this, "deviceOS", value, null, false, 12, null);
    }

    public final void setOptedIn(boolean z10) {
        i.setBooleanProperty$default(this, "optedIn", z10, null, false, 12, null);
    }

    public final void setSdk(String value) {
        s.g(value, "value");
        i.setStringProperty$default(this, "sdk", value, null, false, 12, null);
    }

    public final void setStatus(f value) {
        s.g(value, "value");
        setOptAnyProperty(NotificationCompat.CATEGORY_STATUS, value.toString(), "NORMAL", false);
    }

    public final void setType(g value) {
        s.g(value, "value");
        setOptAnyProperty("type", value.toString(), "NORMAL", false);
    }
}
