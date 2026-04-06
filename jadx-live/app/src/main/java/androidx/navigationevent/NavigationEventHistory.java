package androidx.navigationevent;

import androidx.compose.runtime.Immutable;
import e9.c0;
import e9.d0;
import e9.i0;
import e9.p0;
import f9.b;
import java.util.List;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
@Immutable
public final class NavigationEventHistory {
    private final int currentIndex;
    private final List<NavigationEventInfo> mergedHistory;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public NavigationEventHistory(NavigationEventInfo currentInfo) {
        this(currentInfo, null, null, 6, null);
        s.g(currentInfo, "currentInfo");
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || NavigationEventHistory.class != obj.getClass()) {
            return false;
        }
        NavigationEventHistory navigationEventHistory = (NavigationEventHistory) obj;
        return this.currentIndex == navigationEventHistory.currentIndex && s.b(this.mergedHistory, navigationEventHistory.mergedHistory);
    }

    public final int getCurrentIndex() {
        return this.currentIndex;
    }

    public final List<NavigationEventInfo> getMergedHistory() {
        return this.mergedHistory;
    }

    public int hashCode() {
        return this.mergedHistory.hashCode() + (this.currentIndex * 31);
    }

    public String toString() {
        return "NavigationEventHistory(currentIndex=" + this.currentIndex + ", mergedHistory=" + this.mergedHistory + ')';
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public NavigationEventHistory(NavigationEventInfo currentInfo, List<? extends NavigationEventInfo> backInfo) {
        this(currentInfo, backInfo, null, 4, null);
        s.g(currentInfo, "currentInfo");
        s.g(backInfo, "backInfo");
    }

    /* JADX WARN: Multi-variable type inference failed */
    private NavigationEventHistory(List<? extends NavigationEventInfo> list, int i10) {
        this.mergedHistory = list;
        this.currentIndex = i10;
        if (list.isEmpty() && i10 == -1) {
            return;
        }
        if (!list.isEmpty()) {
            int size = list.size();
            if (i10 >= 0 && i10 < size) {
                return;
            }
        }
        StringBuilder sbP = a5.a.p(i10, "Invalid 'NavigationEventHistory' state:  'currentIndex' must be within the bounds of 'mergedHistory' (or -1 if empty). Received: currentIndex = '", "', bounds = '");
        sbP.append(d0.g(list));
        sbP.append("'.");
        throw new IllegalArgumentException(sbP.toString().toString());
    }

    public NavigationEventHistory() {
        this(p0.f1915j, -1);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ NavigationEventHistory(NavigationEventInfo navigationEventInfo, List list, List list2, int i10, k kVar) {
        int i11 = i10 & 2;
        p0 p0Var = p0.f1915j;
        this(navigationEventInfo, i11 != 0 ? p0Var : list, (i10 & 4) != 0 ? p0Var : list2);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public NavigationEventHistory(NavigationEventInfo currentInfo, List<? extends NavigationEventInfo> backInfo, List<? extends NavigationEventInfo> forwardInfo) {
        s.g(currentInfo, "currentInfo");
        s.g(backInfo, "backInfo");
        s.g(forwardInfo, "forwardInfo");
        b bVarB = c0.b();
        i0.r(backInfo, bVarB);
        bVarB.add(currentInfo);
        i0.r(forwardInfo, bVarB);
        this(c0.a(bVarB), backInfo.size());
    }
}
