package o4;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewpager.widget.PagerAdapter;
import com.livecricket.matchupdate.fastcricketscore.R;
import com.livecricket.matchupdate.fastcricketscore.SplashExit.SwipeScreenActivity;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class a extends PagerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int[] f2750a;
    public final String[] b;
    public final String[] c;
    public final LayoutInflater d;

    public a(SwipeScreenActivity swipeScreenActivity, int[] iArr, String[] strArr, String[] strArr2) {
        this.f2750a = iArr;
        this.b = strArr;
        this.c = strArr2;
        this.d = (LayoutInflater) swipeScreenActivity.getSystemService("layout_inflater");
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final void destroyItem(ViewGroup viewGroup, int i10, Object obj) {
        viewGroup.removeView((LinearLayout) obj);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getCount() {
        return this.f2750a.length;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final Object instantiateItem(ViewGroup viewGroup, int i10) {
        View viewInflate = this.d.inflate(R.layout.ad_swipe_adpater, viewGroup, false);
        ((ImageView) viewInflate.findViewById(R.id.imageGuide)).setImageResource(this.f2750a[i10]);
        ((TextView) viewInflate.findViewById(R.id.textInfo)).setText(this.b[i10]);
        ((TextView) viewInflate.findViewById(R.id.textInfo1)).setText(this.c[i10]);
        Objects.requireNonNull(viewGroup);
        viewGroup.addView(viewInflate);
        return viewInflate;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final boolean isViewFromObject(View view, Object obj) {
        return view == ((LinearLayout) obj);
    }
}
