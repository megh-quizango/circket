.class public final Ls8/m7;
.super Ls8/a;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# instance fields
.field public final k:Lk8/c;

.field public final l:Ljava/util/concurrent/Callable;


# direct methods
.method public constructor <init>(Lg8/p;Ljava/util/concurrent/Callable;Lk8/c;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lg8/p;",
            "Ljava/util/concurrent/Callable<",
            "Ljava/lang/Object;",
            ">;",
            "Lk8/c;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, Ls8/a;-><init>(Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    iput-object p3, p0, Ls8/m7;->k:Lk8/c;

    .line 5
    .line 6
    iput-object p2, p0, Ls8/m7;->l:Ljava/util/concurrent/Callable;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final subscribeActual(Lg8/r;)V
    .locals 4

    .line 1
    :try_start_0
    iget-object v0, p0, Ls8/m7;->l:Ljava/util/concurrent/Callable;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/concurrent/Callable;->call()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-string v1, "The seed supplied is null"

    .line 8
    .line 9
    invoke-static {v0, v1}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 10
    .line 11
    .line 12
    iget-object v1, p0, Ls8/a;->j:Ljava/lang/Object;

    .line 13
    .line 14
    check-cast v1, Lg8/p;

    .line 15
    .line 16
    new-instance v2, Ls8/k7;

    .line 17
    .line 18
    iget-object v3, p0, Ls8/m7;->k:Lk8/c;

    .line 19
    .line 20
    invoke-direct {v2, p1, v3, v0}, Ls8/k7;-><init>(Lg8/r;Lk8/c;Ljava/lang/Object;)V

    .line 21
    .line 22
    .line 23
    invoke-interface {v1, v2}, Lg8/p;->subscribe(Lg8/r;)V

    .line 24
    .line 25
    .line 26
    return-void

    .line 27
    :catchall_0
    move-exception v0

    .line 28
    invoke-static {v0}, Lea/f0;->b0(Ljava/lang/Throwable;)V

    .line 29
    .line 30
    .line 31
    invoke-static {v0, p1}, Ll8/d;->c(Ljava/lang/Throwable;Lg8/r;)V

    .line 32
    .line 33
    .line 34
    return-void
.end method
