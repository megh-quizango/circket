.class public final Lea/f2;
.super Ljava/util/concurrent/CancellationException;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# instance fields
.field public final transient j:Lea/i1;


# direct methods
.method public constructor <init>(Ljava/lang/String;)V
    .locals 1

    const/4 v0, 0x0

    .line 3
    invoke-direct {p0, p1, v0}, Lea/f2;-><init>(Ljava/lang/String;Lea/i1;)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Lea/i1;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Ljava/util/concurrent/CancellationException;-><init>(Ljava/lang/String;)V

    .line 2
    iput-object p2, p0, Lea/f2;->j:Lea/i1;

    return-void
.end method
