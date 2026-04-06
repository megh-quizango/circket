package i5;

import com.onesignal.core.internal.http.impl.d;
import i9.e;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public interface c {
    Object delete(String str, d dVar, e<? super a> eVar);

    Object get(String str, d dVar, e<? super a> eVar);

    Object patch(String str, JSONObject jSONObject, d dVar, e<? super a> eVar);

    Object post(String str, JSONObject jSONObject, d dVar, e<? super a> eVar);

    Object put(String str, JSONObject jSONObject, d dVar, e<? super a> eVar);
}
