package f3;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.widget.TintTypedArray;
import com.google.android.material.R$styleable;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class b extends View {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final CharSequence f2010j;
    public final Drawable k;
    public final int l;

    public b(Context context) {
        this(context, null);
    }

    public b(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TintTypedArray tintTypedArrayObtainStyledAttributes = TintTypedArray.obtainStyledAttributes(context, attributeSet, R$styleable.TabItem);
        this.f2010j = tintTypedArrayObtainStyledAttributes.getText(R$styleable.TabItem_android_text);
        this.k = tintTypedArrayObtainStyledAttributes.getDrawable(R$styleable.TabItem_android_icon);
        this.l = tintTypedArrayObtainStyledAttributes.getResourceId(R$styleable.TabItem_android_layout, 0);
        tintTypedArrayObtainStyledAttributes.recycle();
    }
}
