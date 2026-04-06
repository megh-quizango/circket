package z2;

import android.content.res.ColorStateList;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.search.SearchBar;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class a extends AppBarLayout.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SearchBar f4074a;

    public a(SearchBar searchBar) {
        this.f4074a = searchBar;
    }

    @Override // com.google.android.material.appbar.AppBarLayout.d
    public final void a(float f) {
        SearchBar searchBar = this.f4074a;
        ColorStateList colorStateList = searchBar.o;
        if (colorStateList != null) {
            searchBar.A.r(ColorStateList.valueOf(m2.a.d(f, searchBar.m, colorStateList.getDefaultColor())));
        }
    }
}
