.class public final Ls8/p0;
.super Ls8/a;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# instance fields
.field public final k:Ljava/util/concurrent/Callable;

.field public final l:Lk8/b;


# direct methods
.method public constructor <init>(Lg8/p;Ljava/util/concurrent/Callable;Lk8/b;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lg8/p;",
            "Ljava/util/concurrent/Callable<",
            "Ljava/lang/Object;",
            ">;",
            "Lk8/b;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, Ls8/a;-><init>(Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Ls8/p0;->k:Ljava/util/concurrent/Callable;

    .line 5
    .line 6
    iput-object p3, p0, Ls8/p0;->l:Lk8/b;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final subscribeActual(Lg8/r;)V
    .locals 5

    .line 1
    :try_start_0
    iget-object v0, p0, Ls8/p0;->k:Ljava/util/concurrent/Callable;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/concurrent/Callable;->call()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-string v1, "The initialSupplier returned a null value"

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
    new-instance v2, Ls8/o0;

    .line 17
    .line 18
    iget-object v3, p0, Ls8/p0;->l:Lk8/b;

    .line 19
    .line 20
    const/4 v4, 0x0

    .line 21
    invoke-direct {v2, p1, v0, v3, v4}, Ls8/o0;-><init>(Ljava/lang/Object;Ljava/lang/Object;Lk8/b;I)V

    .line 22
    .line 23
    .line 24
    invoke-interface {v1, v2}, Lg8/p;->subscribe(Lg8/r;)V

    .line 25
    .line 26
    .line 27
    return-void

    .line 28
    :catchall_0
    move-exception v0

    .line 29
    invoke-static {v0, p1}, Ll8/d;->c(Ljava/lang/Throwable;Lg8/r;)V

    .line 30
    .line 31
    .line 32
    return-void
.end method
