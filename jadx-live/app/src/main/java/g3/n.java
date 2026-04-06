package g3;

import android.widget.EditText;
import com.google.android.material.textfield.TextInputLayout;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p f2136a;

    public n(p pVar) {
        this.f2136a = pVar;
    }

    public final void a(TextInputLayout textInputLayout) {
        p pVar = this.f2136a;
        m mVar = pVar.E;
        if (pVar.B == textInputLayout.getEditText()) {
            return;
        }
        EditText editText = pVar.B;
        if (editText != null) {
            editText.removeTextChangedListener(mVar);
            if (pVar.B.getOnFocusChangeListener() == pVar.b().e()) {
                pVar.B.setOnFocusChangeListener(null);
            }
        }
        EditText editText2 = textInputLayout.getEditText();
        pVar.B = editText2;
        if (editText2 != null) {
            editText2.addTextChangedListener(mVar);
        }
        pVar.b().l(pVar.B);
        pVar.j(pVar.b());
    }
}
