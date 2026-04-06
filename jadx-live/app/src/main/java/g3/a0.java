package g3;

import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;
import com.google.android.material.textfield.TextInputLayout;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class a0 implements TextWatcher {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f2121j;
    public final /* synthetic */ EditText k;
    public final /* synthetic */ TextInputLayout l;

    public a0(TextInputLayout textInputLayout, EditText editText) {
        this.l = textInputLayout;
        this.k = editText;
        this.f2121j = editText.getLineCount();
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        TextInputLayout textInputLayout = this.l;
        textInputLayout.w(!textInputLayout.K0, false);
        if (textInputLayout.f1396u) {
            textInputLayout.p(editable);
        }
        if (textInputLayout.C) {
            textInputLayout.x(editable);
        }
        EditText editText = this.k;
        int lineCount = editText.getLineCount();
        int i10 = this.f2121j;
        if (lineCount != i10) {
            if (lineCount < i10) {
                int minimumHeight = editText.getMinimumHeight();
                int i11 = textInputLayout.D0;
                if (minimumHeight != i11) {
                    editText.setMinimumHeight(i11);
                }
            }
            this.f2121j = lineCount;
        }
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
    }
}
