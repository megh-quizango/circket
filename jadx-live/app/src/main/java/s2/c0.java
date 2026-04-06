package s2;

import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.TextUtils;
import com.google.android.material.textfield.TextInputLayout;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public CharSequence f3209a;
    public final TextPaint b;
    public final int c;
    public int d;
    public boolean k;
    public d0 m;
    public Layout.Alignment e = Layout.Alignment.ALIGN_NORMAL;
    public int f = Integer.MAX_VALUE;
    public float g = 0.0f;
    public float h = 1.0f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f3210i = 1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f3211j = true;
    public TextUtils.TruncateAt l = null;

    public c0(CharSequence charSequence, TextPaint textPaint, int i10) {
        this.f3209a = charSequence;
        this.b = textPaint;
        this.c = i10;
        this.d = charSequence.length();
    }

    public final StaticLayout a() {
        if (this.f3209a == null) {
            this.f3209a = "";
        }
        int iMax = Math.max(0, this.c);
        CharSequence charSequenceEllipsize = this.f3209a;
        int i10 = this.f;
        TextPaint textPaint = this.b;
        if (i10 == 1) {
            charSequenceEllipsize = TextUtils.ellipsize(charSequenceEllipsize, textPaint, iMax, this.l);
        }
        int iMin = Math.min(charSequenceEllipsize.length(), this.d);
        this.d = iMin;
        if (this.k && this.f == 1) {
            this.e = Layout.Alignment.ALIGN_OPPOSITE;
        }
        StaticLayout.Builder builderObtain = StaticLayout.Builder.obtain(charSequenceEllipsize, 0, iMin, textPaint, iMax);
        builderObtain.setAlignment(this.e);
        builderObtain.setIncludePad(this.f3211j);
        builderObtain.setTextDirection(this.k ? TextDirectionHeuristics.RTL : TextDirectionHeuristics.LTR);
        TextUtils.TruncateAt truncateAt = this.l;
        if (truncateAt != null) {
            builderObtain.setEllipsize(truncateAt);
        }
        builderObtain.setMaxLines(this.f);
        float f = this.g;
        if (f != 0.0f || this.h != 1.0f) {
            builderObtain.setLineSpacing(f, this.h);
        }
        if (this.f > 1) {
            builderObtain.setHyphenationFrequency(this.f3210i);
        }
        d0 d0Var = this.m;
        if (d0Var != null) {
            builderObtain.setBreakStrategy(((TextInputLayout) ((androidx.activity.compose.b) d0Var).k).D.getBreakStrategy());
        }
        return builderObtain.build();
    }
}
