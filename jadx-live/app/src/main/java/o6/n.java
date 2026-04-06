package o6;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public interface n {
    /* JADX INFO: renamed from: addClickListener */
    void mo7314addClickListener(h hVar);

    /* JADX INFO: renamed from: addForegroundLifecycleListener */
    void mo7315addForegroundLifecycleListener(j jVar);

    /* JADX INFO: renamed from: addPermissionObserver */
    void mo7316addPermissionObserver(o oVar);

    /* JADX INFO: renamed from: clearAllNotifications */
    void mo7317clearAllNotifications();

    /* JADX INFO: renamed from: getCanRequestPermission */
    boolean mo7318getCanRequestPermission();

    /* JADX INFO: renamed from: getPermission */
    boolean mo7319getPermission();

    /* JADX INFO: renamed from: removeClickListener */
    void mo7320removeClickListener(h hVar);

    /* JADX INFO: renamed from: removeForegroundLifecycleListener */
    void mo7321removeForegroundLifecycleListener(j jVar);

    /* JADX INFO: renamed from: removeGroupedNotifications */
    void mo7322removeGroupedNotifications(String str);

    /* JADX INFO: renamed from: removeNotification */
    void mo7323removeNotification(int i10);

    /* JADX INFO: renamed from: removePermissionObserver */
    void mo7324removePermissionObserver(o oVar);

    Object requestPermission(boolean z10, i9.e<? super Boolean> eVar);
}
