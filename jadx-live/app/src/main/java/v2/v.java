package v2;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Color;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.view.Display;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import com.google.android.material.internal.NavigationMenuView;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class v implements ViewTreeObserver.OnGlobalLayoutListener {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ y f3882j;

    public v(y yVar) {
        this.f3882j = yVar;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        Activity activity;
        Rect rect;
        y yVar = this.f3882j;
        int[] iArr = yVar.f3887u;
        yVar.getLocationOnScreen(iArr);
        boolean z10 = true;
        boolean z11 = iArr[1] == 0;
        s2.o oVar = yVar.f3884r;
        if (oVar.H != z11) {
            oVar.H = z11;
            int i10 = (oVar.k.getChildCount() <= 0 && oVar.H) ? oVar.J : 0;
            NavigationMenuView navigationMenuView = oVar.f3223j;
            navigationMenuView.setPadding(0, i10, 0, navigationMenuView.getPaddingBottom());
        }
        yVar.setDrawTopInsetForeground(z11 && yVar.f3890x);
        boolean z12 = yVar.getLayoutDirection() == 1;
        int i11 = iArr[0];
        yVar.setDrawLeftInsetForeground((i11 == 0 || yVar.getWidth() + i11 == 0) && (!z12 ? !yVar.f3892z : !yVar.A));
        Context context = yVar.getContext();
        while (true) {
            if (!(context instanceof ContextWrapper)) {
                activity = null;
                break;
            } else {
                if (context instanceof Activity) {
                    activity = (Activity) context;
                    break;
                }
                context = ((ContextWrapper) context).getBaseContext();
            }
        }
        if (activity != null) {
            WindowManager windowManager = (WindowManager) activity.getSystemService("window");
            if (Build.VERSION.SDK_INT >= 30) {
                rect = windowManager.getCurrentWindowMetrics().getBounds();
            } else {
                Display defaultDisplay = windowManager.getDefaultDisplay();
                Point point = new Point();
                defaultDisplay.getRealSize(point);
                rect = new Rect();
                rect.right = point.x;
                rect.bottom = point.y;
            }
            yVar.setDrawBottomInsetForeground((rect.height() - yVar.getHeight() == iArr[1]) && (Color.alpha(activity.getWindow().getNavigationBarColor()) != 0) && yVar.f3891y);
            if ((rect.width() != iArr[0] && rect.width() - yVar.getWidth() != iArr[0]) || (!z12 ? !yVar.A : !yVar.f3892z)) {
                z10 = false;
            }
            yVar.setDrawRightInsetForeground(z10);
        }
    }
}
