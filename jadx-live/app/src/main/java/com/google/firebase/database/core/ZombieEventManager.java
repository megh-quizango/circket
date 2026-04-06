package com.google.firebase.database.core;

import com.google.firebase.database.annotations.NotNull;
import com.google.firebase.database.core.utilities.Utilities;
import com.google.firebase.database.core.view.QuerySpec;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class ZombieEventManager implements EventRegistrationZombieListener {
    private static ZombieEventManager defaultInstance = new ZombieEventManager();
    final HashMap<EventRegistration, List<EventRegistration>> globalEventRegistrations = new HashMap<>();

    private ZombieEventManager() {
    }

    @NotNull
    public static ZombieEventManager getInstance() {
        return defaultInstance;
    }

    private void unRecordEventRegistration(EventRegistration eventRegistration) {
        EventRegistration eventRegistrationClone;
        List<EventRegistration> list;
        synchronized (this.globalEventRegistrations) {
            try {
                List<EventRegistration> list2 = this.globalEventRegistrations.get(eventRegistration);
                boolean z10 = true;
                int i10 = 0;
                int i11 = 0;
                if (list2 != null) {
                    while (true) {
                        if (i11 >= list2.size()) {
                            i11 = 0;
                            break;
                        } else {
                            if (list2.get(i11) == eventRegistration) {
                                list2.remove(i11);
                                i11 = 1;
                                break;
                            }
                            i11++;
                        }
                    }
                    if (list2.isEmpty()) {
                        this.globalEventRegistrations.remove(eventRegistration);
                    }
                }
                if (i11 == 0 && eventRegistration.isUserInitiated()) {
                    z10 = false;
                }
                Utilities.hardAssert(z10);
                if (!eventRegistration.getQuerySpec().isDefault() && (list = this.globalEventRegistrations.get((eventRegistrationClone = eventRegistration.clone(QuerySpec.defaultQueryAtPath(eventRegistration.getQuerySpec().getPath()))))) != null) {
                    while (true) {
                        if (i10 >= list.size()) {
                            break;
                        }
                        if (list.get(i10) == eventRegistration) {
                            list.remove(i10);
                            break;
                        }
                        i10++;
                    }
                    if (list.isEmpty()) {
                        this.globalEventRegistrations.remove(eventRegistrationClone);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.firebase.database.core.EventRegistrationZombieListener
    public void onZombied(EventRegistration eventRegistration) {
        unRecordEventRegistration(eventRegistration);
    }

    public void recordEventRegistration(EventRegistration eventRegistration) {
        synchronized (this.globalEventRegistrations) {
            try {
                List<EventRegistration> arrayList = this.globalEventRegistrations.get(eventRegistration);
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                    this.globalEventRegistrations.put(eventRegistration, arrayList);
                }
                arrayList.add(eventRegistration);
                if (!eventRegistration.getQuerySpec().isDefault()) {
                    EventRegistration eventRegistrationClone = eventRegistration.clone(QuerySpec.defaultQueryAtPath(eventRegistration.getQuerySpec().getPath()));
                    List<EventRegistration> arrayList2 = this.globalEventRegistrations.get(eventRegistrationClone);
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList<>();
                        this.globalEventRegistrations.put(eventRegistrationClone, arrayList2);
                    }
                    arrayList2.add(eventRegistration);
                }
                eventRegistration.setIsUserInitiated(true);
                eventRegistration.setOnZombied(this);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void zombifyForRemove(EventRegistration eventRegistration) {
        synchronized (this.globalEventRegistrations) {
            try {
                List<EventRegistration> list = this.globalEventRegistrations.get(eventRegistration);
                if (list != null && !list.isEmpty()) {
                    if (eventRegistration.getQuerySpec().isDefault()) {
                        HashSet hashSet = new HashSet();
                        for (int size = list.size() - 1; size >= 0; size--) {
                            EventRegistration eventRegistration2 = list.get(size);
                            if (!hashSet.contains(eventRegistration2.getQuerySpec())) {
                                hashSet.add(eventRegistration2.getQuerySpec());
                                eventRegistration2.zombify();
                            }
                        }
                    } else {
                        list.get(0).zombify();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
