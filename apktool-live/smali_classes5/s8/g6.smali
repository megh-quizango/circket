.class public final Ls8/g6;
.super Ls8/a;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# instance fields
.field public final k:Lk8/n;


# direct methods
.method public constructor <init>(Lg8/p;Lk8/n;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lg8/p;",
            "Lk8/n;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, Ls8/a;-><init>(Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Ls8/g6;->k:Lk8/n;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final subscribeActual(Lg8/r;)V
    .locals 5

    .line 1
    new-instance v0, Lc9/b;

    .line 2
    .line 3
    invoke-direct {v0}, Lc9/b;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v1, Lc9/c;

    .line 7
    .line 8
    invoke-direct {v1, v0}, Lc9/c;-><init>(Lc9/b;)V

    .line 9
    .line 10
    .line 11
    :try_start_0
    iget-object v0, p0, Ls8/g6;->k:Lk8/n;

    .line 12
    .line 13
    invoke-interface {v0, v1}, Lk8/n;->apply(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    const-string v2, "The handler returned a null ObservableSource"

    .line 18
    .line 19
    invoke-static {v0, v2}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    check-cast v0, Lg8/p;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 23
    .line 24
    new-instance v2, Ls8/f6;

    .line 25
    .line 26
    iget-object v3, p0, Ls8/a;->j:Ljava/lang/Object;

    .line 27
    .line 28
    check-cast v3, Lg8/p;

    .line 29
    .line 30
    const/4 v4, 0x0

    .line 31
    invoke-direct {v2, p1, v1, v3, v4}, Ls8/f6;-><init>(Lg8/r;Lc9/c;Lg8/p;I)V

    .line 32
    .line 33
    .line 34
    invoke-interface {p1, v2}, Lg8/r;->onSubscribe(Li8/b;)V

    .line 35
    .line 36
    .line 37
    iget-object p1, v2, Ls8/f6;->r:Ljava/util/concurrent/atomic/AtomicReference;

    .line 38
    .line 39
    check-cast p1, Ls8/e6;

    .line 40
    .line 41
    invoke-interface {v0, p1}, Lg8/p;->subscribe(Lg8/r;)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {v2}, Ls8/f6;->a()V

    .line 45
    .line 46
    .line 47
    return-void

    .line 48
    :catchall_0
    move-exception v0

    .line 49
    invoke-static {v0}, Lea/f0;->b0(Ljava/lang/Throwable;)V

    .line 50
    .line 51
    .line 52
    invoke-static {v0, p1}, Ll8/d;->c(Ljava/lang/Throwable;Lg8/r;)V

    .line 53
    .line 54
    .line 55
    return-void
.end method
