package f2;

import com.google.android.material.button.MaterialButton;
import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class c implements Comparator {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f1997j;
    public final /* synthetic */ Object k;

    public /* synthetic */ c(Object obj, int i10) {
        this.f1997j = i10;
        this.k = obj;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int i10 = this.f1997j;
        Object obj3 = this.k;
        switch (i10) {
            case 0:
                com.google.android.material.button.b bVar = (com.google.android.material.button.b) obj3;
                MaterialButton materialButton = (MaterialButton) obj;
                MaterialButton materialButton2 = (MaterialButton) obj2;
                int i11 = com.google.android.material.button.b.f1197t;
                bVar.getClass();
                int iCompareTo = Boolean.valueOf(materialButton.f1184u).compareTo(Boolean.valueOf(materialButton2.f1184u));
                if (iCompareTo != 0) {
                    return iCompareTo;
                }
                int iCompareTo2 = Boolean.valueOf(materialButton.isPressed()).compareTo(Boolean.valueOf(materialButton2.isPressed()));
                return iCompareTo2 != 0 ? iCompareTo2 : Integer.compare(bVar.indexOfChild(materialButton), bVar.indexOfChild(materialButton2));
            default:
                for (s9.c cVar : (s9.c[]) obj3) {
                    int iA = g9.a.a((Comparable) cVar.invoke(obj), (Comparable) cVar.invoke(obj2));
                    if (iA != 0) {
                        return iA;
                    }
                }
                return 0;
        }
    }
}
