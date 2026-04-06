package com.google.android.material.timepicker;

import android.content.res.Resources;
import android.text.InputFilter;
import android.text.TextUtils;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewCompat;
import com.google.android.material.R$id;
import com.google.android.material.R$string;
import com.google.android.material.button.MaterialButtonToggleGroup;
import com.google.android.material.textfield.TextInputLayout;
import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class s implements n {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final LinearLayout f1459j;
    public final k k;
    public final p l;
    public final p m;
    public final ChipTextInputComboView n;
    public final ChipTextInputComboView o;
    public final EditText p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final EditText f1460q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final MaterialButtonToggleGroup f1461r;

    public s(LinearLayout linearLayout, k kVar) {
        p pVar = new p(this, 0);
        this.l = pVar;
        p pVar2 = new p(this, 1);
        this.m = pVar2;
        this.f1459j = linearLayout;
        this.k = kVar;
        Resources resources = linearLayout.getResources();
        ChipTextInputComboView chipTextInputComboView = (ChipTextInputComboView) linearLayout.findViewById(R$id.material_minute_text_input);
        this.n = chipTextInputComboView;
        ChipTextInputComboView chipTextInputComboView2 = (ChipTextInputComboView) linearLayout.findViewById(R$id.material_hour_text_input);
        this.o = chipTextInputComboView2;
        View viewFindViewById = chipTextInputComboView.findViewById(R$id.material_label);
        TextInputLayout textInputLayout = chipTextInputComboView.k;
        TextView textView = (TextView) viewFindViewById;
        View viewFindViewById2 = chipTextInputComboView2.findViewById(R$id.material_label);
        TextInputLayout textInputLayout2 = chipTextInputComboView2.k;
        TextView textView2 = (TextView) viewFindViewById2;
        textView.setText(resources.getString(R$string.material_timepicker_minute));
        textView.setImportantForAccessibility(2);
        textView2.setText(resources.getString(R$string.material_timepicker_hour));
        textView2.setImportantForAccessibility(2);
        chipTextInputComboView.setTag(R$id.selection_type, 12);
        chipTextInputComboView2.setTag(R$id.selection_type, 10);
        if (kVar.l == 0) {
            MaterialButtonToggleGroup materialButtonToggleGroup = (MaterialButtonToggleGroup) linearLayout.findViewById(R$id.material_clock_period_toggle);
            this.f1461r = materialButtonToggleGroup;
            materialButtonToggleGroup.f1191u.add(new t(this, 1));
            this.f1461r.setVisibility(0);
            d();
        }
        u uVar = new u(this, 1);
        chipTextInputComboView2.setOnClickListener(uVar);
        chipTextInputComboView.setOnClickListener(uVar);
        i iVar = kVar.k;
        EditText editText = chipTextInputComboView2.l;
        InputFilter[] filters = editText.getFilters();
        InputFilter[] inputFilterArr = (InputFilter[]) Arrays.copyOf(filters, filters.length + 1);
        inputFilterArr[filters.length] = iVar;
        editText.setFilters(inputFilterArr);
        i iVar2 = kVar.f1453j;
        EditText editText2 = chipTextInputComboView.l;
        InputFilter[] filters2 = editText2.getFilters();
        InputFilter[] inputFilterArr2 = (InputFilter[]) Arrays.copyOf(filters2, filters2.length + 1);
        inputFilterArr2[filters2.length] = iVar2;
        editText2.setFilters(inputFilterArr2);
        EditText editText3 = textInputLayout2.getEditText();
        this.p = editText3;
        editText3.setAccessibilityDelegate(new r(linearLayout.getResources(), R$string.material_timepicker_hour));
        EditText editText4 = textInputLayout.getEditText();
        this.f1460q = editText4;
        editText4.setAccessibilityDelegate(new r(linearLayout.getResources(), R$string.material_timepicker_minute));
        o oVar = new o(chipTextInputComboView2, chipTextInputComboView, kVar);
        ViewCompat.setAccessibilityDelegate(chipTextInputComboView2.f1409j, new q(linearLayout.getContext(), R$string.material_hour_selection, resources, kVar, 0));
        ViewCompat.setAccessibilityDelegate(chipTextInputComboView.f1409j, new q(linearLayout.getContext(), R$string.material_minute_selection, resources, kVar, 1));
        editText3.addTextChangedListener(pVar2);
        editText4.addTextChangedListener(pVar);
        c(kVar);
        EditText editText5 = textInputLayout2.getEditText();
        EditText editText6 = textInputLayout.getEditText();
        editText5.setImeOptions(268435461);
        editText6.setImeOptions(268435462);
        editText5.setOnEditorActionListener(oVar);
        editText5.setOnKeyListener(oVar);
        editText6.setOnKeyListener(oVar);
    }

    public final void a(int i10) {
        this.k.o = i10;
        this.n.setChecked(i10 == 12);
        this.o.setChecked(i10 == 10);
        d();
    }

    public final void b() {
        k kVar = this.k;
        this.n.setChecked(kVar.o == 12);
        this.o.setChecked(kVar.o == 10);
    }

    public final void c(k kVar) {
        EditText editText = this.p;
        p pVar = this.m;
        editText.removeTextChangedListener(pVar);
        EditText editText2 = this.f1460q;
        p pVar2 = this.l;
        editText2.removeTextChangedListener(pVar2);
        Locale locale = this.f1459j.getResources().getConfiguration().locale;
        String str = String.format(locale, "%02d", Integer.valueOf(kVar.n));
        String str2 = String.format(locale, "%02d", Integer.valueOf(kVar.b()));
        ChipTextInputComboView chipTextInputComboView = this.n;
        p pVar3 = chipTextInputComboView.m;
        EditText editText3 = chipTextInputComboView.l;
        String strA = k.a(chipTextInputComboView.getResources(), str, "%02d");
        chipTextInputComboView.f1409j.setText(strA);
        if (!TextUtils.isEmpty(strA)) {
            editText3.removeTextChangedListener(pVar3);
            editText3.setText(strA);
            editText3.addTextChangedListener(pVar3);
        }
        ChipTextInputComboView chipTextInputComboView2 = this.o;
        p pVar4 = chipTextInputComboView2.m;
        EditText editText4 = chipTextInputComboView2.l;
        String strA2 = k.a(chipTextInputComboView2.getResources(), str2, "%02d");
        chipTextInputComboView2.f1409j.setText(strA2);
        if (!TextUtils.isEmpty(strA2)) {
            editText4.removeTextChangedListener(pVar4);
            editText4.setText(strA2);
            editText4.addTextChangedListener(pVar4);
        }
        editText.addTextChangedListener(pVar);
        editText2.addTextChangedListener(pVar2);
        d();
    }

    public final void d() {
        MaterialButtonToggleGroup materialButtonToggleGroup = this.f1461r;
        if (materialButtonToggleGroup == null) {
            return;
        }
        materialButtonToggleGroup.f(this.k.p == 0 ? R$id.material_clock_period_am_button : R$id.material_clock_period_pm_button, true);
    }

    @Override // com.google.android.material.timepicker.n
    public final void hide() {
        InputMethodManager inputMethodManager;
        LinearLayout linearLayout = this.f1459j;
        View focusedChild = linearLayout.getFocusedChild();
        if (focusedChild != null && (inputMethodManager = (InputMethodManager) ContextCompat.getSystemService(focusedChild.getContext(), InputMethodManager.class)) != null) {
            inputMethodManager.hideSoftInputFromWindow(focusedChild.getWindowToken(), 0);
        }
        linearLayout.setVisibility(8);
    }

    @Override // com.google.android.material.timepicker.n
    public final void invalidate() {
        c(this.k);
    }

    @Override // com.google.android.material.timepicker.n
    public final void show() {
        this.f1459j.setVisibility(0);
        a(this.k.o);
    }
}
