package z2;

import android.text.Editable;
import android.text.TextWatcher;
import com.google.android.material.search.SearchView;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class g implements TextWatcher {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ SearchView f4079j;

    public g(SearchView searchView) {
        this.f4079j = searchView;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        this.f4079j.f1317u.setVisibility(charSequence.length() > 0 ? 0 : 8);
    }
}
