package com.onesignal.core.internal.config;

import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.onesignal.common.modeling.i;
import kotlin.jvm.internal.s;
import kotlin.jvm.internal.t;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class c extends i {

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class a extends t implements s9.a {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // s9.a
        public final String invoke() {
            return null;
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
            return null;
        }
    }

    /* JADX INFO: renamed from: com.onesignal.core.internal.config.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class C0167c extends t implements s9.a {
        public static final C0167c INSTANCE = new C0167c();

        public C0167c() {
            super(0);
        }

        @Override // s9.a
        public final String invoke() {
            return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(i parentModel, String parentProperty) {
        super(parentModel, parentProperty);
        s.g(parentModel, "parentModel");
        s.g(parentProperty, "parentProperty");
    }

    public final String getApiKey() {
        return getOptStringProperty("apiKey", a.INSTANCE);
    }

    public final String getAppId() {
        return getOptStringProperty(RemoteConfigConstants.RequestFieldKey.APP_ID, b.INSTANCE);
    }

    public final String getProjectId() {
        return getOptStringProperty("projectId", C0167c.INSTANCE);
    }

    public final void setApiKey(String str) {
        i.setOptStringProperty$default(this, "apiKey", str, null, false, 12, null);
    }

    public final void setAppId(String str) {
        i.setOptStringProperty$default(this, RemoteConfigConstants.RequestFieldKey.APP_ID, str, null, false, 12, null);
    }

    public final void setProjectId(String str) {
        i.setOptStringProperty$default(this, "projectId", str, null, false, 12, null);
    }
}
