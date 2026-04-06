package a1;

import androidx.annotation.NonNull;
import j0.l;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f101a = new ArrayList();
    public final HashMap b = new HashMap();

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Class f102a;
        public final Class b;
        public final l c;

        public a(@NonNull Class<Object> cls, @NonNull Class<Object> cls2, l lVar) {
            this.f102a = cls;
            this.b = cls2;
            this.c = lVar;
        }
    }

    public final synchronized List a(String str) {
        List arrayList;
        try {
            if (!this.f101a.contains(str)) {
                this.f101a.add(str);
            }
            arrayList = (List) this.b.get(str);
            if (arrayList == null) {
                arrayList = new ArrayList();
                this.b.put(str, arrayList);
            }
        } catch (Throwable th) {
            throw th;
        }
        return arrayList;
    }

    public final synchronized ArrayList b(Class cls, Class cls2) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        ArrayList arrayList2 = this.f101a;
        int size = arrayList2.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList2.get(i10);
            i10++;
            List<a> list = (List) this.b.get((String) obj);
            if (list != null) {
                for (a aVar : list) {
                    if ((aVar.f102a.isAssignableFrom(cls) && cls2.isAssignableFrom(aVar.b)) && !arrayList.contains(aVar.b)) {
                        arrayList.add(aVar.b);
                    }
                }
            }
        }
        return arrayList;
    }
}
