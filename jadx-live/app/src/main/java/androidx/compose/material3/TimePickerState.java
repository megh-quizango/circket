package androidx.compose.material3;

import androidx.annotation.IntRange;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@ExperimentalMaterial3Api
public interface TimePickerState {
    @IntRange(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_LONG, to = 23)
    int getHour();

    @IntRange(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_LONG, to = 59)
    int getMinute();

    /* JADX INFO: renamed from: getSelection-yecRtBI */
    int mo1494getSelectionyecRtBI();

    boolean is24hour();

    boolean isAfternoon();

    void set24hour(boolean z10);

    void setAfternoon(boolean z10);

    void setHour(@IntRange(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_LONG, to = 23) int i10);

    void setMinute(@IntRange(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_LONG, to = 59) int i10);

    /* JADX INFO: renamed from: setSelection-6_8s6DQ */
    void mo1495setSelection6_8s6DQ(int i10);
}
