package ba;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class l extends e9.g {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ n f913j;

    public l(n nVar) {
        this.f913j = nVar;
    }

    @Override // e9.a, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof String) {
            return super.contains((String) obj);
        }
        return false;
    }

    @Override // e9.g, java.util.List
    public final Object get(int i10) {
        String strGroup = this.f913j.f915a.group(i10);
        return strGroup == null ? "" : strGroup;
    }

    @Override // e9.g, e9.a
    public final int getSize() {
        return this.f913j.f915a.groupCount() + 1;
    }

    @Override // e9.g, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof String) {
            return super.indexOf((String) obj);
        }
        return -1;
    }

    @Override // e9.g, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof String) {
            return super.lastIndexOf((String) obj);
        }
        return -1;
    }
}
