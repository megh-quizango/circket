.class public final Ls8/p9;
.super Lg8/l;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# instance fields
.field public final j:Ljava/util/concurrent/Callable;

.field public final k:Lk8/n;

.field public final l:Lk8/f;

.field public final m:Z


# direct methods
.method public constructor <init>(Ljava/util/concurrent/Callable;Lk8/n;Lk8/f;Z)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/concurrent/Callable<",
            "Ljava/lang/Object;",
            ">;",
            "Lk8/n;",
            "Lk8/f;",
            "Z)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lg8/l;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ls8/p9;->j:Ljava/util/concurrent/Callable;

    .line 5
    .line 6
    iput-object p2, p0, Ls8/p9;->k:Lk8/n;

    .line 7
    .line 8
    iput-object p3, p0, Ls8/p9;->l:Lk8/f;

    .line 9
    .line 10
    iput-boolean p4, p0, Ls8/p9;->m:Z

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final subscribeActual(Lg8/r;)V
    .locals 5

    .line 1
    iget-object v0, p0, Ls8/p9;->l:Lk8/f;

    .line 2
    .line 3
    :try_start_0
    iget-object v1, p0, Ls8/p9;->j:Ljava/util/concurrent/Callable;

    .line 4
    .line 5
    invoke-interface {v1}, Ljava/util/concurrent/Callable;->call()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    .line 9
    :try_start_1
    iget-object v2, p0, Ls8/p9;->k:Lk8/n;

    .line 10
    .line 11
    invoke-interface {v2, v1}, Lk8/n;->apply(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    const-string v3, "The sourceSupplier returned a null ObservableSource"

    .line 16
    .line 17
    invoke-static {v2, v3}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    check-cast v2, Lg8/p;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 21
    .line 22
    new-instance v3, Ls8/o9;

    .line 23
    .line 24
    iget-boolean v4, p0, Ls8/p9;->m:Z

    .line 25
    .line 26
    invoke-direct {v3, p1, v1, v0, v4}, Ls8/o9;-><init>(Lg8/r;Ljava/lang/Object;Lk8/f;Z)V

    .line 27
    .line 28
    .line 29
    invoke-interface {v2, v3}, Lg8/p;->subscribe(Lg8/r;)V

    .line 30
    .line 31
    .line 32
    return-void

    .line 33
    :catchall_0
    move-exception v2

    .line 34
    invoke-static {v2}, Lea/f0;->b0(Ljava/lang/Throwable;)V

    .line 35
    .line 36
    .line 37
    :try_start_2
    invoke-interface {v0, v1}, Lk8/f;->accept(Ljava/lang/Object;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 38
    .line 39
    .line 40
    invoke-static {v2, p1}, Ll8/d;->c(Ljava/lang/Throwable;Lg8/r;)V

    .line 41
    .line 42
    .line 43
    return-void

    .line 44
    :catchall_1
    move-exception v0

    .line 45
    invoke-static {v0}, Lea/f0;->b0(Ljava/lang/Throwable;)V

    .line 46
    .line 47
    .line 48
    new-instance v1, Lj8/b;

    .line 49
    .line 50
    filled-new-array {v2, v0}, [Ljava/lang/Throwable;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    invoke-direct {v1, v0}, Lj8/b;-><init>([Ljava/lang/Throwable;)V

    .line 55
    .line 56
    .line 57
    invoke-static {v1, p1}, Ll8/d;->c(Ljava/lang/Throwable;Lg8/r;)V

    .line 58
    .line 59
    .line 60
    return-void

    .line 61
    :catchall_2
    move-exception v0

    .line 62
    invoke-static {v0}, Lea/f0;->b0(Ljava/lang/Throwable;)V

    .line 63
    .line 64
    .line 65
    invoke-static {v0, p1}, Ll8/d;->c(Ljava/lang/Throwable;Lg8/r;)V

    .line 66
    .line 67
    .line 68
    return-void
.end method
