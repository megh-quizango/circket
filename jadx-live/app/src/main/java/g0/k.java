package g0;

import android.text.TextUtils;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f2072a;
    public final JSONObject b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;
    public final ArrayList h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ArrayList f2073i;

    public k(String str) throws JSONException {
        this.f2072a = str;
        JSONObject jSONObject = new JSONObject(str);
        this.b = jSONObject;
        String strOptString = jSONObject.optString("productId");
        this.c = strOptString;
        String strOptString2 = jSONObject.optString("type");
        this.d = strOptString2;
        if (TextUtils.isEmpty(strOptString)) {
            throw new IllegalArgumentException("Product id cannot be empty.");
        }
        if (TextUtils.isEmpty(strOptString2)) {
            throw new IllegalArgumentException("Product type cannot be empty.");
        }
        this.e = jSONObject.optString("title");
        jSONObject.optString("name");
        jSONObject.optString("description");
        jSONObject.optString("packageDisplayName");
        jSONObject.optString("iconUrl");
        this.f = jSONObject.optString("skuDetailsToken");
        this.g = jSONObject.optString("serializedDocid");
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("subscriptionOfferDetails");
        if (jSONArrayOptJSONArray != null) {
            ArrayList arrayList = new ArrayList();
            for (int i10 = 0; i10 < jSONArrayOptJSONArray.length(); i10++) {
                JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i10);
                b4.c cVar = new b4.c(9);
                jSONObject2.optString("basePlanId");
                jSONObject2.optString("offerId").getClass();
                jSONObject2.getString("offerIdToken");
                JSONArray jSONArray = jSONObject2.getJSONArray("pricingPhases");
                ArrayList arrayList2 = new ArrayList();
                if (jSONArray != null) {
                    for (int i11 = 0; i11 < jSONArray.length(); i11++) {
                        JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i11);
                        if (jSONObjectOptJSONObject != null) {
                            arrayList2.add(new b4.c(jSONObjectOptJSONObject));
                        }
                    }
                }
                JSONObject jSONObjectOptJSONObject2 = jSONObject2.optJSONObject("installmentPlanDetails");
                if (jSONObjectOptJSONObject2 != null) {
                    jSONObjectOptJSONObject2.getInt("commitmentPaymentsCount");
                    jSONObjectOptJSONObject2.optInt("subsequentCommitmentPaymentsCount");
                }
                JSONObject jSONObjectOptJSONObject3 = jSONObject2.optJSONObject("transitionPlanDetails");
                if (jSONObjectOptJSONObject3 != null) {
                    jSONObjectOptJSONObject3.getString("productId");
                    jSONObjectOptJSONObject3.optString("title");
                    jSONObjectOptJSONObject3.optString("name");
                    jSONObjectOptJSONObject3.optString("description");
                    jSONObjectOptJSONObject3.optString("basePlanId");
                    JSONObject jSONObjectOptJSONObject4 = jSONObjectOptJSONObject3.optJSONObject("pricingPhase");
                    if (jSONObjectOptJSONObject4 != null) {
                        jSONObjectOptJSONObject4.optString("billingPeriod");
                        jSONObjectOptJSONObject4.optString("priceCurrencyCode");
                        jSONObjectOptJSONObject4.optString("formattedPrice");
                        jSONObjectOptJSONObject4.optLong("priceAmountMicros");
                        jSONObjectOptJSONObject4.optInt("recurrenceMode");
                        jSONObjectOptJSONObject4.optInt("billingCycleCount");
                    }
                }
                ArrayList arrayList3 = new ArrayList();
                JSONArray jSONArrayOptJSONArray2 = jSONObject2.optJSONArray("offerTags");
                if (jSONArrayOptJSONArray2 != null) {
                    for (int i12 = 0; i12 < jSONArrayOptJSONArray2.length(); i12++) {
                        arrayList3.add(jSONArrayOptJSONArray2.getString(i12));
                    }
                }
                arrayList.add(cVar);
            }
            this.h = arrayList;
        } else {
            this.h = (strOptString2.equals("subs") || strOptString2.equals("play_pass_subs")) ? new ArrayList() : null;
        }
        JSONObject jSONObjectOptJSONObject5 = this.b.optJSONObject("oneTimePurchaseOfferDetails");
        JSONArray jSONArrayOptJSONArray3 = this.b.optJSONArray("oneTimePurchaseOfferDetailsList");
        ArrayList arrayList4 = new ArrayList();
        if (jSONArrayOptJSONArray3 != null) {
            for (int i13 = 0; i13 < jSONArrayOptJSONArray3.length(); i13++) {
                arrayList4.add(new j(jSONArrayOptJSONArray3.getJSONObject(i13)));
            }
            this.f2073i = arrayList4;
            return;
        }
        if (jSONObjectOptJSONObject5 == null) {
            this.f2073i = null;
        } else {
            arrayList4.add(new j(jSONObjectOptJSONObject5));
            this.f2073i = arrayList4;
        }
    }

    public final j a() {
        ArrayList arrayList = this.f2073i;
        if (arrayList == null || arrayList.isEmpty()) {
            return null;
        }
        return (j) arrayList.get(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof k) {
            return TextUtils.equals(this.f2072a, ((k) obj).f2072a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f2072a.hashCode();
    }

    public final String toString() {
        String string = this.b.toString();
        String strValueOf = String.valueOf(this.h);
        StringBuilder sb = new StringBuilder("ProductDetails{jsonString='");
        androidx.compose.ui.graphics.vector.a.A(sb, this.f2072a, "', parsedJson=", string, ", productId='");
        sb.append(this.c);
        sb.append("', productType='");
        sb.append(this.d);
        sb.append("', title='");
        sb.append(this.e);
        sb.append("', productDetailsToken='");
        return androidx.compose.ui.graphics.vector.a.o(sb, this.f, "', subscriptionOfferDetails=", strValueOf, "}");
    }
}
