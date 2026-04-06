package g3;

import android.view.View;
import android.widget.AdapterView;
import androidx.appcompat.widget.ListPopupWindow;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class u implements AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ w f2165j;

    public u(w wVar) {
        this.f2165j = wVar;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i10, long j10) {
        w wVar = this.f2165j;
        ListPopupWindow listPopupWindow = wVar.f2167j;
        wVar.setText(wVar.convertSelectionToString(i10 < 0 ? listPopupWindow.getSelectedItem() : wVar.getAdapter().getItem(i10)), false);
        AdapterView.OnItemClickListener onItemClickListener = wVar.getOnItemClickListener();
        if (onItemClickListener != null) {
            if (view == null || i10 < 0) {
                view = listPopupWindow.getSelectedView();
                i10 = listPopupWindow.getSelectedItemPosition();
                j10 = listPopupWindow.getSelectedItemId();
            }
            onItemClickListener.onItemClick(listPopupWindow.getListView(), view, i10, j10);
        }
        listPopupWindow.dismiss();
    }
}
