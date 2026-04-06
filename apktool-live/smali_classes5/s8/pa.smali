.class public final Ls8/pa;
.super Lg8/l;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# instance fields
.field public final j:Lg8/l;

.field public final k:Ljava/lang/Iterable;

.field public final l:Lk8/c;


# direct methods
.method public constructor <init>(Lg8/l;Ljava/lang/Iterable;Lk8/c;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lg8/l<",
            "Ljava/lang/Object;",
            ">;",
            "Ljava/lang/Iterable<",
            "Ljava/lang/Object;",
            ">;",
            "Lk8/c;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lg8/l;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ls8/pa;->j:Lg8/l;

    .line 5
    .line 6
    iput-object p2, p0, Ls8/pa;->k:Ljava/lang/Iterable;

    .line 7
    .line 8
    iput-object p3, p0, Ls8/pa;->l:Lk8/c;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final subscribeActual(Lg8/r;)V
    .locals 3

    .line 1
    :try_start_0
    iget-object v0, p0, Ls8/pa;->k:Ljava/lang/Iterable;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-string v1, "The iterator returned by other is null"

    .line 8
    .line 9
    invoke-static {v0, v1}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 10
    .line 11
    .line 12
    :try_start_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 13
    .line 14
    .line 15
    move-result v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 16
    if-nez v1, :cond_0

    .line 17
    .line 18
    invoke-static {p1}, Ll8/d;->a(Lg8/r;)V

    .line 19
    .line 20
    .line 21
    return-void

    .line 22
    :cond_0
    new-instance v1, Ls8/o0;

    .line 23
    .line 24
    iget-object v2, p0, Ls8/pa;->l:Lk8/c;

    .line 25
    .line 26
    invoke-direct {v1, p1, v0, v2}, Ls8/o0;-><init>(Lg8/r;Ljava/util/Iterator;Lk8/c;)V

    .line 27
    .line 28
    .line 29
    iget-object p1, p0, Ls8/pa;->j:Lg8/l;

    .line 30
    .line 31
    invoke-virtual {p1, v1}, Lg8/l;->subscribe(Lg8/r;)V

    .line 32
    .line 33
    .line 34
    return-void

    .line 35
    :catchall_0
    move-exception v0

    .line 36
    invoke-static {v0}, Lea/f0;->b0(Ljava/lang/Throwable;)V

    .line 37
    .line 38
    .line 39
    invoke-static {v0, p1}, Ll8/d;->c(Ljava/lang/Throwable;Lg8/r;)V

    .line 40
    .line 41
    .line 42
    return-void

    .line 43
    :catchall_1
    move-exception v0

    .line 44
    invoke-static {v0}, Lea/f0;->b0(Ljava/lang/Throwable;)V

    .line 45
    .line 46
    .line 47
    invoke-static {v0, p1}, Ll8/d;->c(Ljava/lang/Throwable;Lg8/r;)V

    .line 48
    .line 49
    .line 50
    return-void
.end method
