package com.google.android.material.timepicker;

import android.text.Editable;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class o implements TextView.OnEditorActionListener, View.OnKeyListener {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ChipTextInputComboView f1456j;
    public final ChipTextInputComboView k;
    public final k l;
    public boolean m = false;

    public o(ChipTextInputComboView chipTextInputComboView, ChipTextInputComboView chipTextInputComboView2, k kVar) {
        this.f1456j = chipTextInputComboView;
        this.k = chipTextInputComboView2;
        this.l = kVar;
    }

    public final void a(int i10) {
        this.k.setChecked(i10 == 12);
        this.f1456j.setChecked(i10 == 10);
        this.l.o = i10;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public final boolean onEditorAction(TextView textView, int i10, KeyEvent keyEvent) {
        boolean z10 = i10 == 5;
        if (z10) {
            a(12);
        }
        return z10;
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i10, KeyEvent keyEvent) {
        if (this.m) {
            return false;
        }
        boolean z10 = true;
        this.m = true;
        EditText editText = (EditText) view;
        if (this.l.o != 12) {
            Editable text = editText.getText();
            if (text == null) {
                z10 = false;
            } else if (i10 >= 7 && i10 <= 16 && keyEvent.getAction() == 1 && editText.getSelectionStart() == 2 && text.length() == 2) {
                a(12);
            } else {
                if (i10 >= 7 && i10 <= 16 && editText.getSelectionStart() == 0 && editText.length() == 2) {
                    editText.getText().clear();
                }
                z10 = false;
            }
        } else if (i10 == 67 && keyEvent.getAction() == 0 && TextUtils.isEmpty(editText.getText())) {
            a(10);
        } else {
            if (i10 >= 7 && i10 <= 16 && editText.getSelectionStart() == 0 && editText.length() == 2) {
                editText.getText().clear();
            }
            z10 = false;
        }
        this.m = false;
        return z10;
    }
}
