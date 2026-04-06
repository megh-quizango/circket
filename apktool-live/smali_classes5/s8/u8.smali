.class public final Ls8/u8;
.super Ls8/a;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# instance fields
.field public final k:J

.field public final l:Ljava/util/concurrent/TimeUnit;

.field public final m:Lg8/v;


# direct methods
.method public constructor <init>(Lg8/p;JLjava/util/concurrent/TimeUnit;Lg8/v;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lg8/p;",
            "J",
            "Ljava/util/concurrent/TimeUnit;",
            "Lg8/v;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, Ls8/a;-><init>(Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    iput-wide p2, p0, Ls8/u8;->k:J

    .line 5
    .line 6
    iput-object p4, p0, Ls8/u8;->l:Ljava/util/concurrent/TimeUnit;

    .line 7
    .line 8
    iput-object p5, p0, Ls8/u8;->m:Lg8/v;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final subscribeActual(Lg8/r;)V
    .locals 7

    .line 1
    iget-object v0, p0, Ls8/a;->j:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lg8/p;

    .line 4
    .line 5
    new-instance v1, Ls8/t8;

    .line 6
    .line 7
    new-instance v2, Lz8/e;

    .line 8
    .line 9
    invoke-direct {v2, p1}, Lz8/e;-><init>(Lg8/r;)V

    .line 10
    .line 11
    .line 12
    iget-object p1, p0, Ls8/u8;->m:Lg8/v;

    .line 13
    .line 14
    invoke-virtual {p1}, Lg8/v;->b()Lg8/v$a;

    .line 15
    .line 16
    .line 17
    move-result-object v6

    .line 18
    iget-wide v3, p0, Ls8/u8;->k:J

    .line 19
    .line 20
    iget-object v5, p0, Ls8/u8;->l:Ljava/util/concurrent/TimeUnit;

    .line 21
    .line 22
    invoke-direct/range {v1 .. v6}, Ls8/t8;-><init>(Lz8/e;JLjava/util/concurrent/TimeUnit;Lg8/v$a;)V

    .line 23
    .line 24
    .line 25
    invoke-interface {v0, v1}, Lg8/p;->subscribe(Lg8/r;)V

    .line 26
    .line 27
    .line 28
    return-void
.end method
