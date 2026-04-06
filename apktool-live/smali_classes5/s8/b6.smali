.class public final Ls8/b6;
.super Ls8/a;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# instance fields
.field public final k:J


# direct methods
.method public constructor <init>(Lg8/l;J)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lg8/l<",
            "Ljava/lang/Object;",
            ">;J)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, Ls8/a;-><init>(Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    iput-wide p2, p0, Ls8/b6;->k:J

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final subscribeActual(Lg8/r;)V
    .locals 7

    .line 1
    new-instance v4, Ll8/g;

    .line 2
    .line 3
    invoke-direct {v4}, Ll8/g;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-interface {p1, v4}, Lg8/r;->onSubscribe(Li8/b;)V

    .line 7
    .line 8
    .line 9
    new-instance v0, Ls8/a6;

    .line 10
    .line 11
    iget-wide v1, p0, Ls8/b6;->k:J

    .line 12
    .line 13
    const-wide v5, 0x7fffffffffffffffL

    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
    cmp-long v3, v1, v5

    .line 19
    .line 20
    if-eqz v3, :cond_0

    .line 21
    .line 22
    const-wide/16 v5, 0x1

    .line 23
    .line 24
    sub-long v5, v1, v5

    .line 25
    .line 26
    :cond_0
    move-wide v2, v5

    .line 27
    iget-object v1, p0, Ls8/a;->j:Ljava/lang/Object;

    .line 28
    .line 29
    move-object v5, v1

    .line 30
    check-cast v5, Lg8/p;

    .line 31
    .line 32
    move-object v1, p1

    .line 33
    invoke-direct/range {v0 .. v5}, Ls8/a6;-><init>(Lg8/r;JLl8/g;Lg8/p;)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {v0}, Ls8/a6;->a()V

    .line 37
    .line 38
    .line 39
    return-void
.end method
