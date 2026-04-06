package com.onesignal.session.internal.outcomes.impl;

import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class a {
    private final m7.c channel;
    private final String influenceId;

    public a(String influenceId, m7.c channel) {
        s.g(influenceId, "influenceId");
        s.g(channel, "channel");
        this.influenceId = influenceId;
        this.channel = channel;
    }

    public final m7.c getChannel() {
        return this.channel;
    }

    public final String getInfluenceId() {
        return this.influenceId;
    }
}
