package c2;

import android.view.View;
import android.view.inputmethod.InputMethodManager;
import androidx.core.content.ContextCompat;
import com.google.android.material.bottomappbar.BottomAppBar;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f954j;
    public final /* synthetic */ View k;

    public /* synthetic */ a(View view, int i10) {
        this.f954j = i10;
        this.k = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i10 = this.f954j;
        View view = this.k;
        switch (i10) {
            case 0:
                int i11 = BottomAppBar.G;
                view.requestLayout();
                break;
            default:
                ((InputMethodManager) ContextCompat.getSystemService(view.getContext(), InputMethodManager.class)).showSoftInput(view, 1);
                break;
        }
    }
}
