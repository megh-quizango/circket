package androidx.compose.foundation.text.selection;

import androidx.compose.ui.semantics.SemanticsSortKt;
import java.util.Comparator;
import s9.e;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements Comparator {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f247j;
    public final /* synthetic */ e k;

    public /* synthetic */ b(e eVar, int i10) {
        this.f247j = i10;
        this.k = eVar;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f247j) {
            case 0:
                return SelectionRegistrarImpl.sort$lambda$2(this.k, obj, obj2);
            default:
                return SemanticsSortKt.sortByGeometryGroupings$lambda$3(this.k, obj, obj2);
        }
    }
}
