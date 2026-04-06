.class public final Ls8/g9;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final j:Ljava/lang/Object;

.field public final k:J


# direct methods
.method public constructor <init>(JLs8/f9;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-wide p1, p0, Ls8/g9;->k:J

    .line 5
    .line 6
    iput-object p3, p0, Ls8/g9;->j:Ljava/lang/Object;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    .line 1
    iget-object v0, p0, Ls8/g9;->j:Ljava/lang/Object;

    .line 2
    .line 3
    iget-wide v1, p0, Ls8/g9;->k:J

    .line 4
    .line 5
    invoke-interface {v0, v1, v2}, Ls8/f9;->b(J)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
