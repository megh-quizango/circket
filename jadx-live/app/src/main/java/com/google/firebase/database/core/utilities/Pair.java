package com.google.firebase.database.core.utilities;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class Pair<T, U> {
    private final T first;
    private final U second;

    public Pair(T t2, U u10) {
        this.first = t2;
        this.second = u10;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || Pair.class != obj.getClass()) {
            return false;
        }
        Pair pair = (Pair) obj;
        T t2 = this.first;
        if (t2 == null ? pair.first != null : !t2.equals(pair.first)) {
            return false;
        }
        U u10 = this.second;
        U u11 = pair.second;
        return u10 == null ? u11 == null : u10.equals(u11);
    }

    public T getFirst() {
        return this.first;
    }

    public U getSecond() {
        return this.second;
    }

    public int hashCode() {
        T t2 = this.first;
        int iHashCode = (t2 != null ? t2.hashCode() : 0) * 31;
        U u10 = this.second;
        return iHashCode + (u10 != null ? u10.hashCode() : 0);
    }

    public String toString() {
        return "Pair(" + this.first + "," + this.second + ")";
    }
}
