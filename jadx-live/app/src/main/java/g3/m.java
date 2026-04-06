package g3;

import android.text.Editable;
import s2.h0;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class m extends h0 {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ p f2135j;

    public m(p pVar) {
        this.f2135j = pVar;
    }

    @Override // s2.h0, android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        this.f2135j.b().a();
    }

    @Override // s2.h0, android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        this.f2135j.b().b();
    }
}
