.class public final Ls8/ba;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final j:J

.field public final k:Ls8/ca;


# direct methods
.method public constructor <init>(JLs8/ca;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-wide p1, p0, Ls8/ba;->j:J

    .line 5
    .line 6
    iput-object p3, p0, Ls8/ba;->k:Ls8/ca;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget-object v0, p0, Ls8/ba;->k:Ls8/ca;

    .line 2
    .line 3
    iget-boolean v1, v0, Lo8/p;->m:Z

    .line 4
    .line 5
    if-nez v1, :cond_0

    .line 6
    .line 7
    iget-object v1, v0, Lo8/p;->l:Ln8/e;

    .line 8
    .line 9
    invoke-interface {v1, p0}, Ln8/f;->offer(Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/4 v1, 0x1

    .line 14
    iput-boolean v1, v0, Ls8/ca;->A:Z

    .line 15
    .line 16
    :goto_0
    invoke-virtual {v0}, Lo8/p;->m0()Z

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    if-eqz v1, :cond_1

    .line 21
    .line 22
    invoke-virtual {v0}, Ls8/ca;->q0()V

    .line 23
    .line 24
    .line 25
    :cond_1
    return-void
.end method
