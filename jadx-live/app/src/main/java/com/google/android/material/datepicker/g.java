package com.google.android.material.datepicker;

import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.google.android.material.R$layout;
import com.google.android.material.R$string;
import java.util.Calendar;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class g extends BaseAdapter {
    public static final int m;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Calendar f1241j;
    public final int k;
    public final int l;

    static {
        m = Build.VERSION.SDK_INT >= 26 ? 4 : 1;
    }

    public g() {
        Calendar calendarC = b0.c(null);
        this.f1241j = calendarC;
        this.k = calendarC.getMaximum(7);
        this.l = calendarC.getFirstDayOfWeek();
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        return this.k;
    }

    @Override // android.widget.Adapter
    public final Object getItem(int i10) {
        int i11 = this.k;
        if (i10 >= i11) {
            return null;
        }
        int i12 = i10 + this.l;
        if (i12 > i11) {
            i12 -= i11;
        }
        return Integer.valueOf(i12);
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i10) {
        return 0L;
    }

    @Override // android.widget.Adapter
    public final View getView(int i10, View view, ViewGroup viewGroup) {
        TextView textView = (TextView) view;
        if (view == null) {
            textView = (TextView) LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.mtrl_calendar_day_of_week, viewGroup, false);
        }
        int i11 = i10 + this.l;
        int i12 = this.k;
        if (i11 > i12) {
            i11 -= i12;
        }
        Calendar calendar = this.f1241j;
        calendar.set(7, i11);
        textView.setText(calendar.getDisplayName(7, m, textView.getResources().getConfiguration().locale));
        textView.setContentDescription(String.format(viewGroup.getContext().getString(R$string.mtrl_picker_day_of_week_column_header), calendar.getDisplayName(7, 2, Locale.getDefault())));
        return textView;
    }

    public g(int i10) {
        Calendar calendarC = b0.c(null);
        this.f1241j = calendarC;
        this.k = calendarC.getMaximum(7);
        this.l = i10;
    }
}
