.class public final Ls8/q5;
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
    iput-object p2, p0, Ls8/q5;->k:Lk8/n;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final subscribeActual(Lg8/r;)V
    .locals 4

    .line 1
    new-instance v0, Lc9/b;

    .line 2
    .line 3
    invoke-direct {v0}, Lc9/b;-><init>()V

    .line 4
    .line 5
    .line 6
    :try_start_0
    iget-object v1, p0, Ls8/q5;->k:Lk8/n;

    .line 7
    .line 8
    invoke-interface {v1, v0}, Lk8/n;->apply(Ljava/lang/Object;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    const-string v2, "The selector returned a null ObservableSource"

    .line 13
    .line 14
    invoke-static {v1, v2}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    check-cast v1, Lg8/p;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 18
    .line 19
    new-instance v2, Ls8/p5;

    .line 20
    .line 21
    const/4 v3, 0x0

    .line 22
    invoke-direct {v2, p1, v3}, Ls8/p5;-><init>(Lg8/r;I)V

    .line 23
    .line 24
    .line 25
    invoke-interface {v1, v2}, Lg8/p;->subscribe(Lg8/r;)V

    .line 26
    .line 27
    .line 28
    iget-object p1, p0, Ls8/a;->j:Ljava/lang/Object;

    .line 29
    .line 30
    check-cast p1, Lg8/p;

    .line 31
    .line 32
    new-instance v1, Lp8/b;

    .line 33
    .line 34
    const/4 v3, 0x1

    .line 35
    invoke-direct {v1, v0, v2, v3}, Lp8/b;-><init>(Lg8/r;Ljava/util/concurrent/atomic/AtomicReference;I)V

    .line 36
    .line 37
    .line 38
    invoke-interface {p1, v1}, Lg8/p;->subscribe(Lg8/r;)V

    .line 39
    .line 40
    .line 41
    return-void

    .line 42
    :catchall_0
    move-exception v0

    .line 43
    invoke-static {v0}, Lea/f0;->b0(Ljava/lang/Throwable;)V

    .line 44
    .line 45
    .line 46
    invoke-static {v0, p1}, Ll8/d;->c(Ljava/lang/Throwable;Lg8/r;)V

    .line 47
    .line 48
    .line 49
    return-void
.end method
