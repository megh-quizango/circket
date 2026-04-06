package androidx.compose.ui.text.font;

import s9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class a implements c {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f443j;
    public final /* synthetic */ FontFamilyResolverImpl k;

    public /* synthetic */ a(FontFamilyResolverImpl fontFamilyResolverImpl, int i10) {
        this.f443j = i10;
        this.k = fontFamilyResolverImpl;
    }

    @Override // s9.c
    public final Object invoke(Object obj) {
        switch (this.f443j) {
            case 0:
                return FontFamilyResolverImpl.createDefaultTypeface$lambda$0(this.k, (TypefaceRequest) obj);
            default:
                return FontFamilyResolverImpl.preload$lambda$4(this.k, (TypefaceRequest) obj);
        }
    }
}
