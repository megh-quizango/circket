.class public final Ls8/q0;
.super Lg8/w;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Ln8/a;


# instance fields
.field public final a:Lg8/p;

.field public final b:Ljava/util/concurrent/Callable;

.field public final c:Lk8/b;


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
    invoke-direct {p0}, Lg8/w;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ls8/q0;->a:Lg8/p;

    .line 5
    .line 6
    iput-object p2, p0, Ls8/q0;->b:Ljava/util/concurrent/Callable;

    .line 7
    .line 8
    iput-object p3, p0, Ls8/q0;->c:Lk8/b;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final a()Lg8/l;
    .locals 4

    .line 1
    new-instance v0, Ls8/p0;

    .line 2
    .line 3
    iget-object v1, p0, Ls8/q0;->b:Ljava/util/concurrent/Callable;

    .line 4
    .line 5
    iget-object v2, p0, Ls8/q0;->c:Lk8/b;

    .line 6
    .line 7
    iget-object v3, p0, Ls8/q0;->a:Lg8/p;

    .line 8
    .line 9
    invoke-direct {v0, v3, v1, v2}, Ls8/p0;-><init>(Lg8/p;Ljava/util/concurrent/Callable;Lk8/b;)V

    .line 10
    .line 11
    .line 12
    return-object v0
.end method

.method public final c(Lg8/x;)V
    .locals 4

    .line 1
    :try_start_0
    iget-object v0, p0, Ls8/q0;->b:Ljava/util/concurrent/Callable;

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
    new-instance v1, Ls8/o0;

    .line 13
    .line 14
    iget-object v2, p0, Ls8/q0;->c:Lk8/b;

    .line 15
    .line 16
    const/4 v3, 0x1

    .line 17
    invoke-direct {v1, p1, v0, v2, v3}, Ls8/o0;-><init>(Ljava/lang/Object;Ljava/lang/Object;Lk8/b;I)V

    .line 18
    .line 19
    .line 20
    iget-object p1, p0, Ls8/q0;->a:Lg8/p;

    .line 21
    .line 22
    invoke-interface {p1, v1}, Lg8/p;->subscribe(Lg8/r;)V

    .line 23
    .line 24
    .line 25
    return-void

    .line 26
    :catchall_0
    move-exception v0

    .line 27
    sget-object v1, Ll8/d;->j:Ll8/d;

    .line 28
    .line 29
    invoke-interface {p1, v1}, Lg8/x;->onSubscribe(Li8/b;)V

    .line 30
    .line 31
    .line 32
    invoke-interface {p1, v0}, Lg8/x;->onError(Ljava/lang/Throwable;)V

    .line 33
    .line 34
    .line 35
    return-void
.end method
