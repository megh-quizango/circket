.class public abstract Lk9/c;
.super Lk9/a;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# instance fields
.field private final _context:Li9/j;

.field private transient intercepted:Li9/e;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Li9/e<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Li9/e;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Li9/e<",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    if-eqz p1, :cond_0

    .line 3
    invoke-interface {p1}, Li9/e;->getContext()Li9/j;

    move-result-object v0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    invoke-direct {p0, p1, v0}, Lk9/c;-><init>(Li9/e;Li9/j;)V

    return-void
.end method

.method public constructor <init>(Li9/e;Li9/j;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Li9/e<",
            "Ljava/lang/Object;",
            ">;",
            "Li9/j;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, Lk9/a;-><init>(Li9/e;)V

    .line 2
    iput-object p2, p0, Lk9/c;->_context:Li9/j;

    return-void
.end method


# virtual methods
.method public getContext()Li9/j;
    .locals 1

    .line 1
    iget-object v0, p0, Lk9/c;->_context:Li9/j;

    .line 2
    .line 3
    invoke-static {v0}, Lkotlin/jvm/internal/s;->d(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public final intercepted()Li9/e;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Li9/e<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lk9/c;->intercepted:Li9/e;

    .line 2
    .line 3
    if-nez v0, :cond_2

    .line 4
    .line 5
    invoke-virtual {p0}, Lk9/c;->getContext()Li9/j;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    sget-object v1, Li9/f;->j:Li9/f;

    .line 10
    .line 11
    invoke-interface {v0, v1}, Li9/j;->get(Li9/i;)Li9/h;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    check-cast v0, Li9/g;

    .line 16
    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    invoke-interface {v0, p0}, Li9/g;->interceptContinuation(Li9/e;)Li9/e;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    if-nez v0, :cond_1

    .line 24
    .line 25
    :cond_0
    move-object v0, p0

    .line 26
    :cond_1
    iput-object v0, p0, Lk9/c;->intercepted:Li9/e;

    .line 27
    .line 28
    :cond_2
    return-object v0
.end method

.method public releaseIntercepted()V
    .locals 3

    .line 1
    iget-object v0, p0, Lk9/c;->intercepted:Li9/e;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    if-eq v0, p0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Lk9/c;->getContext()Li9/j;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    sget-object v2, Li9/f;->j:Li9/f;

    .line 12
    .line 13
    invoke-interface {v1, v2}, Li9/j;->get(Li9/i;)Li9/h;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-static {v1}, Lkotlin/jvm/internal/s;->d(Ljava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    check-cast v1, Li9/g;

    .line 21
    .line 22
    invoke-interface {v1, v0}, Li9/g;->releaseInterceptedContinuation(Li9/e;)V

    .line 23
    .line 24
    .line 25
    :cond_0
    sget-object v0, Lk9/b;->j:Lk9/b;

    .line 26
    .line 27
    iput-object v0, p0, Lk9/c;->intercepted:Li9/e;

    .line 28
    .line 29
    return-void
.end method
