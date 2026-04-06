.class public interface abstract Landroidx/media3/exoplayer/audio/AudioOutput$Listener;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/exoplayer/audio/AudioOutput;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x609
    name = "Listener"
.end annotation


# virtual methods
.method public abstract onOffloadDataRequest()V
.end method

.method public abstract onOffloadPresentationEnded()V
.end method

.method public abstract onPositionAdvancing(J)V
.end method

.method public abstract onReleased()V
.end method

.method public abstract onUnderrun()V
.end method
