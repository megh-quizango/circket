.class public final Ls8/w5;
.super Lg8/w;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# instance fields
.field public final a:Lg8/p;

.field public final b:Ljava/util/concurrent/Callable;

.field public final c:Lk8/c;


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
    invoke-direct {p0}, Lg8/w;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ls8/w5;->a:Lg8/p;

    .line 5
    .line 6
    iput-object p2, p0, Ls8/w5;->b:Ljava/util/concurrent/Callable;

    .line 7
    .line 8
    iput-object p3, p0, Ls8/w5;->c:Lk8/c;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final c(Lg8/x;)V
    .locals 3

    .line 1
    :try_start_0
    iget-object v0, p0, Ls8/w5;->b:Ljava/util/concurrent/Callable;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/concurrent/Callable;->call()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-string v1, "The seedSupplier returned a null value"

    .line 8
    .line 9
    invoke-static {v0, v1}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 10
    .line 11
    .line 12
    new-instance v1, Ls8/q4;

    .line 13
    .line 14
    iget-object v2, p0, Ls8/w5;->c:Lk8/c;

    .line 15
    .line 16
    invoke-direct {v1, p1, v2, v0}, Ls8/q4;-><init>(Lg8/x;Lk8/c;Ljava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    iget-object p1, p0, Ls8/w5;->a:Lg8/p;

    .line 20
    .line 21
    invoke-interface {p1, v1}, Lg8/p;->subscribe(Lg8/r;)V

    .line 22
    .line 23
    .line 24
    return-void

    .line 25
    :catchall_0
    move-exception v0

    .line 26
    invoke-static {v0}, Lea/f0;->b0(Ljava/lang/Throwable;)V

    .line 27
    .line 28
    .line 29
    sget-object v1, Ll8/d;->j:Ll8/d;

    .line 30
    .line 31
    invoke-interface {p1, v1}, Lg8/x;->onSubscribe(Li8/b;)V

    .line 32
    .line 33
    .line 34
    invoke-interface {p1, v0}, Lg8/x;->onError(Ljava/lang/Throwable;)V

    .line 35
    .line 36
    .line 37
    return-void
.end method
