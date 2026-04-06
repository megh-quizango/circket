package com.onesignal.common.modeling;

import java.util.Collection;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public interface c extends com.onesignal.common.events.d {
    void add(int i10, i iVar, String str);

    void add(i iVar, String str);

    void clear(String str);

    i create(JSONObject jSONObject);

    i get(String str);

    @Override // com.onesignal.common.events.d
    /* synthetic */ boolean getHasSubscribers();

    Collection<i> list();

    void remove(String str, String str2);

    void replaceAll(List<i> list, String str);

    @Override // com.onesignal.common.events.d
    /* synthetic */ void subscribe(Object obj);

    @Override // com.onesignal.common.events.d
    /* synthetic */ void unsubscribe(Object obj);
}
