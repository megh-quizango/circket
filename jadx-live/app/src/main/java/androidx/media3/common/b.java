package androidx.media3.common;

import android.os.Bundle;
import android.util.Pair;
import androidx.media3.common.MediaItem;
import androidx.media3.common.Timeline;
import androidx.media3.common.Tracks;
import androidx.media3.common.audio.DefaultGainProvider;
import androidx.media3.common.text.Cue;
import androidx.media3.common.text.CueGroup;
import androidx.media3.extractor.mp4.Mp4Extractor;
import androidx.media3.extractor.mp4.Track;
import java.util.Collection;
import java.util.Iterator;
import java.util.Objects;
import p3.d2;
import p3.e1;
import p3.f1;
import p3.f2;
import p3.g1;
import p3.g2;
import p3.i1;
import p3.q2;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class b implements o3.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f543a;

    public /* synthetic */ b(int i10) {
        this.f543a = i10;
    }

    @Override // o3.l
    public final Object apply(Object obj) {
        boolean z10 = true;
        switch (this.f543a) {
            case 0:
                return ((Label) obj).toBundle();
            case 1:
                return Label.fromBundle((Bundle) obj);
            case 2:
                return Format.lambda$toLogString$0((Label) obj);
            case 3:
                return ((StreamKey) obj).toBundle();
            case 4:
                return ((MediaItem.SubtitleConfiguration) obj).toBundle();
            case 5:
                return StreamKey.fromBundle((Bundle) obj);
            case 6:
                return MediaItem.SubtitleConfiguration.fromBundle((Bundle) obj);
            case 7:
                return Timeline.Window.fromBundle((Bundle) obj);
            case 8:
                return Timeline.Period.fromBundle((Bundle) obj);
            case 9:
                return Format.fromBundle((Bundle) obj);
            case 10:
                return ((TrackSelectionOverride) obj).toBundle();
            case 11:
                return TrackSelectionOverride.fromBundle((Bundle) obj);
            case 12:
                return ((Tracks.Group) obj).toBundle();
            case 13:
                return Tracks.Group.fromBundle((Bundle) obj);
            case 14:
                return DefaultGainProvider.Builder.lambda$new$0((Pair) obj);
            case 15:
                return CueGroup.lambda$static$0((Cue) obj);
            case 16:
                return Cue.fromBundle((Bundle) obj);
            case 17:
                return ((Cue) obj).toBinderBasedBundle();
            case 18:
                return Mp4Extractor.lambda$processMoovAtom$2((Track) obj);
            case 19:
                String str = (String) obj;
                o3.b bVar = s3.a.g;
                bVar.getClass();
                int length = str.length() - 1;
                while (true) {
                    if (length >= 0) {
                        if (bVar.c(str.charAt(length))) {
                            length--;
                        } else {
                            z10 = false;
                        }
                    }
                }
                if (z10 && !str.isEmpty()) {
                    return str;
                }
                StringBuilder sb = new StringBuilder(str.length() + 16);
                sb.append('\"');
                while (i < str.length()) {
                    char cCharAt = str.charAt(i);
                    if (cCharAt == '\r' || cCharAt == '\\' || cCharAt == '\"') {
                        sb.append('\\');
                    }
                    sb.append(cCharAt);
                    i++;
                }
                sb.append('\"');
                return sb.toString();
            default:
                Collection collection = (Collection) obj;
                int i10 = g1.m;
                if (collection instanceof g1) {
                    return (g1) collection;
                }
                boolean z11 = collection instanceof d2;
                e1 e1Var = new e1(z11 ? ((f1) ((q2) ((d2) collection)).h()).size() : 11);
                Objects.requireNonNull(e1Var.f2835a);
                if (z11) {
                    d2 d2Var = (d2) collection;
                    g2 g2Var = d2Var instanceof q2 ? ((q2) d2Var).n : null;
                    if (g2Var != null) {
                        g2 g2Var2 = e1Var.f2835a;
                        g2Var2.a(Math.max(g2Var2.c, g2Var.c));
                        i = g2Var.c == 0 ? -1 : 0;
                        while (i >= 0) {
                            com.bumptech.glide.d.t(i, g2Var.c);
                            Object obj2 = g2Var.f2841a[i];
                            com.bumptech.glide.d.t(i, g2Var.c);
                            e1Var.c(g2Var.b[i], obj2);
                            i++;
                            if (i >= g2Var.c) {
                                i = -1;
                            }
                        }
                    } else {
                        g1 g1Var = (g1) d2Var;
                        i1 i1VarI = g1Var.i();
                        g2 g2Var3 = e1Var.f2835a;
                        g2Var3.a(Math.max(g2Var3.c, i1VarI.size()));
                        for (f2 f2Var : g1Var.i()) {
                            e1Var.c(f2Var.a(), f2Var.f2839a);
                        }
                    }
                } else {
                    Iterator it = collection.iterator();
                    while (it.hasNext()) {
                        e1Var.a(it.next());
                    }
                }
                Objects.requireNonNull(e1Var.f2835a);
                if (e1Var.f2835a.c == 0) {
                    return q2.f2851q;
                }
                e1Var.b = true;
                return new q2(e1Var.f2835a);
        }
    }
}
