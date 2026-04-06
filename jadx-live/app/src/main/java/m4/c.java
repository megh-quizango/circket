package m4;

import com.livecricket.matchupdate.fastcricketscore.App_Query_Data.Fragment.summary.FragmentSummary;
import retrofit2.Call;
import retrofit2.Callback;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class c implements Callback {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ FragmentSummary f2635j;

    public /* synthetic */ c(FragmentSummary fragmentSummary) {
        this.f2635j = fragmentSummary;
    }

    public void a() {
        FragmentSummary fragmentSummary = this.f2635j;
        if (fragmentSummary.getActivity() == null || fragmentSummary.getActivity().isDestroyed()) {
            return;
        }
        fragmentSummary.d();
    }

    @Override // retrofit2.Callback
    public void onFailure(Call call, Throwable th) {
        q4.d dVar = this.f2635j.m;
        if (dVar != null) {
            dVar.k.setVisibility(8);
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(40:8|(1:10)(1:11)|12|(1:19)(1:18)|20|(3:22|183|23)(1:27)|28|(1:30)(1:31)|32|(1:34)(1:35)|36|(1:38)(1:39)|40|(1:42)(1:43)|44|(1:46)(1:47)|48|(1:50)(1:51)|52|(1:54)|55|(1:57)|58|(1:60)(1:61)|62|(1:64)(1:65)|66|(2:73|(1:117)(9:77|(3:79|(6:81|(1:83)|84|(1:86)(1:87)|88|192)(6:89|(1:91)|92|(1:94)(1:95)|96|191)|97)|190|98|(1:100)|101|(2:105|(2:106|(2:109|(2:194|111)(1:112))(1:193)))(0)|113|(1:115)(1:116)))(1:72)|118|(1:120)(11:122|(0)(2:126|(1:128))|129|(1:131)|132|181|133|137|(1:139)(1:140)|141|(10:145|(7:147|(3:149|(1:151)|152)|153|(3:155|(1:157)|158)|159|(1:188)(5:185|161|(1:163)|164|189)|187)|186|165|(1:167)(1:168)|169|(1:171)(1:172)|173|(1:175)|176))|121|129|(0)|132|181|133|137|(0)(0)|141|(11:143|145|(0)|186|165|(0)(0)|169|(0)(0)|173|(0)|176)) */
    /* JADX WARN: Code restructure failed: missing block: B:135:0x06e3, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:136:0x06e4, code lost:
    
        r0.printStackTrace();
        r0 = "";
     */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0679  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x070d  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x070f  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x078a  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x081e  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0820  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0835  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0837  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x084c  */
    @Override // retrofit2.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onResponse(retrofit2.Call r19, retrofit2.Response r20) {
        /*
            Method dump skipped, instruction units count: 2147
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: m4.c.onResponse(retrofit2.Call, retrofit2.Response):void");
    }
}
