package a2;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Xml;
import com.google.android.material.R$dimen;
import com.google.android.material.R$plurals;
import com.google.android.material.R$string;
import com.google.android.material.R$style;
import com.google.android.material.R$styleable;
import java.io.IOException;
import java.util.Locale;
import org.xmlpull.v1.XmlPullParserException;
import s2.i0;
import x2.g;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f126a;
    public final c b;
    public final float c;
    public final float d;
    public final float e;
    public final float f;
    public final float g;
    public final float h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f127i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f128j;
    public final int k;
    public int l;

    public d(Context context, c cVar) {
        AttributeSet attributeSetAsAttributeSet;
        int styleAttribute;
        int next;
        int i10 = a.f106x;
        int i11 = a.f105w;
        this.b = new c();
        cVar = cVar == null ? new c() : cVar;
        int i12 = cVar.f115j;
        boolean z10 = true;
        if (i12 != 0) {
            try {
                XmlResourceParser xml = context.getResources().getXml(i12);
                do {
                    next = xml.next();
                    if (next == 2) {
                        break;
                    }
                } while (next != 1);
                if (next != 2) {
                    throw new XmlPullParserException("No start tag found");
                }
                if (!TextUtils.equals(xml.getName(), "badge")) {
                    throw new XmlPullParserException("Must have a <" + ((Object) "badge") + "> start tag");
                }
                attributeSetAsAttributeSet = Xml.asAttributeSet(xml);
                styleAttribute = attributeSetAsAttributeSet.getStyleAttribute();
            } catch (IOException | XmlPullParserException e) {
                Resources.NotFoundException notFoundException = new Resources.NotFoundException("Can't load badge resource ID #0x" + Integer.toHexString(i12));
                notFoundException.initCause(e);
                throw notFoundException;
            }
        } else {
            attributeSetAsAttributeSet = null;
            styleAttribute = 0;
        }
        TypedArray typedArrayD = i0.d(context, attributeSetAsAttributeSet, R$styleable.Badge, i10, styleAttribute == 0 ? i11 : styleAttribute, new int[0]);
        Resources resources = context.getResources();
        this.c = typedArrayD.getDimensionPixelSize(R$styleable.Badge_badgeRadius, -1);
        this.f127i = context.getResources().getDimensionPixelSize(R$dimen.mtrl_badge_horizontal_edge_offset);
        this.f128j = context.getResources().getDimensionPixelSize(R$dimen.mtrl_badge_text_horizontal_edge_offset);
        this.d = typedArrayD.getDimensionPixelSize(R$styleable.Badge_badgeWithTextRadius, -1);
        this.e = typedArrayD.getDimension(R$styleable.Badge_badgeWidth, resources.getDimension(R$dimen.m3_badge_size));
        this.g = typedArrayD.getDimension(R$styleable.Badge_badgeWithTextWidth, resources.getDimension(R$dimen.m3_badge_with_text_size));
        this.f = typedArrayD.getDimension(R$styleable.Badge_badgeHeight, resources.getDimension(R$dimen.m3_badge_size));
        this.h = typedArrayD.getDimension(R$styleable.Badge_badgeWithTextHeight, resources.getDimension(R$dimen.m3_badge_with_text_size));
        this.k = typedArrayD.getInt(R$styleable.Badge_offsetAlignmentMode, 1);
        this.l = typedArrayD.getInt(R$styleable.Badge_badgeFixedEdge, 0);
        c cVar2 = this.b;
        int i13 = cVar.f117r;
        cVar2.f117r = i13 == -2 ? 255 : i13;
        int i14 = cVar.f119t;
        if (i14 != -2) {
            cVar2.f119t = i14;
        } else if (typedArrayD.hasValue(R$styleable.Badge_number)) {
            this.b.f119t = typedArrayD.getInt(R$styleable.Badge_number, 0);
        } else {
            this.b.f119t = -1;
        }
        String str = cVar.f118s;
        if (str != null) {
            this.b.f118s = str;
        } else if (typedArrayD.hasValue(R$styleable.Badge_badgeText)) {
            this.b.f118s = typedArrayD.getString(R$styleable.Badge_badgeText);
        }
        c cVar3 = this.b;
        cVar3.f123x = cVar.f123x;
        CharSequence charSequence = cVar.f124y;
        cVar3.f124y = charSequence == null ? context.getString(R$string.mtrl_badge_numberless_content_description) : charSequence;
        c cVar4 = this.b;
        int i15 = cVar.f125z;
        cVar4.f125z = i15 == 0 ? R$plurals.mtrl_badge_content_description : i15;
        int i16 = cVar.A;
        cVar4.A = i16 == 0 ? R$string.mtrl_exceed_max_badge_number_content_description : i16;
        Boolean bool = cVar.C;
        if (bool != null && !bool.booleanValue()) {
            z10 = false;
        }
        cVar4.C = Boolean.valueOf(z10);
        c cVar5 = this.b;
        int i17 = cVar.f120u;
        cVar5.f120u = i17 == -2 ? typedArrayD.getInt(R$styleable.Badge_maxCharacterCount, -2) : i17;
        c cVar6 = this.b;
        int i18 = cVar.f121v;
        cVar6.f121v = i18 == -2 ? typedArrayD.getInt(R$styleable.Badge_maxNumber, -2) : i18;
        c cVar7 = this.b;
        Integer num = cVar.n;
        cVar7.n = Integer.valueOf(num == null ? typedArrayD.getResourceId(R$styleable.Badge_badgeShapeAppearance, R$style.ShapeAppearance_M3_Sys_Shape_Corner_Full) : num.intValue());
        c cVar8 = this.b;
        Integer num2 = cVar.o;
        cVar8.o = Integer.valueOf(num2 == null ? typedArrayD.getResourceId(R$styleable.Badge_badgeShapeAppearanceOverlay, 0) : num2.intValue());
        c cVar9 = this.b;
        Integer num3 = cVar.p;
        cVar9.p = Integer.valueOf(num3 == null ? typedArrayD.getResourceId(R$styleable.Badge_badgeWithTextShapeAppearance, R$style.ShapeAppearance_M3_Sys_Shape_Corner_Full) : num3.intValue());
        c cVar10 = this.b;
        Integer num4 = cVar.f116q;
        cVar10.f116q = Integer.valueOf(num4 == null ? typedArrayD.getResourceId(R$styleable.Badge_badgeWithTextShapeAppearanceOverlay, 0) : num4.intValue());
        c cVar11 = this.b;
        Integer num5 = cVar.k;
        cVar11.k = Integer.valueOf(num5 == null ? x2.d.a(context, typedArrayD, R$styleable.Badge_backgroundColor).getDefaultColor() : num5.intValue());
        c cVar12 = this.b;
        Integer num6 = cVar.m;
        cVar12.m = Integer.valueOf(num6 == null ? typedArrayD.getResourceId(R$styleable.Badge_badgeTextAppearance, R$style.TextAppearance_MaterialComponents_Badge) : num6.intValue());
        Integer num7 = cVar.l;
        if (num7 != null) {
            this.b.l = num7;
        } else if (typedArrayD.hasValue(R$styleable.Badge_badgeTextColor)) {
            this.b.l = Integer.valueOf(x2.d.a(context, typedArrayD, R$styleable.Badge_badgeTextColor).getDefaultColor());
        } else {
            this.b.l = Integer.valueOf(new g(context, this.b.m.intValue()).k.getDefaultColor());
        }
        c cVar13 = this.b;
        Integer num8 = cVar.B;
        cVar13.B = Integer.valueOf(num8 == null ? typedArrayD.getInt(R$styleable.Badge_badgeGravity, 8388661) : num8.intValue());
        c cVar14 = this.b;
        Integer num9 = cVar.D;
        cVar14.D = Integer.valueOf(num9 == null ? typedArrayD.getDimensionPixelSize(R$styleable.Badge_badgeWidePadding, resources.getDimensionPixelSize(R$dimen.mtrl_badge_long_text_horizontal_padding)) : num9.intValue());
        c cVar15 = this.b;
        Integer num10 = cVar.E;
        cVar15.E = Integer.valueOf(num10 == null ? typedArrayD.getDimensionPixelSize(R$styleable.Badge_badgeVerticalPadding, resources.getDimensionPixelSize(R$dimen.m3_badge_with_text_vertical_padding)) : num10.intValue());
        c cVar16 = this.b;
        Integer num11 = cVar.F;
        cVar16.F = Integer.valueOf(num11 == null ? typedArrayD.getDimensionPixelOffset(R$styleable.Badge_horizontalOffset, 0) : num11.intValue());
        c cVar17 = this.b;
        Integer num12 = cVar.G;
        cVar17.G = Integer.valueOf(num12 == null ? typedArrayD.getDimensionPixelOffset(R$styleable.Badge_verticalOffset, 0) : num12.intValue());
        c cVar18 = this.b;
        Integer num13 = cVar.H;
        cVar18.H = Integer.valueOf(num13 == null ? typedArrayD.getDimensionPixelOffset(R$styleable.Badge_horizontalOffsetWithText, cVar18.F.intValue()) : num13.intValue());
        c cVar19 = this.b;
        Integer num14 = cVar.I;
        cVar19.I = Integer.valueOf(num14 == null ? typedArrayD.getDimensionPixelOffset(R$styleable.Badge_verticalOffsetWithText, cVar19.G.intValue()) : num14.intValue());
        c cVar20 = this.b;
        Integer num15 = cVar.L;
        cVar20.L = Integer.valueOf(num15 == null ? typedArrayD.getDimensionPixelOffset(R$styleable.Badge_largeFontVerticalOffsetAdjustment, 0) : num15.intValue());
        c cVar21 = this.b;
        Integer num16 = cVar.J;
        cVar21.J = Integer.valueOf(num16 == null ? 0 : num16.intValue());
        c cVar22 = this.b;
        Integer num17 = cVar.K;
        cVar22.K = Integer.valueOf(num17 == null ? 0 : num17.intValue());
        c cVar23 = this.b;
        Boolean bool2 = cVar.M;
        cVar23.M = Boolean.valueOf(bool2 == null ? typedArrayD.getBoolean(R$styleable.Badge_autoAdjustToWithinGrandparentBounds, false) : bool2.booleanValue());
        typedArrayD.recycle();
        Locale locale = cVar.f122w;
        if (locale == null) {
            this.b.f122w = Locale.getDefault(Locale.Category.FORMAT);
        } else {
            this.b.f122w = locale;
        }
        this.f126a = cVar;
    }
}
