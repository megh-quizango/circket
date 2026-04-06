.class public final Ls8/d8;
.super Ls8/a;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# instance fields
.field public final k:Lg8/v;


# direct methods
.method public constructor <init>(Lg8/p;Lg8/v;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lg8/p;",
            "Lg8/v;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, Ls8/a;-><init>(Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Ls8/d8;->k:Lg8/v;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final subscribeActual(Lg8/r;)V
    .locals 2

    .line 1
    new-instance v0, Ls8/p5;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-direct {v0, p1, v1}, Ls8/p5;-><init>(Lg8/r;I)V

    .line 5
    .line 6
    .line 7
    invoke-interface {p1, v0}, Lg8/r;->onSubscribe(Li8/b;)V

    .line 8
    .line 9
    .line 10
    new-instance p1, Lu3/z;

    .line 11
    .line 12
    const/4 v1, 0x3

    .line 13
    invoke-direct {p1, v1, p0, v0}, Lu3/z;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    iget-object v1, p0, Ls8/d8;->k:Lg8/v;

    .line 17
    .line 18
    invoke-virtual {v1, p1}, Lg8/v;->c(Ljava/lang/Runnable;)Li8/b;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    invoke-static {v0, p1}, Ll8/c;->e(Ljava/util/concurrent/atomic/AtomicReference;Li8/b;)Z

    .line 23
    .line 24
    .line 25
    return-void
.end method
