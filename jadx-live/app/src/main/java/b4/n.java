package b4;

import com.livecricket.matchupdate.fastcricketscore.App_Query_Data.Activity.StandingsActivity;
import com.livecricket.matchupdate.fastcricketscore.App_Query_Data.ModelData.standings.Standing;
import com.livecricket.matchupdate.fastcricketscore.App_Query_Data.ModelData.standings.StandingsFlag;
import com.livecricket.matchupdate.fastcricketscore.App_Query_Data.ModelData.standings.StandingsMain;
import com.personal.sdk.MyCallback;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.Map;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class n implements Callback, MyCallback {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ StandingsActivity f896j;

    public /* synthetic */ n(StandingsActivity standingsActivity) {
        this.f896j = standingsActivity;
    }

    @Override // com.personal.sdk.MyCallback
    public void callbackCall() {
        this.f896j.finish();
    }

    @Override // retrofit2.Callback
    public void onFailure(Call call, Throwable th) {
        StandingsActivity standingsActivity = this.f896j;
        standingsActivity.f1634r.m.setVisibility(8);
        standingsActivity.f1634r.n.setVisibility(0);
    }

    @Override // retrofit2.Callback
    public void onResponse(Call call, Response response) {
        StandingsActivity standingsActivity = this.f896j;
        standingsActivity.f1634r.m.setVisibility(8);
        int i10 = 0;
        if (!response.isSuccessful() || response.body() == null) {
            standingsActivity.f1634r.n.setVisibility(0);
            return;
        }
        StandingsMain standingsMain = (StandingsMain) response.body();
        if (standingsMain.getStandings() == null || standingsMain.getStandings().isEmpty()) {
            standingsActivity.f1634r.p.setVisibility(8);
            standingsActivity.f1634r.o.setVisibility(0);
            return;
        }
        standingsActivity.f1634r.p.setVisibility(0);
        standingsActivity.f1634r.o.setVisibility(8);
        StandingsFlag standingsFlag = standingsMain.getStandingsFlag();
        standingsActivity.f1634r.f2935u.setVisibility(standingsFlag.getHasPlayed().booleanValue() ? 0 : 8);
        standingsActivity.f1634r.f2940z.setVisibility(standingsFlag.getHasWon().booleanValue() ? 0 : 8);
        standingsActivity.f1634r.f2934t.setVisibility(standingsFlag.getHasLost().booleanValue() ? 0 : 8);
        standingsActivity.f1634r.f2939y.setVisibility(standingsFlag.getHasTied().booleanValue() ? 0 : 8);
        standingsActivity.f1634r.f2933s.setVisibility(standingsFlag.getHasDrawn().booleanValue() ? 0 : 8);
        standingsActivity.f1634r.f2937w.setVisibility(standingsFlag.getHasNoResult().booleanValue() ? 0 : 8);
        standingsActivity.f1634r.f2932r.setVisibility(standingsFlag.getHasBonus().booleanValue() ? 0 : 8);
        standingsActivity.f1634r.f2938x.setVisibility(standingsFlag.getHasPoints().booleanValue() ? 0 : 8);
        standingsActivity.f1634r.f2936v.setVisibility(standingsFlag.getHasNetRunRate().booleanValue() ? 0 : 8);
        h4.c cVar = standingsActivity.o;
        ArrayList<Standing> standings = standingsMain.getStandings();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int size = standings.size();
        int i11 = 0;
        while (i11 < size) {
            Standing standing = standings.get(i11);
            i11++;
            Standing standing2 = standing;
            String groupingKey = standing2.getGroupingKey();
            if (!linkedHashMap.containsKey(groupingKey)) {
                linkedHashMap.put(groupingKey, new ArrayList());
            }
            ((ArrayList) linkedHashMap.get(groupingKey)).add(standing2);
        }
        ArrayList arrayList = new ArrayList(linkedHashMap.entrySet());
        Collections.sort(arrayList, Comparator.comparing(new m()));
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        int size2 = arrayList.size();
        while (i10 < size2) {
            Object obj = arrayList.get(i10);
            i10++;
            Map.Entry entry = (Map.Entry) obj;
            linkedHashMap2.put((String) entry.getKey(), (ArrayList) entry.getValue());
        }
        ArrayList arrayList2 = new ArrayList();
        for (Map.Entry entry2 : linkedHashMap2.entrySet()) {
            Standing standing3 = new Standing();
            standing3.setGroup(true);
            standing3.setGroupName((String) entry2.getKey());
            arrayList2.add(standing3);
            arrayList2.addAll((Collection) entry2.getValue());
        }
        cVar.b = standingsMain.getStandingsFlag();
        cVar.f2231a = arrayList2;
        cVar.notifyDataSetChanged();
    }
}
