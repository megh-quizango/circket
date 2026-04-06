package v2;

import android.content.Context;
import android.view.MenuItem;
import android.view.SubMenu;
import androidx.annotation.NonNull;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.appcompat.view.menu.MenuItemImpl;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class g extends MenuBuilder {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Class f3851a;
    public final int b;
    public final boolean c;

    public g(@NonNull Context context, @NonNull Class<?> cls, int i10, boolean z10) {
        super(context);
        this.f3851a = cls;
        this.b = i10;
        this.c = z10;
    }

    @Override // androidx.appcompat.view.menu.MenuBuilder
    public final MenuItem addInternal(int i10, int i11, int i12, CharSequence charSequence) {
        int size = size() + 1;
        int i13 = this.b;
        if (size <= i13) {
            stopDispatchingItemsChanged();
            MenuItem menuItemAddInternal = super.addInternal(i10, i11, i12, charSequence);
            startDispatchingItemsChanged();
            return menuItemAddInternal;
        }
        String simpleName = this.f3851a.getSimpleName();
        StringBuilder sb = new StringBuilder("Maximum number of items supported by ");
        sb.append(simpleName);
        sb.append(" is ");
        sb.append(i13);
        sb.append(". Limit can be checked with ");
        throw new IllegalArgumentException(androidx.compose.foundation.b.w(sb, simpleName, "#getMaxItemCount()"));
    }

    @Override // androidx.appcompat.view.menu.MenuBuilder, android.view.Menu
    public final SubMenu addSubMenu(int i10, int i11, int i12, CharSequence charSequence) {
        if (!this.c) {
            throw new UnsupportedOperationException(this.f3851a.getSimpleName().concat(" does not support submenus"));
        }
        MenuItemImpl menuItemImpl = (MenuItemImpl) addInternal(i10, i11, i12, charSequence);
        m mVar = new m(getContext(), this, menuItemImpl);
        menuItemImpl.setSubMenu(mVar);
        return mVar;
    }
}
