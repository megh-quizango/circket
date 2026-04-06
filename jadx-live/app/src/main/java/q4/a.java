package q4;

import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewpager.widget.ViewPager;
import com.google.android.material.tabs.TabLayout;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class a implements ViewBinding {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f2929j;
    public final RelativeLayout k;
    public final ImageView l;
    public final TabLayout m;
    public final ViewPager n;

    public /* synthetic */ a(RelativeLayout relativeLayout, ImageView imageView, TabLayout tabLayout, ViewPager viewPager, int i10) {
        this.f2929j = i10;
        this.k = relativeLayout;
        this.l = imageView;
        this.m = tabLayout;
        this.n = viewPager;
    }

    @Override // androidx.viewbinding.ViewBinding
    public final View getRoot() {
        switch (this.f2929j) {
        }
        return this.k;
    }
}
