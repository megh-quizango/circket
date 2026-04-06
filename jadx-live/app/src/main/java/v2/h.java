package v2;

import android.view.MenuItem;
import android.view.SubMenu;
import androidx.appcompat.view.menu.MenuBuilder;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MenuBuilder f3852a;
    public int c = 0;
    public int d = 0;
    public int e = 0;
    public final ArrayList b = new ArrayList();

    public h(MenuBuilder menuBuilder) {
        this.f3852a = menuBuilder;
        b();
    }

    public final MenuItem a(int i10) {
        return (MenuItem) this.b.get(i10);
    }

    public final void b() {
        ArrayList arrayList = this.b;
        arrayList.clear();
        this.c = 0;
        this.d = 0;
        this.e = 0;
        int i10 = 0;
        while (true) {
            MenuBuilder menuBuilder = this.f3852a;
            if (i10 >= menuBuilder.size()) {
                break;
            }
            MenuItem item = menuBuilder.getItem(i10);
            if (item.hasSubMenu()) {
                if (!arrayList.isEmpty() && !(androidx.compose.ui.graphics.vector.a.g(arrayList, 1) instanceof a) && item.isVisible()) {
                    arrayList.add(new a());
                }
                arrayList.add(item);
                SubMenu subMenu = item.getSubMenu();
                for (int i11 = 0; i11 < subMenu.size(); i11++) {
                    MenuItem item2 = subMenu.getItem(i11);
                    if (!item.isVisible()) {
                        item2.setVisible(false);
                    }
                    arrayList.add(item2);
                    this.c++;
                    if (item2.isVisible()) {
                        this.d++;
                    }
                }
                arrayList.add(new a());
            } else {
                arrayList.add(item);
                this.c++;
                if (item.isVisible()) {
                    this.d++;
                    this.e++;
                }
            }
            i10++;
        }
        if (arrayList.isEmpty() || !(androidx.compose.ui.graphics.vector.a.g(arrayList, 1) instanceof a)) {
            return;
        }
        arrayList.remove(arrayList.size() - 1);
    }
}
