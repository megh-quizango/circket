package androidx.compose.ui.text;

import androidx.compose.ui.text.intl.LocaleList;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class a implements s9.f {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f436j;
    public final /* synthetic */ LocaleList k;

    public /* synthetic */ a(int i10, LocaleList localeList) {
        this.f436j = i10;
        this.k = localeList;
    }

    @Override // s9.f
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        int i10 = this.f436j;
        String str = (String) obj;
        int iIntValue = ((Integer) obj2).intValue();
        int iIntValue2 = ((Integer) obj3).intValue();
        switch (i10) {
            case 0:
                return AnnotatedStringKt.decapitalize$lambda$15(this.k, str, iIntValue, iIntValue2);
            case 1:
                return AnnotatedStringKt.capitalize$lambda$14(this.k, str, iIntValue, iIntValue2);
            case 2:
                return AnnotatedStringKt.toUpperCase$lambda$12(this.k, str, iIntValue, iIntValue2);
            default:
                return AnnotatedStringKt.toLowerCase$lambda$13(this.k, str, iIntValue, iIntValue2);
        }
    }
}
