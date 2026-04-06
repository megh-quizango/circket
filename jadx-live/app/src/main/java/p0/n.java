package p0;

import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import android.util.Log;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class n implements d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2801a = 0;
    public final Context b;
    public final Object c;

    public n(Context context, n1.n nVar) {
        this.b = context.getApplicationContext();
        this.c = nVar;
    }

    @Override // p0.d0
    public final boolean a(Object obj) {
        switch (this.f2801a) {
            case 0:
                return true;
            default:
                Uri uri = (Uri) obj;
                return "android.resource".equals(uri.getScheme()) && this.b.getPackageName().equals(uri.getAuthority());
        }
    }

    @Override // p0.d0
    public final c0 b(Object obj, int i10, int i11, j0.j jVar) {
        switch (this.f2801a) {
            case 0:
                Integer num = (Integer) obj;
                Resources.Theme theme = (Resources.Theme) jVar.c(u0.d.b);
                return new c0(new e1.d(num), new m(theme, theme != null ? theme.getResources() : this.b.getResources(), (n1.n) this.c, num.intValue()));
            default:
                Uri uri = (Uri) obj;
                d0 d0Var = (d0) this.c;
                List<String> pathSegments = uri.getPathSegments();
                c0 c0VarB = null;
                if (pathSegments.size() == 1) {
                    try {
                        int i12 = Integer.parseInt(uri.getPathSegments().get(0));
                        if (i12 != 0) {
                            c0VarB = d0Var.b(Integer.valueOf(i12), i10, i11, jVar);
                        } else if (Log.isLoggable("ResourceUriLoader", 5)) {
                            Log.w("ResourceUriLoader", "Failed to parse a valid non-0 resource id from: " + uri);
                        }
                        return c0VarB;
                    } catch (NumberFormatException e) {
                        if (!Log.isLoggable("ResourceUriLoader", 5)) {
                            return c0VarB;
                        }
                        Log.w("ResourceUriLoader", "Failed to parse resource id from: " + uri, e);
                        return c0VarB;
                    }
                }
                if (pathSegments.size() != 2) {
                    if (!Log.isLoggable("ResourceUriLoader", 5)) {
                        return null;
                    }
                    Log.w("ResourceUriLoader", "Failed to parse resource uri: " + uri);
                    return null;
                }
                List<String> pathSegments2 = uri.getPathSegments();
                String str = pathSegments2.get(0);
                String str2 = pathSegments2.get(1);
                Context context = this.b;
                int identifier = context.getResources().getIdentifier(str2, str, context.getPackageName());
                if (identifier != 0) {
                    return d0Var.b(Integer.valueOf(identifier), i10, i11, jVar);
                }
                if (!Log.isLoggable("ResourceUriLoader", 5)) {
                    return null;
                }
                Log.w("ResourceUriLoader", "Failed to find resource id for: " + uri);
                return null;
        }
    }

    public n(Context context, d0 d0Var) {
        this.b = context.getApplicationContext();
        this.c = d0Var;
    }
}
