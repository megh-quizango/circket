package com.google.firebase.database.core;

import com.google.firebase.database.snapshot.ChildKey;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class Constants {
    public static final String WIRE_PROTOCOL_VERSION = "5";
    public static final ChildKey DOT_INFO = ChildKey.fromString(".info");
    public static final ChildKey DOT_INFO_SERVERTIME_OFFSET = ChildKey.fromString(com.google.firebase.database.connection.Constants.DOT_INFO_SERVERTIME_OFFSET);
    public static final ChildKey DOT_INFO_AUTHENTICATED = ChildKey.fromString("authenticated");
    public static final ChildKey DOT_INFO_CONNECTED = ChildKey.fromString("connected");
}
