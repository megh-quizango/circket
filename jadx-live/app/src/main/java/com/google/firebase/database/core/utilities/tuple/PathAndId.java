package com.google.firebase.database.core.utilities.tuple;

import com.google.firebase.database.core.Path;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class PathAndId {
    private long id;
    private Path path;

    public PathAndId(Path path, long j10) {
        this.path = path;
        this.id = j10;
    }

    public long getId() {
        return this.id;
    }

    public Path getPath() {
        return this.path;
    }
}
