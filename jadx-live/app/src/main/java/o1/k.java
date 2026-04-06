package o1;

import android.content.Context;
import com.google.android.datatransport.cct.CctBackendFactory;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class k implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d0.c f2730a;
    public final i b;
    public final HashMap c;

    public k(Context context, i iVar) {
        d0.c cVar = new d0.c(context);
        this.c = new HashMap();
        this.f2730a = cVar;
        this.b = iVar;
    }

    public final synchronized m a(String str) {
        if (this.c.containsKey(str)) {
            return (m) this.c.get(str);
        }
        CctBackendFactory cctBackendFactoryH = this.f2730a.h(str);
        if (cctBackendFactoryH == null) {
            return null;
        }
        i iVar = this.b;
        m mVarCreate = cctBackendFactoryH.create(new d(iVar.f2728a, iVar.b, iVar.c, str));
        this.c.put(str, mVarCreate);
        return mVarCreate;
    }
}
