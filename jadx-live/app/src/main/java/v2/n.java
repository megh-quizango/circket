package v2;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.annotation.StyleRes;
import androidx.appcompat.view.menu.MenuItemImpl;
import androidx.core.widget.TextViewCompat;
import com.google.android.material.R$id;
import com.google.android.material.R$layout;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class n extends FrameLayout implements i {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final TextView f3876j;
    public boolean k;
    public boolean l;
    public MenuItemImpl m;
    public ColorStateList n;

    public n(Context context) {
        super(context);
        LayoutInflater.from(context).inflate(R$layout.m3_navigation_menu_subheader, (ViewGroup) this, true);
        this.f3876j = (TextView) findViewById(R$id.navigation_menu_subheader_label);
    }

    public final void a() {
        MenuItemImpl menuItemImpl = this.m;
        if (menuItemImpl != null) {
            setVisibility((!menuItemImpl.isVisible() || (!this.k && this.l)) ? 8 : 0);
        }
    }

    @Override // androidx.appcompat.view.menu.MenuView.ItemView
    @Nullable
    public MenuItemImpl getItemData() {
        return this.m;
    }

    @Override // androidx.appcompat.view.menu.MenuView.ItemView
    public final void initialize(MenuItemImpl menuItemImpl, int i10) {
        this.m = menuItemImpl;
        menuItemImpl.setCheckable(false);
        this.f3876j.setText(menuItemImpl.getTitle());
        a();
    }

    @Override // androidx.appcompat.view.menu.MenuView.ItemView
    public final boolean prefersCondensedTitle() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.MenuView.ItemView
    public void setCheckable(boolean z10) {
    }

    @Override // androidx.appcompat.view.menu.MenuView.ItemView
    public void setChecked(boolean z10) {
    }

    @Override // android.view.View, androidx.appcompat.view.menu.MenuView.ItemView
    public void setEnabled(boolean z10) {
    }

    @Override // v2.i
    public void setExpanded(boolean z10) {
        this.k = z10;
        a();
    }

    @Override // androidx.appcompat.view.menu.MenuView.ItemView
    public void setIcon(@Nullable Drawable drawable) {
    }

    @Override // v2.i
    public void setOnlyShowWhenExpanded(boolean z10) {
        this.l = z10;
        a();
    }

    @Override // androidx.appcompat.view.menu.MenuView.ItemView
    public final void setShortcut(boolean z10, char c) {
    }

    public void setTextAppearance(@StyleRes int i10) {
        TextView textView = this.f3876j;
        TextViewCompat.setTextAppearance(textView, i10);
        ColorStateList colorStateList = this.n;
        if (colorStateList != null) {
            textView.setTextColor(colorStateList);
        }
    }

    public void setTextColor(@Nullable ColorStateList colorStateList) {
        this.n = colorStateList;
        if (colorStateList != null) {
            this.f3876j.setTextColor(colorStateList);
        }
    }

    @Override // androidx.appcompat.view.menu.MenuView.ItemView
    public void setTitle(@Nullable CharSequence charSequence) {
    }

    @Override // androidx.appcompat.view.menu.MenuView.ItemView
    public final boolean showsIcon() {
        return false;
    }
}
