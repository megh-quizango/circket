package g3;

import android.text.method.PasswordTransformationMethod;
import android.view.View;
import android.widget.EditText;
import com.google.android.material.R$drawable;
import com.google.android.material.R$string;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class x extends q {
    public final int e;
    public EditText f;
    public final b4.j g;

    public x(p pVar, int i10) {
        super(pVar);
        this.e = R$drawable.design_password_eye;
        this.g = new b4.j(this, 4);
        if (i10 != 0) {
            this.e = i10;
        }
    }

    @Override // g3.q
    public final void b() {
        p();
    }

    @Override // g3.q
    public final int c() {
        return R$string.password_toggle_content_description;
    }

    @Override // g3.q
    public final int d() {
        return this.e;
    }

    @Override // g3.q
    public final View.OnClickListener f() {
        return this.g;
    }

    @Override // g3.q
    public final boolean j() {
        return true;
    }

    @Override // g3.q
    public final boolean k() {
        EditText editText = this.f;
        return !(editText != null && (editText.getTransformationMethod() instanceof PasswordTransformationMethod));
    }

    @Override // g3.q
    public final void l(EditText editText) {
        this.f = editText;
        p();
    }

    @Override // g3.q
    public final void q() {
        EditText editText = this.f;
        if (editText != null) {
            if (editText.getInputType() == 16 || editText.getInputType() == 128 || editText.getInputType() == 144 || editText.getInputType() == 224) {
                this.f.setTransformationMethod(PasswordTransformationMethod.getInstance());
            }
        }
    }

    @Override // g3.q
    public final void r() {
        EditText editText = this.f;
        if (editText != null) {
            editText.setTransformationMethod(PasswordTransformationMethod.getInstance());
        }
    }
}
