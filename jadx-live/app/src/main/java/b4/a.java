package b4;

import android.app.Dialog;
import android.view.View;
import android.widget.Toast;
import androidx.appcompat.view.menu.MenuItemImpl;
import com.google.android.material.R$string;
import com.google.android.material.datepicker.MaterialCalendar;
import com.google.android.material.internal.NavigationMenuItemView;
import com.livecricket.matchupdate.fastcricketscore.Activity.FantasyActivity;
import com.livecricket.matchupdate.fastcricketscore.Activity.PredictionListActivity;
import com.livecricket.matchupdate.fastcricketscore.Activity.PredictionViewActivity;
import com.livecricket.matchupdate.fastcricketscore.App_Query_Data.Activity.HomeCricActivity;
import com.livecricket.matchupdate.fastcricketscore.SplashExit.Extra_Country;
import com.livecricket.matchupdate.fastcricketscore.SplashExit.InApp_Purchase_Activity;
import com.livecricket.matchupdate.fastcricketscore.SplashExit.SelectPlayersActivity;
import com.livecricket.matchupdate.fastcricketscore.SplashExit.SelectTournamentActivity;
import com.personal.sdk.FlowManage;
import s2.o;
import s2.q;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class a implements View.OnClickListener {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f885j;
    public final /* synthetic */ Object k;

    public /* synthetic */ a(Object obj, int i10) {
        this.f885j = i10;
        this.k = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f885j) {
            case 0:
                ((HomeCricActivity) this.k).onBackPressed();
                break;
            case 1:
                MaterialCalendar materialCalendar = (MaterialCalendar) this.k;
                int i10 = materialCalendar.o;
                if (i10 == 2) {
                    materialCalendar.c(1);
                    materialCalendar.f1215r.announceForAccessibility(materialCalendar.getString(R$string.mtrl_picker_toggled_to_day_selection));
                } else if (i10 == 1) {
                    materialCalendar.c(2);
                    materialCalendar.f1214q.announceForAccessibility(materialCalendar.getString(R$string.mtrl_picker_toggled_to_year_selection));
                }
                break;
            case 2:
                Extra_Country extra_Country = (Extra_Country) this.k;
                if (!extra_Country.l.isEmpty()) {
                    FlowManage.showInterstitialView(extra_Country, new n4.a(extra_Country, 1));
                } else {
                    Toast.makeText(extra_Country, "Please choose your country..!!", 0).show();
                }
                break;
            case 3:
                FlowManage.showPrivacyPolicyLink((InApp_Purchase_Activity) this.k);
                break;
            case 4:
                SelectPlayersActivity selectPlayersActivity = (SelectPlayersActivity) this.k;
                if (!selectPlayersActivity.l.isEmpty()) {
                    FlowManage.showInterstitialView(selectPlayersActivity, new a4.g(this, 26));
                } else {
                    Toast.makeText(selectPlayersActivity, "Please choose your player..!!", 0).show();
                }
                break;
            case 5:
                SelectTournamentActivity selectTournamentActivity = (SelectTournamentActivity) this.k;
                if (!selectTournamentActivity.l.isEmpty()) {
                    FlowManage.showInterstitialView(selectTournamentActivity, new a4.g(this, 27));
                } else {
                    Toast.makeText(selectTournamentActivity, "Please choose your tournament..!!", 0).show();
                }
                break;
            case 6:
                ((Dialog) this.k).dismiss();
                break;
            case 7:
                NavigationMenuItemView navigationMenuItemView = (NavigationMenuItemView) view;
                o oVar = (o) this.k;
                q qVar = oVar.o;
                boolean z10 = true;
                if (qVar != null) {
                    qVar.c = true;
                }
                MenuItemImpl itemData = navigationMenuItemView.getItemData();
                boolean zPerformItemAction = oVar.m.performItemAction(itemData, oVar, 0);
                if (itemData != null && itemData.isCheckable() && zPerformItemAction) {
                    oVar.o.b(itemData);
                } else {
                    z10 = false;
                }
                q qVar2 = oVar.o;
                if (qVar2 != null) {
                    qVar2.c = false;
                }
                if (z10) {
                    oVar.updateMenuView(false);
                }
                break;
            case 8:
                MenuItemImpl itemData2 = ((v2.f) view).getItemData();
                v2.j jVar = (v2.j) this.k;
                boolean zPerformItemAction2 = jVar.V.f3852a.performItemAction(itemData2, jVar.U, 0);
                if (itemData2 != null && itemData2.isCheckable()) {
                    if (!zPerformItemAction2 || itemData2.isChecked()) {
                        jVar.setCheckedItem(itemData2);
                    }
                    break;
                }
                break;
            case 9:
                ((FantasyActivity) this.k).onBackPressed();
                break;
            case 10:
                ((PredictionListActivity) this.k).onBackPressed();
                break;
            default:
                ((PredictionViewActivity) this.k).onBackPressed();
                break;
        }
    }
}
