package s2;

import android.view.View;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class p extends AccessibilityDelegateCompat {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3235a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ q c;

    public p(q qVar, int i10, boolean z10) {
        this.c = qVar;
        this.f3235a = i10;
        this.b = z10;
    }

    @Override // androidx.core.view.AccessibilityDelegateCompat
    public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
        o oVar = this.c.d;
        int i10 = this.f3235a;
        int i11 = i10;
        for (int i12 = 0; i12 < i10; i12++) {
            if (oVar.o.getItemViewType(i12) == 2 || oVar.o.getItemViewType(i12) == 3) {
                i11--;
            }
        }
        accessibilityNodeInfoCompat.setCollectionItemInfo(AccessibilityNodeInfoCompat.CollectionItemInfoCompat.obtain(i11, 1, 1, 1, this.b, view.isSelected()));
    }
}
