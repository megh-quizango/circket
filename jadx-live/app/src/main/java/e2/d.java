package e2;

import android.view.View;
import androidx.core.view.accessibility.AccessibilityViewCommand;
import com.google.android.material.bottomsheet.BottomSheetBehavior;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class d implements AccessibilityViewCommand {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f1886j;
    public final /* synthetic */ BottomSheetBehavior k;

    public d(BottomSheetBehavior bottomSheetBehavior, int i10) {
        this.k = bottomSheetBehavior;
        this.f1886j = i10;
    }

    @Override // androidx.core.view.accessibility.AccessibilityViewCommand
    public final boolean perform(View view, AccessibilityViewCommand.CommandArguments commandArguments) {
        this.k.q(this.f1886j);
        return true;
    }
}
