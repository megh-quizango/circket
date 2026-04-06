package androidx.media3.common;

import android.view.View;
import androidx.core.view.accessibility.AccessibilityViewCommand;
import androidx.media3.common.Player;
import androidx.media3.common.SimpleBasePlayer;
import androidx.media3.common.util.ListenerSet;
import com.google.android.material.sidesheet.SideSheetBehavior;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class i implements ListenerSet.Event, AccessibilityViewCommand {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f549j;
    public final /* synthetic */ int k;
    public final /* synthetic */ Object l;

    public /* synthetic */ i(Object obj, int i10, int i11) {
        this.f549j = i11;
        this.l = obj;
        this.k = i10;
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public void invoke(Object obj) {
        switch (this.f549j) {
            case 0:
                ((Player.Listener) obj).onMediaItemTransition((MediaItem) this.l, this.k);
                break;
            default:
                SimpleBasePlayer.lambda$updateStateAndInformListeners$34((SimpleBasePlayer.State) this.l, this.k, (Player.Listener) obj);
                break;
        }
    }

    @Override // androidx.core.view.accessibility.AccessibilityViewCommand
    public boolean perform(View view, AccessibilityViewCommand.CommandArguments commandArguments) {
        SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) this.l;
        int i10 = SideSheetBehavior.G;
        sideSheetBehavior.e(this.k);
        return true;
    }
}
