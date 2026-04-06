package s4;

import android.content.Context;
import android.widget.Toast;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public abstract class a {
    public void a(Context context, ArrayList arrayList) {
        StringBuilder sb = new StringBuilder("Denied:");
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            sb.append(" ");
            sb.append((String) obj);
        }
        com.nabinbhandari.android.permissions.a.b(sb.toString());
        Toast.makeText(context, "Permission Denied.", 0).show();
    }

    public abstract void b();
}
