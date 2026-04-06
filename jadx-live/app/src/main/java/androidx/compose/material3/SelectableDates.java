package androidx.compose.material3;

import androidx.compose.runtime.Stable;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@Stable
@ExperimentalMaterial3Api
public interface SelectableDates {
    default boolean isSelectableDate(long j10) {
        return true;
    }

    default boolean isSelectableYear(int i10) {
        return true;
    }
}
