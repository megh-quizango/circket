.class public final Ls8/l9;
.super Lg8/w;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Ln8/a;


# instance fields
.field public final a:Lg8/p;

.field public final b:Ljava/util/concurrent/Callable;


# direct methods
.method public constructor <init>(Lg8/p;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lg8/p;",
            "I)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lg8/w;-><init>()V

    .line 2
    iput-object p1, p0, Ls8/l9;->a:Lg8/p;

    .line 3
    new-instance p1, Lm8/a;

    invoke-direct {p1, p2}, Lm8/a;-><init>(I)V

    .line 4
    iput-object p1, p0, Ls8/l9;->b:Ljava/util/concurrent/Callable;

    return-void
.end method

.method public constructor <init>(Lg8/p;Ljava/util/concurrent/Callable;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lg8/p;",
            "Ljava/util/concurrent/Callable<",
            "Ljava/util/Collection<",
            "Ljava/lang/Object;",
            ">;>;)V"
        }
    .end annotation

    .line 5
    invoke-direct {p0}, Lg8/w;-><init>()V

    .line 6
    iput-object p1, p0, Ls8/l9;->a:Lg8/p;

    .line 7
    iput-object p2, p0, Ls8/l9;->b:Ljava/util/concurrent/Callable;

    return-void
.end method


# virtual methods
.method public final a()Lg8/l;
    .locals 3

    .line 1
    new-instance v0, Ls8/k9;

    .line 2
    .line 3
    iget-object v1, p0, Ls8/l9;->a:Lg8/p;

    .line 4
    .line 5
    iget-object v2, p0, Ls8/l9;->b:Ljava/util/concurrent/Callable;

    .line 6
    .line 7
    invoke-direct {v0, v1, v2}, Ls8/k9;-><init>(Lg8/p;Ljava/util/concurrent/Callable;)V

    .line 8
    .line 9
    .line 10
    return-object v0
.end method

.method public final c(Lg8/x;)V
    .locals 3

    .line 1
    :try_start_0
    iget-object v0, p0, Ls8/l9;->b:Ljava/util/concurrent/Callable;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/concurrent/Callable;->call()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-string v1, "The collectionSupplier returned a null collection. Null values are generally not allowed in 2.x operators and sources."

    .line 8
    .line 9
    invoke-static {v0, v1}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    check-cast v0, Ljava/util/Collection;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 13
    .line 14
    new-instance v1, Ls8/o4;

    .line 15
    .line 16
    const/4 v2, 0x3

    .line 17
    invoke-direct {v1, p1, v0, v2}, Ls8/o4;-><init>(Ljava/lang/Object;Ljava/util/Collection;I)V

    .line 18
    .line 19
    .line 20
    iget-object p1, p0, Ls8/l9;->a:Lg8/p;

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
    invoke-static {v0}, Lea/f0;->b0(Ljava/lang/Throwable;)V

    .line 28
    .line 29
    .line 30
    sget-object v1, Ll8/d;->j:Ll8/d;

    .line 31
    .line 32
    invoke-interface {p1, v1}, Lg8/x;->onSubscribe(Li8/b;)V

    .line 33
    .line 34
    .line 35
    invoke-interface {p1, v0}, Lg8/x;->onError(Ljava/lang/Throwable;)V

    .line 36
    .line 37
    .line 38
    return-void
.end method
