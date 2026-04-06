package com.nabinbhandari.android.permissions;

import android.app.Activity;
import android.content.Intent;
import android.util.Log;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class a {

    /* JADX INFO: renamed from: com.nabinbhandari.android.permissions.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static class C0153a implements Serializable {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public String f1701j = "Permissions Required";
        public String k = "Permissions Required";
    }

    public static void a(Activity activity, String[] strArr, String str, C0153a c0153a, s4.a aVar) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Collections.addAll(linkedHashSet, strArr);
        Iterator it = linkedHashSet.iterator();
        while (it.hasNext()) {
            if (activity.checkSelfPermission((String) it.next()) != 0) {
                PermissionsActivity.n = aVar;
                activity.startActivity(new Intent(activity, (Class<?>) PermissionsActivity.class).putExtra("permissions", new ArrayList(linkedHashSet)).putExtra("rationale", str).putExtra("options", c0153a));
                return;
            }
        }
        aVar.b();
        b("Permission(s) ".concat(PermissionsActivity.n == null ? "already granted." : "just granted from settings."));
        PermissionsActivity.n = null;
    }

    public static void b(String str) {
        Log.d("Permissions", str);
    }
}
