package q4;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewpager.widget.ViewPager;
import com.google.android.material.tabs.TabLayout;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class c implements ViewBinding {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f2941j = 1;
    public final LinearLayout k;
    public final View l;
    public final View m;
    public final View n;
    public final TextView o;
    public final View p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final View f2942q;

    public c(LinearLayout linearLayout, AppCompatTextView appCompatTextView, AppCompatTextView appCompatTextView2, AppCompatTextView appCompatTextView3, AppCompatTextView appCompatTextView4, AppCompatTextView appCompatTextView5, AppCompatTextView appCompatTextView6) {
        this.k = linearLayout;
        this.l = appCompatTextView;
        this.m = appCompatTextView2;
        this.n = appCompatTextView3;
        this.o = appCompatTextView4;
        this.p = appCompatTextView5;
        this.f2942q = appCompatTextView6;
    }

    @Override // androidx.viewbinding.ViewBinding
    public final View getRoot() {
        switch (this.f2941j) {
            case 0:
                return (RelativeLayout) this.l;
            default:
                return this.k;
        }
    }

    public c(RelativeLayout relativeLayout, LinearLayout linearLayout, LinearLayout linearLayout2, LinearLayout linearLayout3, TextView textView, TabLayout tabLayout, ViewPager viewPager) {
        this.l = relativeLayout;
        this.k = linearLayout;
        this.m = linearLayout2;
        this.n = linearLayout3;
        this.o = textView;
        this.p = tabLayout;
        this.f2942q = viewPager;
    }
}
