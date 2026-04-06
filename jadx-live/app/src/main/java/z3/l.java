package z3;

import a4.o;
import android.util.Log;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.ValueEventListener;
import com.livecricket.matchupdate.fastcricketscore.Activity.TournamentListActivity;
import com.livecricket.matchupdate.fastcricketscore.Models.MainModel;
import com.livecricket.matchupdate.fastcricketscore.Models.MatchModel;
import com.livecricket.matchupdate.fastcricketscore.Models.UrlModel;
import com.personal.sdk.AdConstValue;
import com.personal.sdk.Ad_SharedPref;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class l implements ValueEventListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ TournamentListActivity f4096a;

    public l(TournamentListActivity tournamentListActivity) {
        this.f4096a = tournamentListActivity;
    }

    @Override // com.google.firebase.database.ValueEventListener
    public final void onCancelled(DatabaseError databaseError) {
        this.f4096a.n.setVisibility(8);
    }

    @Override // com.google.firebase.database.ValueEventListener
    public final void onDataChange(DataSnapshot dataSnapshot) {
        boolean zExists = dataSnapshot.exists();
        TournamentListActivity tournamentListActivity = this.f4096a;
        if (!zExists) {
            tournamentListActivity.n.setVisibility(8);
            return;
        }
        MainModel mainModel = new MainModel();
        tournamentListActivity.l.setText((CharSequence) dataSnapshot.child("league_name").getValue(String.class));
        mainModel.setLeague_name((String) dataSnapshot.child("league_name").getValue(String.class));
        mainModel.setBanner((String) dataSnapshot.child("banner").getValue(String.class));
        Ad_SharedPref.putString(AdConstValue.Common_Streaming_Link, (String) dataSnapshot.child("Common_Streaming_Link").getValue(String.class));
        Ad_SharedPref.putString(AdConstValue.Image_Hide_Logo, (String) dataSnapshot.child("Image_Hide_Logo").getValue(String.class));
        Ad_SharedPref.putInteger(AdConstValue.App_Streaming_Player_Status, dataSnapshot.child("App_Streaming_Player_Status").getValue(Integer.class) != null ? (Integer) dataSnapshot.child("App_Streaming_Player_Status").getValue(Integer.class) : 0);
        Ad_SharedPref.putInteger(AdConstValue.App_Direct_TV_Mode, dataSnapshot.child("App_Direct_TV_Mode").getValue(Integer.class) != null ? (Integer) dataSnapshot.child("App_Direct_TV_Mode").getValue(Integer.class) : 0);
        Ad_SharedPref.putInteger(AdConstValue.Ads_CountDown, dataSnapshot.child("Ads_CountDown").getValue(Integer.class) != null ? (Integer) dataSnapshot.child("Ads_CountDown").getValue(Integer.class) : 0);
        Ad_SharedPref.putInteger(AdConstValue.Channel_Logo_Hide, dataSnapshot.child("Channel_Logo_Hide").getValue(Integer.class) != null ? (Integer) dataSnapshot.child("Channel_Logo_Hide").getValue(Integer.class) : 0);
        Ad_SharedPref.putInteger(AdConstValue.Channel_Logo_Hide_Bottom, dataSnapshot.child("Channel_Logo_Hide_Bottom").getValue(Integer.class) != null ? (Integer) dataSnapshot.child("Channel_Logo_Hide_Bottom").getValue(Integer.class) : 0);
        ArrayList arrayList = new ArrayList();
        for (DataSnapshot dataSnapshot2 : dataSnapshot.child("match").getChildren()) {
            MatchModel matchModel = new MatchModel();
            matchModel.setMatch_name((String) dataSnapshot2.child("match_name").getValue(String.class));
            matchModel.setTv_name((String) dataSnapshot2.child("tv_name").getValue(String.class));
            matchModel.setBanner((String) dataSnapshot2.child("banner").getValue(String.class));
            ArrayList arrayList2 = new ArrayList();
            for (DataSnapshot dataSnapshot3 : dataSnapshot2.child("urls").getChildren()) {
                UrlModel urlModel = new UrlModel();
                urlModel.setName((String) dataSnapshot3.child("name").getValue(String.class));
                urlModel.setLink((String) dataSnapshot3.child("link").getValue(String.class));
                urlModel.setHideLogo((String) dataSnapshot3.child("hide_logo").getValue(String.class));
                urlModel.setHideBottomLogo((String) dataSnapshot3.child("hide_logo_bottom").getValue(String.class));
                urlModel.setWeb((String) dataSnapshot3.child("web").getValue(String.class));
                urlModel.setBanner((String) dataSnapshot3.child("banner").getValue(String.class));
                urlModel.setRedirect(Boolean.TRUE.equals(dataSnapshot3.child("isRedirect").getValue(Boolean.class)));
                arrayList2.add(urlModel);
            }
            matchModel.setUrls(arrayList2);
            arrayList.add(matchModel);
        }
        mainModel.setMatch(arrayList);
        Log.e("Tiger", "onDataChange: " + arrayList.size());
        tournamentListActivity.n.setVisibility(8);
        tournamentListActivity.k = new o(tournamentListActivity, arrayList, (String) dataSnapshot.child("league_name").getValue(String.class));
        tournamentListActivity.f1598j.setAdapter(tournamentListActivity.k);
    }
}
