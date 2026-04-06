package com.instagram.common.viewpoint.core;

import android.graphics.Bitmap;
import android.widget.ImageView;
import android.widget.LinearLayout;
import java.util.Locale;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.a5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets.dex */
public final class C1581a5 extends LinearLayout {
    public final Bitmap A00;

    public C1581a5(C1990gi c1990gi, EnumC1598aM enumC1598aM) {
        super(c1990gi);
        this.A00 = YN.A01(YM.AD_CHOICE_ICON);
        c1990gi.A0F().AAz(enumC1598aM.name().toLowerCase(Locale.US));
        A00();
        setAdChoiceIcon(c1990gi);
    }

    private void A00() {
        setOrientation(0);
        setPadding(XV.A0I, XV.A0I, XV.A0I, XV.A0I);
        setClipToPadding(false);
        setGravity(17);
        YB.A0N(this, -859190839);
        YB.A0E(XV.A0C, this);
    }

    private void setAdChoiceIcon(C1990gi c1990gi) {
        ImageView imageView = new ImageView(c1990gi);
        YB.A0K(imageView);
        imageView.setImageBitmap(this.A00);
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        imageView.setAdjustViewBounds(true);
        imageView.setLayoutParams(new LinearLayout.LayoutParams(-2, XV.A0U));
        addView(imageView);
    }
}
