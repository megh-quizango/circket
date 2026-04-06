package androidx.work;

import android.content.Context;
import androidx.annotation.NonNull;
import java.util.UUID;
import u3.f0;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public interface ProgressUpdater {
    @NonNull
    f0 updateProgress(@NonNull Context context, @NonNull UUID uuid, @NonNull Data data);
}
