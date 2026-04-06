package z2;

import android.view.View;
import com.google.android.material.search.SearchView;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class b implements View.OnClickListener {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f4075j;
    public final /* synthetic */ SearchView k;

    public /* synthetic */ b(SearchView searchView, int i10) {
        this.f4075j = i10;
        this.k = searchView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i10 = this.f4075j;
        SearchView searchView = this.k;
        switch (i10) {
            case 0:
                searchView.f1316t.setText("");
                searchView.j();
                break;
            case 1:
                int i11 = SearchView.N;
                searchView.l();
                break;
            default:
                int i12 = SearchView.N;
                searchView.g();
                break;
        }
    }
}
