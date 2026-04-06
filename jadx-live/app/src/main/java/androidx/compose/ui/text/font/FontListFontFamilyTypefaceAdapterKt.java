package androidx.compose.ui.text.font;

import androidx.compose.ui.text.font.AsyncTypefaceCache;
import androidx.compose.ui.text.font.FontLoadingStrategy;
import com.bumptech.glide.d;
import d9.q;
import d9.t;
import d9.u;
import e9.d0;
import java.util.ArrayList;
import java.util.List;
import s9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final class FontListFontFamilyTypefaceAdapterKt {
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final q firstImmediatelyAvailable(List<? extends Font> list, TypefaceRequest typefaceRequest, AsyncTypefaceCache asyncTypefaceCache, PlatformFontLoader platformFontLoader, c cVar) {
        Object objInvoke;
        Object objInvoke2;
        Object objD;
        Object objM6379unboximpl;
        int size = list.size();
        ArrayList arrayListJ = null;
        for (int i10 = 0; i10 < size; i10++) {
            Font font = list.get(i10);
            int iMo6362getLoadingStrategyPKNRLFQ = font.mo6362getLoadingStrategyPKNRLFQ();
            FontLoadingStrategy.Companion companion = FontLoadingStrategy.Companion;
            if (FontLoadingStrategy.m6404equalsimpl0(iMo6362getLoadingStrategyPKNRLFQ, companion.m6409getBlockingPKNRLFQ())) {
                synchronized (asyncTypefaceCache.cacheLock) {
                    try {
                        AsyncTypefaceCache.Key key = new AsyncTypefaceCache.Key(font, platformFontLoader.getCacheKey());
                        AsyncTypefaceCache.AsyncTypefaceResult asyncTypefaceResult = (AsyncTypefaceCache.AsyncTypefaceResult) asyncTypefaceCache.resultCache.get(key);
                        if (asyncTypefaceResult == null) {
                            asyncTypefaceResult = (AsyncTypefaceCache.AsyncTypefaceResult) asyncTypefaceCache.permanentCache.get(key);
                        }
                        if (asyncTypefaceResult != null) {
                            objInvoke2 = asyncTypefaceResult.m6379unboximpl();
                        } else {
                            try {
                                objInvoke = platformFontLoader.loadBlocking(font);
                            } catch (Exception unused) {
                                objInvoke = cVar.invoke(typefaceRequest);
                            }
                            Object obj = objInvoke;
                            AsyncTypefaceCache.put$default(asyncTypefaceCache, font, platformFontLoader, obj, false, 8, null);
                            objInvoke2 = obj;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (objInvoke2 == null) {
                    objInvoke2 = cVar.invoke(typefaceRequest);
                }
                return new q(arrayListJ, FontSynthesis_androidKt.m6438synthesizeTypefaceFxwP2eA(typefaceRequest.m6463getFontSynthesisGVVA2EU(), objInvoke2, font, typefaceRequest.getFontWeight(), typefaceRequest.m6462getFontStyle_LCdwA()));
            }
            if (FontLoadingStrategy.m6404equalsimpl0(iMo6362getLoadingStrategyPKNRLFQ, companion.m6410getOptionalLocalPKNRLFQ())) {
                synchronized (asyncTypefaceCache.cacheLock) {
                    try {
                        AsyncTypefaceCache.Key key2 = new AsyncTypefaceCache.Key(font, platformFontLoader.getCacheKey());
                        AsyncTypefaceCache.AsyncTypefaceResult asyncTypefaceResult2 = (AsyncTypefaceCache.AsyncTypefaceResult) asyncTypefaceCache.resultCache.get(key2);
                        if (asyncTypefaceResult2 == null) {
                            asyncTypefaceResult2 = (AsyncTypefaceCache.AsyncTypefaceResult) asyncTypefaceCache.permanentCache.get(key2);
                        }
                        if (asyncTypefaceResult2 != null) {
                            objM6379unboximpl = asyncTypefaceResult2.m6379unboximpl();
                        } else {
                            try {
                                int i11 = u.f1836j;
                                objD = platformFontLoader.loadBlocking(font);
                            } catch (Throwable th2) {
                                int i12 = u.f1836j;
                                objD = d.D(th2);
                            }
                            Object obj2 = objD instanceof t ? null : objD;
                            AsyncTypefaceCache.put$default(asyncTypefaceCache, font, platformFontLoader, obj2, false, 8, null);
                            objM6379unboximpl = obj2;
                        }
                    } catch (Throwable th3) {
                        throw th3;
                    }
                }
                if (objM6379unboximpl != null) {
                    return new q(arrayListJ, FontSynthesis_androidKt.m6438synthesizeTypefaceFxwP2eA(typefaceRequest.m6463getFontSynthesisGVVA2EU(), objM6379unboximpl, font, typefaceRequest.getFontWeight(), typefaceRequest.m6462getFontStyle_LCdwA()));
                }
            } else {
                if (!FontLoadingStrategy.m6404equalsimpl0(iMo6362getLoadingStrategyPKNRLFQ, companion.m6408getAsyncPKNRLFQ())) {
                    throw new IllegalStateException("Unknown font type " + font);
                }
                AsyncTypefaceCache.AsyncTypefaceResult asyncTypefaceResultM6371get1ASDuI8 = asyncTypefaceCache.m6371get1ASDuI8(font, platformFontLoader);
                if (asyncTypefaceResultM6371get1ASDuI8 != null) {
                    if (!AsyncTypefaceCache.AsyncTypefaceResult.m6377isPermanentFailureimpl(asyncTypefaceResultM6371get1ASDuI8.m6379unboximpl()) && asyncTypefaceResultM6371get1ASDuI8.m6379unboximpl() != null) {
                        return new q(arrayListJ, FontSynthesis_androidKt.m6438synthesizeTypefaceFxwP2eA(typefaceRequest.m6463getFontSynthesisGVVA2EU(), asyncTypefaceResultM6371get1ASDuI8.m6379unboximpl(), font, typefaceRequest.getFontWeight(), typefaceRequest.m6462getFontStyle_LCdwA()));
                    }
                } else if (arrayListJ == null) {
                    arrayListJ = d0.j(font);
                } else {
                    arrayListJ.add(font);
                }
            }
        }
        return new q(arrayListJ, cVar.invoke(typefaceRequest));
    }
}
