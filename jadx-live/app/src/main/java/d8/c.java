package d8;

import com.tbuonomo.viewpagerdotsindicator.R$styleable;
import kotlin.jvm.internal.s;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class c {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final c f1808q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final /* synthetic */ c[] f1809r;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final float f1810j;
    public final int[] k;
    public final int l;
    public final int m;
    public final int n;
    public final int o;
    public final int p;

    static {
        int[] DotsIndicator = R$styleable.DotsIndicator;
        s.f(DotsIndicator, "DotsIndicator");
        c cVar = new c("DEFAULT", 0, 8.0f, DotsIndicator, R$styleable.DotsIndicator_dotsColor, R$styleable.DotsIndicator_dotsSize, R$styleable.DotsIndicator_dotsSpacing, R$styleable.DotsIndicator_dotsCornerRadius, R$styleable.DotsIndicator_dotsClickable);
        f1808q = cVar;
        int[] SpringDotsIndicator = R$styleable.SpringDotsIndicator;
        s.f(SpringDotsIndicator, "SpringDotsIndicator");
        c cVar2 = new c("SPRING", 1, 4.0f, SpringDotsIndicator, R$styleable.SpringDotsIndicator_dotsColor, R$styleable.SpringDotsIndicator_dotsSize, R$styleable.SpringDotsIndicator_dotsSpacing, R$styleable.SpringDotsIndicator_dotsCornerRadius, R$styleable.SpringDotsIndicator_dotsClickable);
        int[] WormDotsIndicator = R$styleable.WormDotsIndicator;
        s.f(WormDotsIndicator, "WormDotsIndicator");
        c[] cVarArr = {cVar, cVar2, new c("WORM", 2, 4.0f, WormDotsIndicator, R$styleable.WormDotsIndicator_dotsColor, R$styleable.WormDotsIndicator_dotsSize, R$styleable.WormDotsIndicator_dotsSpacing, R$styleable.WormDotsIndicator_dotsCornerRadius, R$styleable.WormDotsIndicator_dotsClickable)};
        f1809r = cVarArr;
        com.bumptech.glide.d.E(cVarArr);
    }

    public c(String str, int i10, float f, int[] iArr, int i11, int i12, int i13, int i14, int i15) {
        this.f1810j = f;
        this.k = iArr;
        this.l = i11;
        this.m = i12;
        this.n = i13;
        this.o = i14;
        this.p = i15;
    }

    public static c valueOf(String str) {
        return (c) Enum.valueOf(c.class, str);
    }

    public static c[] values() {
        return (c[]) f1809r.clone();
    }
}
