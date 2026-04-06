.class public final Ls8/w8;
.super Ls8/a;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# instance fields
.field public final k:J

.field public final l:Ljava/util/concurrent/TimeUnit;

.field public final m:Lg8/v;

.field public final n:Z


# direct methods
.method public constructor <init>(Lg8/l;JLjava/util/concurrent/TimeUnit;Lg8/v;Z)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lg8/l<",
            "Ljava/lang/Object;",
            ">;J",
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
    iput-wide p2, p0, Ls8/w8;->k:J

    .line 5
    .line 6
    iput-object p4, p0, Ls8/w8;->l:Ljava/util/concurrent/TimeUnit;

    .line 7
    .line 8
    iput-object p5, p0, Ls8/w8;->m:Lg8/v;

    .line 9
    .line 10
    iput-boolean p6, p0, Ls8/w8;->n:Z

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final subscribeActual(Lg8/r;)V
    .locals 8

    .line 1
    iget-object v0, p0, Ls8/a;->j:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lg8/p;

    .line 4
    .line 5
    new-instance v1, Ls8/v8;

    .line 6
    .line 7
    iget-object v2, p0, Ls8/w8;->m:Lg8/v;

    .line 8
    .line 9
    invoke-virtual {v2}, Lg8/v;->b()Lg8/v$a;

    .line 10
    .line 11
    .line 12
    move-result-object v6

    .line 13
    iget-boolean v7, p0, Ls8/w8;->n:Z

    .line 14
    .line 15
    iget-wide v3, p0, Ls8/w8;->k:J

    .line 16
    .line 17
    iget-object v5, p0, Ls8/w8;->l:Ljava/util/concurrent/TimeUnit;

    .line 18
    .line 19
    move-object v2, p1

    .line 20
    invoke-direct/range {v1 .. v7}, Ls8/v8;-><init>(Lg8/r;JLjava/util/concurrent/TimeUnit;Lg8/v$a;Z)V

    .line 21
    .line 22
    .line 23
    invoke-interface {v0, v1}, Lg8/p;->subscribe(Lg8/r;)V

    .line 24
    .line 25
    .line 26
    return-void
.end method
