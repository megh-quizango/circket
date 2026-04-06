package d4;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;
import com.livecricket.matchupdate.fastcricketscore.App_Query_Data.CommonUtils.ViewPagerFragment;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class k extends FragmentPagerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f1806a;
    public final ArrayList b;

    public k(@NonNull FragmentManager fragmentManager) {
        super(fragmentManager, 1);
        this.f1806a = new ArrayList();
        this.b = new ArrayList();
    }

    public final void a(ViewPagerFragment viewPagerFragment, String str) {
        this.f1806a.add(viewPagerFragment);
        this.b.add(str);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getCount() {
        return this.f1806a.size();
    }

    @Override // androidx.fragment.app.FragmentPagerAdapter
    public final Fragment getItem(int i10) {
        return (Fragment) this.f1806a.get(i10);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getItemPosition(Object obj) {
        return -2;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final CharSequence getPageTitle(int i10) {
        return (CharSequence) this.b.get(i10);
    }
}
