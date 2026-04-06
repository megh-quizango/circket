package com.bumptech.glide;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class i {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final i f1004j;
    public static final i k;
    public static final i l;
    public static final i m;
    public static final /* synthetic */ i[] n;

    static {
        i iVar = new i("IMMEDIATE", 0);
        f1004j = iVar;
        i iVar2 = new i("HIGH", 1);
        k = iVar2;
        i iVar3 = new i("NORMAL", 2);
        l = iVar3;
        i iVar4 = new i("LOW", 3);
        m = iVar4;
        n = new i[]{iVar, iVar2, iVar3, iVar4};
    }

    public static i valueOf(String str) {
        return (i) Enum.valueOf(i.class, str);
    }

    public static i[] values() {
        return (i[]) n.clone();
    }
}
