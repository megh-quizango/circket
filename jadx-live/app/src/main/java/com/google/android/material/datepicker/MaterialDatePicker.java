package com.google.android.material.datepicker;

import android.R;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.core.graphics.ColorUtils;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.fragment.app.DialogFragment;
import com.google.android.material.R$attr;
import com.google.android.material.R$dimen;
import com.google.android.material.R$drawable;
import com.google.android.material.R$id;
import com.google.android.material.R$layout;
import com.google.android.material.R$string;
import com.google.android.material.R$style;
import com.google.android.material.R$styleable;
import com.google.android.material.internal.CheckableImageButton;
import java.util.Calendar;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class MaterialDatePicker<S> extends DialogFragment {
    public int A;
    public CharSequence B;
    public TextView C;
    public CheckableImageButton D;
    public b3.i E;
    public boolean F;
    public CharSequence G;
    public CharSequence H;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final LinkedHashSet f1223j;
    public final LinkedHashSet k;
    public int l;
    public x m;
    public b n;
    public f o;
    public MaterialCalendar p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f1224q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public CharSequence f1225r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f1226s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f1227t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f1228u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public CharSequence f1229v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f1230w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public CharSequence f1231x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f1232y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public CharSequence f1233z;

    public MaterialDatePicker() {
        new LinkedHashSet();
        new LinkedHashSet();
        this.f1223j = new LinkedHashSet();
        this.k = new LinkedHashSet();
    }

    public static int c(Context context) {
        Resources resources = context.getResources();
        int dimensionPixelOffset = resources.getDimensionPixelOffset(R$dimen.mtrl_calendar_content_padding);
        Calendar calendarB = b0.b();
        calendarB.set(5, 1);
        Calendar calendarA = b0.a(calendarB);
        calendarA.get(2);
        calendarA.get(1);
        int maximum = calendarA.getMaximum(7);
        calendarA.getActualMaximum(5);
        calendarA.getTimeInMillis();
        int dimensionPixelSize = resources.getDimensionPixelSize(R$dimen.mtrl_calendar_day_width) * maximum;
        return ((maximum - 1) * resources.getDimensionPixelOffset(R$dimen.mtrl_calendar_month_horizontal_padding)) + dimensionPixelSize + (dimensionPixelOffset * 2);
    }

    public static boolean d(Context context, int i10) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(x2.c.c(context, R$attr.materialCalendarStyle, MaterialCalendar.class.getCanonicalName()).data, new int[]{i10});
        boolean z10 = typedArrayObtainStyledAttributes.getBoolean(0, false);
        typedArrayObtainStyledAttributes.recycle();
        return z10;
    }

    public final void b() {
        if (getArguments().getParcelable("DATE_SELECTOR_KEY") != null) {
            throw new ClassCastException();
        }
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        Iterator it = this.f1223j.iterator();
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
        this.l = bundle.getInt("OVERRIDE_THEME_RES_ID");
        if (bundle.getParcelable("DATE_SELECTOR_KEY") != null) {
            throw new ClassCastException();
        }
        this.n = (b) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
        this.o = (f) bundle.getParcelable("DAY_VIEW_DECORATOR_KEY");
        this.f1224q = bundle.getInt("TITLE_TEXT_RES_ID_KEY");
        this.f1225r = bundle.getCharSequence("TITLE_TEXT_KEY");
        this.f1227t = bundle.getInt("INPUT_MODE_KEY");
        this.f1228u = bundle.getInt("POSITIVE_BUTTON_TEXT_RES_ID_KEY");
        this.f1229v = bundle.getCharSequence("POSITIVE_BUTTON_TEXT_KEY");
        this.f1230w = bundle.getInt("POSITIVE_BUTTON_CONTENT_DESCRIPTION_RES_ID_KEY");
        this.f1231x = bundle.getCharSequence("POSITIVE_BUTTON_CONTENT_DESCRIPTION_KEY");
        this.f1232y = bundle.getInt("NEGATIVE_BUTTON_TEXT_RES_ID_KEY");
        this.f1233z = bundle.getCharSequence("NEGATIVE_BUTTON_TEXT_KEY");
        this.A = bundle.getInt("NEGATIVE_BUTTON_CONTENT_DESCRIPTION_RES_ID_KEY");
        this.B = bundle.getCharSequence("NEGATIVE_BUTTON_CONTENT_DESCRIPTION_KEY");
        CharSequence text = this.f1225r;
        if (text == null) {
            text = requireContext().getResources().getText(this.f1224q);
        }
        this.G = text;
        if (text != null) {
            CharSequence[] charSequenceArrSplit = TextUtils.split(String.valueOf(text), "\n");
            if (charSequenceArrSplit.length > 1) {
                text = charSequenceArrSplit[0];
            }
        } else {
            text = null;
        }
        this.H = text;
    }

    @Override // androidx.fragment.app.DialogFragment
    public final Dialog onCreateDialog(Bundle bundle) {
        Context contextRequireContext = requireContext();
        requireContext();
        int i10 = this.l;
        if (i10 == 0) {
            b();
            throw null;
        }
        Dialog dialog = new Dialog(contextRequireContext, i10);
        Context context = dialog.getContext();
        this.f1226s = d(context, R.attr.windowFullscreen);
        this.E = new b3.i(context, null, R$attr.materialCalendarStyle, R$style.Widget_MaterialComponents_MaterialCalendar);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(null, R$styleable.MaterialCalendar, R$attr.materialCalendarStyle, R$style.Widget_MaterialComponents_MaterialCalendar);
        int color = typedArrayObtainStyledAttributes.getColor(R$styleable.MaterialCalendar_backgroundTint, 0);
        typedArrayObtainStyledAttributes.recycle();
        this.E.n(context);
        this.E.r(ColorStateList.valueOf(color));
        this.E.q(dialog.getWindow().getDecorView().getElevation());
        return dialog;
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(this.f1226s ? R$layout.mtrl_picker_fullscreen : R$layout.mtrl_picker_dialog, viewGroup);
        Context context = viewInflate.getContext();
        if (this.f1226s) {
            viewInflate.findViewById(R$id.mtrl_calendar_frame).setLayoutParams(new LinearLayout.LayoutParams(c(context), -2));
        } else {
            viewInflate.findViewById(R$id.mtrl_calendar_main_pane).setLayoutParams(new LinearLayout.LayoutParams(c(context), -1));
        }
        ((TextView) viewInflate.findViewById(R$id.mtrl_picker_header_selection_text)).setAccessibilityLiveRegion(1);
        this.D = (CheckableImageButton) viewInflate.findViewById(R$id.mtrl_picker_header_toggle);
        this.C = (TextView) viewInflate.findViewById(R$id.mtrl_picker_title_text);
        this.D.setTag("TOGGLE_BUTTON_TAG");
        CheckableImageButton checkableImageButton = this.D;
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{R.attr.state_checked}, AppCompatResources.getDrawable(context, R$drawable.material_ic_calendar_black_24dp));
        stateListDrawable.addState(new int[0], AppCompatResources.getDrawable(context, R$drawable.material_ic_edit_black_24dp));
        checkableImageButton.setImageDrawable(stateListDrawable);
        this.D.setChecked(this.f1227t != 0);
        ViewCompat.setAccessibilityDelegate(this.D, null);
        CheckableImageButton checkableImageButton2 = this.D;
        this.D.setContentDescription(this.f1227t == 1 ? checkableImageButton2.getContext().getString(R$string.mtrl_picker_toggle_to_calendar_input_mode) : checkableImageButton2.getContext().getString(R$string.mtrl_picker_toggle_to_text_input_mode));
        this.D.setOnClickListener(new b4.j(this, 1));
        b();
        throw null;
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        Iterator it = this.k.iterator();
        while (it.hasNext()) {
            ((DialogInterface.OnDismissListener) it.next()).onDismiss(dialogInterface);
        }
        ViewGroup viewGroup = (ViewGroup) getView();
        if (viewGroup != null) {
            viewGroup.removeAllViews();
        }
        super.onDismiss(dialogInterface);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putInt("OVERRIDE_THEME_RES_ID", this.l);
        bundle.putParcelable("DATE_SELECTOR_KEY", null);
        b bVar = this.n;
        a aVar = new a();
        int i10 = a.b;
        int i11 = a.b;
        long j10 = bVar.f1235j.o;
        long j11 = bVar.k.o;
        aVar.f1234a = Long.valueOf(bVar.m.o);
        int i12 = bVar.n;
        e eVar = bVar.l;
        MaterialCalendar materialCalendar = this.p;
        r rVar = materialCalendar == null ? null : materialCalendar.n;
        if (rVar != null) {
            aVar.f1234a = Long.valueOf(rVar.o);
        }
        Bundle bundle2 = new Bundle();
        bundle2.putParcelable("DEEP_COPY_VALIDATOR_KEY", eVar);
        r rVarB = r.b(j10);
        r rVarB2 = r.b(j11);
        e eVar2 = (e) bundle2.getParcelable("DEEP_COPY_VALIDATOR_KEY");
        Long l = aVar.f1234a;
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", new b(rVarB, rVarB2, eVar2, l != null ? r.b(l.longValue()) : null, i12));
        bundle.putParcelable("DAY_VIEW_DECORATOR_KEY", this.o);
        bundle.putInt("TITLE_TEXT_RES_ID_KEY", this.f1224q);
        bundle.putCharSequence("TITLE_TEXT_KEY", this.f1225r);
        bundle.putInt("INPUT_MODE_KEY", this.f1227t);
        bundle.putInt("POSITIVE_BUTTON_TEXT_RES_ID_KEY", this.f1228u);
        bundle.putCharSequence("POSITIVE_BUTTON_TEXT_KEY", this.f1229v);
        bundle.putInt("POSITIVE_BUTTON_CONTENT_DESCRIPTION_RES_ID_KEY", this.f1230w);
        bundle.putCharSequence("POSITIVE_BUTTON_CONTENT_DESCRIPTION_KEY", this.f1231x);
        bundle.putInt("NEGATIVE_BUTTON_TEXT_RES_ID_KEY", this.f1232y);
        bundle.putCharSequence("NEGATIVE_BUTTON_TEXT_KEY", this.f1233z);
        bundle.putInt("NEGATIVE_BUTTON_CONTENT_DESCRIPTION_RES_ID_KEY", this.A);
        bundle.putCharSequence("NEGATIVE_BUTTON_CONTENT_DESCRIPTION_KEY", this.B);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onStart() {
        super.onStart();
        Window window = requireDialog().getWindow();
        if (this.f1226s) {
            window.setLayout(-1, -1);
            window.setBackgroundDrawable(this.E);
            if (!this.F) {
                View viewFindViewById = requireView().findViewById(R$id.fullscreen_header);
                ColorStateList colorStateListA = o2.c.a(viewFindViewById.getBackground());
                Integer numValueOf = colorStateListA != null ? Integer.valueOf(colorStateListA.getDefaultColor()) : null;
                boolean z10 = false;
                boolean z11 = numValueOf == null || numValueOf.intValue() == 0;
                int iA = m2.a.a(window.getContext(), R.attr.colorBackground, ViewCompat.MEASURED_STATE_MASK);
                if (z11) {
                    numValueOf = Integer.valueOf(iA);
                }
                WindowCompat.setDecorFitsSystemWindows(window, false);
                window.getContext();
                int alphaComponent = Build.VERSION.SDK_INT < 27 ? ColorUtils.setAlphaComponent(m2.a.a(window.getContext(), R.attr.navigationBarColor, ViewCompat.MEASURED_STATE_MASK), 128) : 0;
                window.setStatusBarColor(0);
                window.setNavigationBarColor(alphaComponent);
                WindowCompat.getInsetsController(window, window.getDecorView()).setAppearanceLightStatusBars(m2.a.c(0) || m2.a.c(numValueOf.intValue()));
                boolean zC = m2.a.c(iA);
                if (m2.a.c(alphaComponent) || (alphaComponent == 0 && zC)) {
                    z10 = true;
                }
                WindowCompat.getInsetsController(window, window.getDecorView()).setAppearanceLightNavigationBars(z10);
                ViewCompat.setOnApplyWindowInsetsListener(viewFindViewById, new p(viewFindViewById, viewFindViewById.getLayoutParams().height, viewFindViewById.getPaddingLeft(), viewFindViewById.getPaddingTop(), viewFindViewById.getPaddingRight()));
                this.F = true;
            }
        } else {
            window.setLayout(-2, -2);
            int dimensionPixelOffset = getResources().getDimensionPixelOffset(R$dimen.mtrl_calendar_dialog_background_inset);
            Rect rect = new Rect(dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset);
            window.setBackgroundDrawable(new InsetDrawable((Drawable) this.E, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset));
            window.getDecorView().setOnTouchListener(new n2.a(requireDialog(), rect));
        }
        requireContext();
        int i10 = this.l;
        if (i10 == 0) {
            b();
            throw null;
        }
        b();
        b bVar = this.n;
        f fVar = this.o;
        MaterialCalendar materialCalendar = new MaterialCalendar();
        Bundle bundle = new Bundle();
        bundle.putInt("THEME_RES_ID_KEY", i10);
        bundle.putParcelable("GRID_SELECTOR_KEY", null);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", bVar);
        bundle.putParcelable("DAY_VIEW_DECORATOR_KEY", fVar);
        bundle.putParcelable("CURRENT_MONTH_KEY", bVar.m);
        materialCalendar.setArguments(bundle);
        this.p = materialCalendar;
        x xVar = materialCalendar;
        if (this.f1227t == 1) {
            b();
            b bVar2 = this.n;
            MaterialTextInputPicker materialTextInputPicker = new MaterialTextInputPicker();
            Bundle bundle2 = new Bundle();
            bundle2.putInt("THEME_RES_ID_KEY", i10);
            bundle2.putParcelable("DATE_SELECTOR_KEY", null);
            bundle2.putParcelable("CALENDAR_CONSTRAINTS_KEY", bVar2);
            materialTextInputPicker.setArguments(bundle2);
            xVar = materialTextInputPicker;
        }
        this.m = xVar;
        this.C.setText((this.f1227t == 1 && getResources().getConfiguration().orientation == 2) ? this.H : this.G);
        b();
        getContext();
        throw null;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onStop() {
        this.m.f1256j.clear();
        super.onStop();
    }
}
