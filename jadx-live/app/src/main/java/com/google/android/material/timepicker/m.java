package com.google.android.material.timepicker;

import android.text.TextUtils;
import androidx.core.view.ViewCompat;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.extractor.metadata.icy.IcyHeaders;
import com.google.android.material.R$id;
import com.google.android.material.R$string;
import com.google.android.material.chip.Chip;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class m implements f, n {
    public static final String[] o = {"12", IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE, ExifInterface.GPS_MEASUREMENT_2D, ExifInterface.GPS_MEASUREMENT_3D, "4", "5", "6", "7", "8", "9", "10", "11"};
    public static final String[] p = {"00", IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE, ExifInterface.GPS_MEASUREMENT_2D, ExifInterface.GPS_MEASUREMENT_3D, "4", "5", "6", "7", "8", "9", "10", "11", "12", "13", "14", "15", "16", "17", "18", "19", "20", "21", "22", "23"};

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final String[] f1454q = {"00", "5", "10", "15", "20", "25", "30", "35", "40", "45", "50", "55"};

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final TimePickerView f1455j;
    public final k k;
    public float l;
    public float m;
    public boolean n = false;

    public m(TimePickerView timePickerView, k kVar) {
        this.f1455j = timePickerView;
        this.k = kVar;
        if (kVar.l == 0) {
            timePickerView.n.setVisibility(0);
        }
        timePickerView.l.f1423s.add(this);
        timePickerView.p = this;
        timePickerView.o = this;
        timePickerView.l.A = this;
        d("%d", o);
        d("%d", p);
        d("%02d", f1454q);
        invalidate();
    }

    @Override // com.google.android.material.timepicker.f
    public final void a(float f, boolean z10) {
        if (this.n || z10) {
            return;
        }
        k kVar = this.k;
        int i10 = kVar.m;
        int i11 = kVar.n;
        int iRound = Math.round(f);
        int i12 = kVar.o;
        TimePickerView timePickerView = this.f1455j;
        if (i12 == 12) {
            kVar.n = ((iRound + 3) / 6) % 60;
            this.l = (float) Math.floor(r7 * 6);
        } else {
            int i13 = (iRound + 15) / 30;
            if (kVar.l == 1) {
                i13 %= 12;
                if (timePickerView.m.m.D == 2) {
                    i13 += 12;
                }
            }
            kVar.c(i13);
            this.m = (kVar.b() * 30) % 360;
        }
        c();
        if (kVar.n == i11 && kVar.m == i10) {
            return;
        }
        timePickerView.performHapticFeedback(4);
    }

    public final void b(int i10, boolean z10) {
        boolean z11 = i10 == 12;
        TimePickerView timePickerView = this.f1455j;
        ClockHandView clockHandView = timePickerView.l;
        Chip chip = timePickerView.k;
        Chip chip2 = timePickerView.f1443j;
        ClockFaceView clockFaceView = timePickerView.m;
        clockHandView.m = z11;
        k kVar = this.k;
        kVar.o = i10;
        int i11 = kVar.l;
        clockFaceView.d(z11 ? f1454q : i11 == 1 ? p : o, z11 ? R$string.material_minute_suffix : i11 == 1 ? R$string.material_hour_24h_suffix : R$string.material_hour_suffix);
        int i12 = (kVar.o == 10 && i11 == 1 && kVar.m >= 12) ? 2 : 1;
        ClockHandView clockHandView2 = clockFaceView.m;
        clockHandView2.D = i12;
        clockHandView2.invalidate();
        timePickerView.l.c(z11 ? this.l : this.m, z10);
        boolean z12 = i10 == 12;
        chip2.setChecked(z12);
        chip2.setAccessibilityLiveRegion(z12 ? 2 : 0);
        boolean z13 = i10 == 10;
        chip.setChecked(z13);
        chip.setAccessibilityLiveRegion(z13 ? 2 : 0);
        ViewCompat.setAccessibilityDelegate(chip, new l(this, timePickerView.getContext(), R$string.material_hour_selection, 0));
        ViewCompat.setAccessibilityDelegate(chip2, new l(this, timePickerView.getContext(), R$string.material_minute_selection, 1));
    }

    public final void c() {
        k kVar = this.k;
        int i10 = kVar.p;
        int iB = kVar.b();
        int i11 = kVar.n;
        TimePickerView timePickerView = this.f1455j;
        Chip chip = timePickerView.k;
        Chip chip2 = timePickerView.f1443j;
        timePickerView.n.f(i10 == 1 ? R$id.material_clock_period_pm_button : R$id.material_clock_period_am_button, true);
        Locale locale = timePickerView.getResources().getConfiguration().locale;
        String str = String.format(locale, "%02d", Integer.valueOf(i11));
        String str2 = String.format(locale, "%02d", Integer.valueOf(iB));
        if (!TextUtils.equals(chip2.getText(), str)) {
            chip2.setText(str);
        }
        if (TextUtils.equals(chip.getText(), str2)) {
            return;
        }
        chip.setText(str2);
    }

    public final void d(String str, String[] strArr) {
        for (int i10 = 0; i10 < strArr.length; i10++) {
            strArr[i10] = k.a(this.f1455j.getResources(), strArr[i10], str);
        }
    }

    @Override // com.google.android.material.timepicker.n
    public final void hide() {
        this.f1455j.setVisibility(8);
    }

    @Override // com.google.android.material.timepicker.n
    public final void invalidate() {
        k kVar = this.k;
        this.m = (kVar.b() * 30) % 360;
        this.l = kVar.n * 6;
        b(kVar.o, false);
        c();
    }

    @Override // com.google.android.material.timepicker.n
    public final void show() {
        this.f1455j.setVisibility(0);
    }
}
