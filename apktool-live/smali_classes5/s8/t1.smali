.class public final Ls8/t1;
.super Ls8/a;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# instance fields
.field public final k:J

.field public final l:Ljava/util/concurrent/TimeUnit;

.field public final m:Lg8/v;

.field public final n:Z


# direct methods
.method public constructor <init>(Lg8/p;JLjava/util/concurrent/TimeUnit;Lg8/v;Z)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lg8/p;",
            "J",
            "Ljava/util/concurrent/TimeUnit;",
            "Lg8/v;",
            "Z)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, Ls8/a;-><init>(Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    iput-wide p2, p0, Ls8/t1;->k:J

    .line 5
    .line 6
    iput-object p4, p0, Ls8/t1;->l:Ljava/util/concurrent/TimeUnit;

    .line 7
    .line 8
    iput-object p5, p0, Ls8/t1;->m:Lg8/v;

    .line 9
    .line 10
    iput-boolean p6, p0, Ls8/t1;->n:Z

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final subscribeActual(Lg8/r;)V
    .locals 8

    .line 1
    iget-boolean v0, p0, Ls8/t1;->n:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v2, p1

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    new-instance v0, Lz8/e;

    .line 8
    .line 9
    invoke-direct {v0, p1}, Lz8/e;-><init>(Lg8/r;)V

    .line 10
    .line 11
    .line 12
    move-object v2, v0

    .line 13
    :goto_0
    iget-object p1, p0, Ls8/t1;->m:Lg8/v;

    .line 14
    .line 15
    invoke-virtual {p1}, Lg8/v;->b()Lg8/v$a;

    .line 16
    .line 17
    .line 18
    move-result-object v6

    .line 19
    iget-object p1, p0, Ls8/a;->j:Ljava/lang/Object;

    .line 20
    .line 21
    check-cast p1, Lg8/p;

    .line 22
    .line 23
    new-instance v1, Ls8/s1;

    .line 24
    .line 25
    iget-object v5, p0, Ls8/t1;->l:Ljava/util/concurrent/TimeUnit;

    .line 26
    .line 27
    iget-boolean v7, p0, Ls8/t1;->n:Z

    .line 28
    .line 29
    iget-wide v3, p0, Ls8/t1;->k:J

    .line 30
    .line 31
    invoke-direct/range {v1 .. v7}, Ls8/s1;-><init>(Lg8/r;JLjava/util/concurrent/TimeUnit;Lg8/v$a;Z)V

    .line 32
    .line 33
    .line 34
    invoke-interface {p1, v1}, Lg8/p;->subscribe(Lg8/r;)V

    .line 35
    .line 36
    .line 37
    return-void
.end method
