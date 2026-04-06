.class public final Ls8/s9;
.super Ls8/a;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# instance fields
.field public final k:J

.field public final l:J

.field public final m:I


# direct methods
.method public constructor <init>(Lg8/p;JJI)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lg8/p;",
            "JJI)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, Ls8/a;-><init>(Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    iput-wide p2, p0, Ls8/s9;->k:J

    .line 5
    .line 6
    iput-wide p4, p0, Ls8/s9;->l:J

    .line 7
    .line 8
    iput p6, p0, Ls8/s9;->m:I

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final subscribeActual(Lg8/r;)V
    .locals 12

    .line 1
    iget-object v0, p0, Ls8/a;->j:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lg8/p;

    .line 4
    .line 5
    iget-wide v1, p0, Ls8/s9;->l:J

    .line 6
    .line 7
    iget-wide v3, p0, Ls8/s9;->k:J

    .line 8
    .line 9
    cmp-long v1, v3, v1

    .line 10
    .line 11
    if-nez v1, :cond_0

    .line 12
    .line 13
    new-instance v1, Ls8/q9;

    .line 14
    .line 15
    iget v2, p0, Ls8/s9;->m:I

    .line 16
    .line 17
    invoke-direct {v1, p1, v3, v4, v2}, Ls8/q9;-><init>(Lg8/r;JI)V

    .line 18
    .line 19
    .line 20
    invoke-interface {v0, v1}, Lg8/p;->subscribe(Lg8/r;)V

    .line 21
    .line 22
    .line 23
    return-void

    .line 24
    :cond_0
    new-instance v5, Ls8/r9;

    .line 25
    .line 26
    iget-wide v9, p0, Ls8/s9;->l:J

    .line 27
    .line 28
    iget v11, p0, Ls8/s9;->m:I

    .line 29
    .line 30
    iget-wide v7, p0, Ls8/s9;->k:J

    .line 31
    .line 32
    move-object v6, p1

    .line 33
    invoke-direct/range {v5 .. v11}, Ls8/r9;-><init>(Lg8/r;JJI)V

    .line 34
    .line 35
    .line 36
    invoke-interface {v0, v5}, Lg8/p;->subscribe(Lg8/r;)V

    .line 37
    .line 38
    .line 39
    return-void
.end method
