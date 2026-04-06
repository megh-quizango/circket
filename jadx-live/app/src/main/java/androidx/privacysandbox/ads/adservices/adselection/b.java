package androidx.privacysandbox.ads.adservices.adselection;

import android.adservices.adselection.GetAdSelectionDataRequest;
import android.adservices.adselection.PersistAdSelectionResultRequest;
import android.adservices.adselection.ReportEventRequest;
import android.adservices.adselection.UpdateAdCounterHistogramRequest;
import android.adservices.common.AdFilters;
import android.adservices.common.AdTechIdentifier;
import android.adservices.common.FrequencyCapFilters;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class b {
    public static /* synthetic */ void B() {
    }

    public static /* synthetic */ GetAdSelectionDataRequest.Builder a() {
        return new GetAdSelectionDataRequest.Builder();
    }

    public static /* synthetic */ PersistAdSelectionResultRequest.Builder e() {
        return new PersistAdSelectionResultRequest.Builder();
    }

    public static /* synthetic */ ReportEventRequest.Builder j(long j10, String str, String str2, int i10) {
        return new ReportEventRequest.Builder(j10, str, str2, i10);
    }

    public static /* synthetic */ android.adservices.adselection.ReportImpressionRequest m(long j10) {
        return new android.adservices.adselection.ReportImpressionRequest(j10);
    }

    public static /* synthetic */ UpdateAdCounterHistogramRequest.Builder n(long j10, int i10, AdTechIdentifier adTechIdentifier) {
        return new UpdateAdCounterHistogramRequest.Builder(j10, i10, adTechIdentifier);
    }

    public static /* synthetic */ AdFilters.Builder s() {
        return new AdFilters.Builder();
    }

    public static /* synthetic */ FrequencyCapFilters.Builder v() {
        return new FrequencyCapFilters.Builder();
    }

    public static /* synthetic */ void y() {
    }
}
