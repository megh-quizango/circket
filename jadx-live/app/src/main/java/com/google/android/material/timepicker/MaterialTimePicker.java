package com.google.android.material.timepicker;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.Window;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.DialogFragment;
import com.google.android.material.R$attr;
import com.google.android.material.R$id;
import com.google.android.material.R$layout;
import com.google.android.material.R$string;
import com.google.android.material.R$style;
import com.google.android.material.R$styleable;
import com.google.android.material.button.MaterialButton;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class MaterialTimePicker extends DialogFragment {
    public MaterialButton A;
    public Button B;
    public k D;
    public TimePickerView n;
    public ViewStub o;
    public m p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public s f1432q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Object f1433r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f1434s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f1435t;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public CharSequence f1437v;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public CharSequence f1439x;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public CharSequence f1441z;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final LinkedHashSet f1431j = new LinkedHashSet();
    public final LinkedHashSet k = new LinkedHashSet();
    public final LinkedHashSet l = new LinkedHashSet();
    public final LinkedHashSet m = new LinkedHashSet();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f1436u = 0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f1438w = 0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f1440y = 0;
    public int C = 0;
    public int E = 0;

    /* JADX WARN: Type inference failed for: r0v11, types: [com.google.android.material.timepicker.n, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v2, types: [com.google.android.material.timepicker.n, java.lang.Object] */
    public final void b(MaterialButton materialButton) {
        n nVar;
        Pair pair;
        if (materialButton == null || this.n == null || this.o == null) {
            return;
        }
        ?? r02 = this.f1433r;
        if (r02 != 0) {
            r02.hide();
        }
        int i10 = this.C;
        TimePickerView timePickerView = this.n;
        ViewStub viewStub = this.o;
        if (i10 == 0) {
            m mVar = this.p;
            m mVar2 = mVar;
            if (mVar == null) {
                mVar2 = new m(timePickerView, this.D);
            }
            this.p = mVar2;
            nVar = mVar2;
        } else {
            if (this.f1432q == null) {
                this.f1432q = new s((LinearLayout) viewStub.inflate(), this.D);
            }
            s sVar = this.f1432q;
            sVar.n.setChecked(false);
            sVar.o.setChecked(false);
            nVar = this.f1432q;
        }
        this.f1433r = nVar;
        nVar.show();
        this.f1433r.invalidate();
        int i11 = this.C;
        if (i11 == 0) {
            pair = new Pair(Integer.valueOf(this.f1434s), Integer.valueOf(R$string.material_timepicker_text_input_mode_description));
        } else {
            if (i11 != 1) {
                throw new IllegalArgumentException(a5.a.h(i11, "no icon for mode: "));
            }
            pair = new Pair(Integer.valueOf(this.f1435t), Integer.valueOf(R$string.material_timepicker_clock_mode_description));
        }
        materialButton.setIconResource(((Integer) pair.first).intValue());
        materialButton.setContentDescription(getResources().getString(((Integer) pair.second).intValue()));
        materialButton.sendAccessibilityEvent(4);
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        Iterator it = this.l.iterator();
        while (it.hasNext()) {
            ((DialogInterface.OnCancelListener) it.next()).onCancel(dialogInterface);
        }
        super.onCancel(dialogInterface);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle == null) {
            bundle = getArguments();
        }
        if (bundle == null) {
            return;
        }
        k kVar = (k) bundle.getParcelable("TIME_PICKER_TIME_MODEL");
        this.D = kVar;
        if (kVar == null) {
            this.D = new k();
        }
        this.C = bundle.getInt("TIME_PICKER_INPUT_MODE", this.D.l != 1 ? 0 : 1);
        this.f1436u = bundle.getInt("TIME_PICKER_TITLE_RES", 0);
        this.f1437v = bundle.getCharSequence("TIME_PICKER_TITLE_TEXT");
        this.f1438w = bundle.getInt("TIME_PICKER_POSITIVE_BUTTON_TEXT_RES", 0);
        this.f1439x = bundle.getCharSequence("TIME_PICKER_POSITIVE_BUTTON_TEXT");
        this.f1440y = bundle.getInt("TIME_PICKER_NEGATIVE_BUTTON_TEXT_RES", 0);
        this.f1441z = bundle.getCharSequence("TIME_PICKER_NEGATIVE_BUTTON_TEXT");
        this.E = bundle.getInt("TIME_PICKER_OVERRIDE_THEME_RES_ID", 0);
    }

    @Override // androidx.fragment.app.DialogFragment
    public final Dialog onCreateDialog(Bundle bundle) {
        Context contextRequireContext = requireContext();
        int i10 = this.E;
        if (i10 == 0) {
            TypedValue typedValueA = x2.c.a(requireContext(), R$attr.materialTimePickerTheme);
            i10 = typedValueA == null ? 0 : typedValueA.data;
        }
        Dialog dialog = new Dialog(contextRequireContext, i10);
        Context context = dialog.getContext();
        b3.i iVar = new b3.i(context, null, R$attr.materialTimePickerStyle, R$style.Widget_MaterialComponents_TimePicker);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(null, R$styleable.MaterialTimePicker, R$attr.materialTimePickerStyle, R$style.Widget_MaterialComponents_TimePicker);
        this.f1435t = typedArrayObtainStyledAttributes.getResourceId(R$styleable.MaterialTimePicker_clockIcon, 0);
        this.f1434s = typedArrayObtainStyledAttributes.getResourceId(R$styleable.MaterialTimePicker_keyboardIcon, 0);
        int color = typedArrayObtainStyledAttributes.getColor(R$styleable.MaterialTimePicker_backgroundTint, 0);
        typedArrayObtainStyledAttributes.recycle();
        iVar.n(context);
        iVar.r(ColorStateList.valueOf(color));
        Window window = dialog.getWindow();
        window.setBackgroundDrawable(iVar);
        window.requestFeature(1);
        window.setLayout(-2, -2);
        iVar.q(window.getDecorView().getElevation());
        return dialog;
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        ViewGroup viewGroup2 = (ViewGroup) layoutInflater.inflate(R$layout.material_timepicker_dialog, viewGroup);
        TimePickerView timePickerView = (TimePickerView) viewGroup2.findViewById(R$id.material_timepicker_view);
        this.n = timePickerView;
        timePickerView.f1444q = this;
        this.o = (ViewStub) viewGroup2.findViewById(R$id.material_textinput_timepicker);
        this.A = (MaterialButton) viewGroup2.findViewById(R$id.material_timepicker_mode_button);
        TextView textView = (TextView) viewGroup2.findViewById(R$id.header_title);
        int i10 = this.f1436u;
        if (i10 != 0) {
            textView.setText(i10);
        } else if (!TextUtils.isEmpty(this.f1437v)) {
            textView.setText(this.f1437v);
        }
        b(this.A);
        Button button = (Button) viewGroup2.findViewById(R$id.material_timepicker_ok_button);
        button.setOnClickListener(new h(this, 0));
        int i11 = this.f1438w;
        if (i11 != 0) {
            button.setText(i11);
        } else if (!TextUtils.isEmpty(this.f1439x)) {
            button.setText(this.f1439x);
        }
        Button button2 = (Button) viewGroup2.findViewById(R$id.material_timepicker_cancel_button);
        this.B = button2;
        button2.setOnClickListener(new h(this, 1));
        int i12 = this.f1440y;
        if (i12 != 0) {
            this.B.setText(i12);
        } else if (!TextUtils.isEmpty(this.f1441z)) {
            this.B.setText(this.f1441z);
        }
        Button button3 = this.B;
        if (button3 != null) {
            button3.setVisibility(isCancelable() ? 0 : 8);
        }
        this.A.setOnClickListener(new h(this, 2));
        return viewGroup2;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.f1433r = null;
        this.p = null;
        this.f1432q = null;
        TimePickerView timePickerView = this.n;
        if (timePickerView != null) {
            timePickerView.f1444q = null;
            this.n = null;
        }
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        Iterator it = this.m.iterator();
        while (it.hasNext()) {
            ((DialogInterface.OnDismissListener) it.next()).onDismiss(dialogInterface);
        }
        super.onDismiss(dialogInterface);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putParcelable("TIME_PICKER_TIME_MODEL", this.D);
        bundle.putInt("TIME_PICKER_INPUT_MODE", this.C);
        bundle.putInt("TIME_PICKER_TITLE_RES", this.f1436u);
        bundle.putCharSequence("TIME_PICKER_TITLE_TEXT", this.f1437v);
        bundle.putInt("TIME_PICKER_POSITIVE_BUTTON_TEXT_RES", this.f1438w);
        bundle.putCharSequence("TIME_PICKER_POSITIVE_BUTTON_TEXT", this.f1439x);
        bundle.putInt("TIME_PICKER_NEGATIVE_BUTTON_TEXT_RES", this.f1440y);
        bundle.putCharSequence("TIME_PICKER_NEGATIVE_BUTTON_TEXT", this.f1441z);
        bundle.putInt("TIME_PICKER_OVERRIDE_THEME_RES_ID", this.E);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        if (this.f1433r instanceof s) {
            view.postDelayed(new g(this, 0), 100L);
        }
    }

    @Override // androidx.fragment.app.DialogFragment
    public final void setCancelable(boolean z10) {
        super.setCancelable(z10);
        Button button = this.B;
        if (button != null) {
            button.setVisibility(isCancelable() ? 0 : 8);
        }
    }
}
