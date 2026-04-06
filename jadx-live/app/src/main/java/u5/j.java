package u5;

import java.util.Collection;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public interface j {
    /* JADX INFO: renamed from: addClickListener */
    void mo7304addClickListener(c cVar);

    /* JADX INFO: renamed from: addLifecycleListener */
    void mo7305addLifecycleListener(g gVar);

    /* JADX INFO: renamed from: addTrigger */
    void mo7306addTrigger(String str, String str2);

    /* JADX INFO: renamed from: addTriggers */
    void mo7307addTriggers(Map<String, String> map);

    /* JADX INFO: renamed from: clearTriggers */
    void mo7308clearTriggers();

    boolean getPaused();

    /* JADX INFO: renamed from: removeClickListener */
    void mo7309removeClickListener(c cVar);

    /* JADX INFO: renamed from: removeLifecycleListener */
    void mo7310removeLifecycleListener(g gVar);

    /* JADX INFO: renamed from: removeTrigger */
    void mo7311removeTrigger(String str);

    /* JADX INFO: renamed from: removeTriggers */
    void mo7312removeTriggers(Collection<String> collection);

    void setPaused(boolean z10);
}
