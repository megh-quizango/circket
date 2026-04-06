package androidx.compose.runtime;

import android.os.Bundle;
import android.os.Parcel;
import androidx.collection.MutableScatterSet;
import androidx.compose.runtime.changelist.Operations;
import androidx.compose.runtime.saveable.serialization.SerializableSaverKt;
import androidx.compose.runtime.snapshots.SnapshotStateList$Companion$CREATOR$1;
import androidx.compose.ui.text.font.FontFamilyResolverImpl;
import androidx.compose.ui.text.font.TypefaceRequest;
import androidx.compose.ui.text.font.TypefaceRequestCache;
import androidx.compose.ui.text.font.TypefaceResult;
import androidx.compose.ui.text.input.EditCommand;
import androidx.compose.ui.text.input.EditProcessor;
import androidx.savedstate.serialization.SavedStateConfiguration;
import d9.r0;
import java.io.IOException;
import na.b;
import okhttp3.internal.cache.DiskLruCache;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class k implements s9.c {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f368j;
    public final /* synthetic */ Object k;
    public final /* synthetic */ Object l;

    public /* synthetic */ k(int i10, Object obj, Object obj2) {
        this.f368j = i10;
        this.k = obj;
        this.l = obj2;
    }

    @Override // s9.c
    public final Object invoke(Object obj) {
        switch (this.f368j) {
            case 0:
                return Recomposer.effectJob$lambda$10$lambda$9$lambda$8$lambda$7((Recomposer) this.k, (Throwable) this.l, (Throwable) obj);
            case 1:
                return Recomposer.writeObserverOf$lambda$87((ControlledComposition) this.k, (MutableScatterSet) this.l, obj);
            case 2:
                return Operations.toCollectionString$lambda$14((Operations) this.k, (String) this.l, obj);
            case 3:
                return SnapshotStateList$Companion$CREATOR$1.createFromParcel$lambda$0((Parcel) this.k, (ClassLoader) this.l, ((Integer) obj).intValue());
            case 4:
                return FontFamilyResolverImpl.resolve$lambda$5((FontFamilyResolverImpl) this.k, (TypefaceRequest) this.l, (s9.c) obj);
            case 5:
                return TypefaceRequestCache.runCached$lambda$3((TypefaceRequestCache) this.k, (TypefaceRequest) this.l, (TypefaceResult) obj);
            case 6:
                return EditProcessor.generateBatchErrorMessage$lambda$4$lambda$3((EditCommand) this.k, (EditProcessor) this.l, (EditCommand) obj);
            case 7:
                return SerializableSaverKt.serializableSaver$lambda$1((pa.b) this.k, (SavedStateConfiguration) this.l, (Bundle) obj);
            case 8:
                fa.d dVar = (fa.d) this.k;
                dVar.f2041j.removeCallbacks((fa.c) this.l);
                return r0.f1833a;
            case 9:
                ((na.b) this.k).f(((b.a) this.l).k);
                return r0.f1833a;
            default:
                return DiskLruCache.Editor.newSink$lambda$0$0((DiskLruCache) this.k, (DiskLruCache.Editor) this.l, (IOException) obj);
        }
    }
}
