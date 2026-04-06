package com.onesignal.inAppMessages.internal;

import java.util.Collection;
import java.util.Map;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class l implements u5.j {
    public static final a Companion = new a(null);

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.k kVar) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Exception getEXCEPTION() {
            return new Exception("Must include gradle module com.onesignal:InAppMessages in order to use this functionality!");
        }

        private a() {
        }
    }

    @Override // u5.j
    /* JADX INFO: renamed from: addTriggers, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ void mo7307addTriggers(Map map) throws Exception {
        addTriggers((Map<String, String>) map);
    }

    @Override // u5.j
    public boolean getPaused() throws Exception {
        throw Companion.getEXCEPTION();
    }

    @Override // u5.j
    /* JADX INFO: renamed from: removeTriggers, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ void mo7312removeTriggers(Collection collection) throws Exception {
        removeTriggers((Collection<String>) collection);
    }

    @Override // u5.j
    public void setPaused(boolean z10) throws Exception {
        throw Companion.getEXCEPTION();
    }

    @Override // u5.j
    /* JADX INFO: renamed from: addClickListener, reason: merged with bridge method [inline-methods] */
    public Void mo7304addClickListener(u5.c listener) throws Exception {
        s.g(listener, "listener");
        throw Companion.getEXCEPTION();
    }

    @Override // u5.j
    /* JADX INFO: renamed from: addLifecycleListener, reason: merged with bridge method [inline-methods] */
    public Void mo7305addLifecycleListener(u5.g listener) throws Exception {
        s.g(listener, "listener");
        throw Companion.getEXCEPTION();
    }

    @Override // u5.j
    /* JADX INFO: renamed from: addTrigger, reason: merged with bridge method [inline-methods] */
    public Void mo7306addTrigger(String key, String value) throws Exception {
        s.g(key, "key");
        s.g(value, "value");
        throw Companion.getEXCEPTION();
    }

    public Void addTriggers(Map<String, String> triggers) throws Exception {
        s.g(triggers, "triggers");
        throw Companion.getEXCEPTION();
    }

    @Override // u5.j
    /* JADX INFO: renamed from: clearTriggers, reason: merged with bridge method [inline-methods] */
    public Void mo7308clearTriggers() throws Exception {
        throw Companion.getEXCEPTION();
    }

    @Override // u5.j
    /* JADX INFO: renamed from: removeClickListener, reason: merged with bridge method [inline-methods] */
    public Void mo7309removeClickListener(u5.c listener) throws Exception {
        s.g(listener, "listener");
        throw Companion.getEXCEPTION();
    }

    @Override // u5.j
    /* JADX INFO: renamed from: removeLifecycleListener, reason: merged with bridge method [inline-methods] */
    public Void mo7310removeLifecycleListener(u5.g listener) throws Exception {
        s.g(listener, "listener");
        throw Companion.getEXCEPTION();
    }

    @Override // u5.j
    /* JADX INFO: renamed from: removeTrigger, reason: merged with bridge method [inline-methods] */
    public Void mo7311removeTrigger(String key) throws Exception {
        s.g(key, "key");
        throw Companion.getEXCEPTION();
    }

    public Void removeTriggers(Collection<String> keys) throws Exception {
        s.g(keys, "keys");
        throw Companion.getEXCEPTION();
    }
}
