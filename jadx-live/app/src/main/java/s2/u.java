package s2;

import android.view.View;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerViewAccessibilityDelegate;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class u extends RecyclerViewAccessibilityDelegate {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ o f3239a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(o oVar, RecyclerView recyclerView) {
        super(recyclerView);
        this.f3239a = oVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerViewAccessibilityDelegate, androidx.core.view.AccessibilityDelegateCompat
    public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
        o oVar = this.f3239a.o.d;
        int i10 = 0;
        for (int i11 = 0; i11 < oVar.o.f3237a.size(); i11++) {
            int itemViewType = oVar.o.getItemViewType(i11);
            if (itemViewType == 0 || itemViewType == 1) {
                i10++;
            }
        }
        accessibilityNodeInfoCompat.setCollectionInfo(AccessibilityNodeInfoCompat.CollectionInfoCompat.obtain(i10, 1, false));
    }
}
