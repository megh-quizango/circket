package com.google.android.gms.common.util;

import androidx.annotation.NonNull;
import androidx.compose.ui.graphics.vector.a;
import com.google.android.gms.common.annotation.KeepForSdk;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
@KeepForSdk
public class MapUtils {
    @KeepForSdk
    public static void writeStringMapToJson(@NonNull StringBuilder sb, @NonNull HashMap<String, String> map) {
        sb.append("{");
        boolean z10 = true;
        for (String str : map.keySet()) {
            if (!z10) {
                sb.append(",");
            }
            String str2 = map.get(str);
            a.z(sb, "\"", str, "\":");
            if (str2 == null) {
                sb.append("null");
            } else {
                a.z(sb, "\"", str2, "\"");
            }
            z10 = false;
        }
        sb.append("}");
    }
}
