package a8;

import e9.m0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class c {
    private final c8.b _fallbackPushSub;
    private final List<c8.e> collection;

    /* JADX WARN: Multi-variable type inference failed */
    public c(List<? extends c8.e> collection, c8.b _fallbackPushSub) {
        s.g(collection, "collection");
        s.g(_fallbackPushSub, "_fallbackPushSub");
        this.collection = collection;
        this._fallbackPushSub = _fallbackPushSub;
    }

    public final c8.a getByEmail(String email) {
        Object next;
        s.g(email, "email");
        Iterator<T> it = getEmails().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (s.b(((c8.a) next).getEmail(), email)) {
                break;
            }
        }
        return (c8.a) next;
    }

    public final c8.d getBySMS(String sms) {
        Object next;
        s.g(sms, "sms");
        Iterator<T> it = getSmss().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (s.b(((c8.d) next).getNumber(), sms)) {
                break;
            }
        }
        return (c8.d) next;
    }

    public final List<c8.e> getCollection() {
        return this.collection;
    }

    public final List<c8.a> getEmails() {
        List<c8.e> list = this.collection;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (obj instanceof c8.a) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final c8.b getPush() {
        List<c8.e> list = this.collection;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (obj instanceof c8.b) {
                arrayList.add(obj);
            }
        }
        c8.b bVar = (c8.b) m0.C(arrayList);
        return bVar == null ? this._fallbackPushSub : bVar;
    }

    public final List<c8.d> getSmss() {
        List<c8.e> list = this.collection;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (obj instanceof c8.d) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }
}
