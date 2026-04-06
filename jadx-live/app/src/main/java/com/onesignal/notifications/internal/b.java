package com.onesignal.notifications.internal;

import kotlin.jvm.internal.k;
import kotlin.jvm.internal.s;
import o6.j;
import o6.n;
import o6.o;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class b implements n {
    public static final a Companion = new a(null);

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Exception getEXCEPTION() {
            return new Exception("Must include gradle module com.onesignal:Notification in order to use this functionality!");
        }

        private a() {
        }
    }

    @Override // o6.n
    /* JADX INFO: renamed from: getCanRequestPermission, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ boolean mo7318getCanRequestPermission() {
        return ((Boolean) getCanRequestPermission()).booleanValue();
    }

    @Override // o6.n
    /* JADX INFO: renamed from: getPermission, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ boolean mo7319getPermission() {
        return ((Boolean) getPermission()).booleanValue();
    }

    @Override // o6.n
    public Object requestPermission(boolean z10, i9.e<?> eVar) throws Exception {
        throw Companion.getEXCEPTION();
    }

    @Override // o6.n
    /* JADX INFO: renamed from: addClickListener, reason: merged with bridge method [inline-methods] */
    public Void mo7314addClickListener(o6.h listener) throws Exception {
        s.g(listener, "listener");
        throw Companion.getEXCEPTION();
    }

    @Override // o6.n
    /* JADX INFO: renamed from: addForegroundLifecycleListener, reason: merged with bridge method [inline-methods] */
    public Void mo7315addForegroundLifecycleListener(j listener) throws Exception {
        s.g(listener, "listener");
        throw Companion.getEXCEPTION();
    }

    @Override // o6.n
    /* JADX INFO: renamed from: addPermissionObserver, reason: merged with bridge method [inline-methods] */
    public Void mo7316addPermissionObserver(o observer) throws Exception {
        s.g(observer, "observer");
        throw Companion.getEXCEPTION();
    }

    @Override // o6.n
    /* JADX INFO: renamed from: clearAllNotifications, reason: merged with bridge method [inline-methods] */
    public Void mo7317clearAllNotifications() throws Exception {
        throw Companion.getEXCEPTION();
    }

    public Void getCanRequestPermission() throws Exception {
        throw Companion.getEXCEPTION();
    }

    public Void getPermission() throws Exception {
        throw Companion.getEXCEPTION();
    }

    @Override // o6.n
    /* JADX INFO: renamed from: removeClickListener, reason: merged with bridge method [inline-methods] */
    public Void mo7320removeClickListener(o6.h listener) throws Exception {
        s.g(listener, "listener");
        throw Companion.getEXCEPTION();
    }

    @Override // o6.n
    /* JADX INFO: renamed from: removeForegroundLifecycleListener, reason: merged with bridge method [inline-methods] */
    public Void mo7321removeForegroundLifecycleListener(j listener) throws Exception {
        s.g(listener, "listener");
        throw Companion.getEXCEPTION();
    }

    @Override // o6.n
    /* JADX INFO: renamed from: removeGroupedNotifications, reason: merged with bridge method [inline-methods] */
    public Void mo7322removeGroupedNotifications(String group) throws Exception {
        s.g(group, "group");
        throw Companion.getEXCEPTION();
    }

    @Override // o6.n
    /* JADX INFO: renamed from: removeNotification, reason: merged with bridge method [inline-methods] */
    public Void mo7323removeNotification(int i10) throws Exception {
        throw Companion.getEXCEPTION();
    }

    @Override // o6.n
    /* JADX INFO: renamed from: removePermissionObserver, reason: merged with bridge method [inline-methods] */
    public Void mo7324removePermissionObserver(o observer) throws Exception {
        s.g(observer, "observer");
        throw Companion.getEXCEPTION();
    }
}
