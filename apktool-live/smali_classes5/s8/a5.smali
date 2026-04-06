.class public final Ls8/a5;
.super Ls8/a;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# instance fields
.field public final k:Lg8/j;


# direct methods
.method public constructor <init>(Lg8/l;Lg8/j;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lg8/l<",
            "Ljava/lang/Object;",
            ">;",
            "Lg8/j;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, Ls8/a;-><init>(Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Ls8/a5;->k:Lg8/j;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final subscribeActual(Lg8/r;)V
    .locals 2

    .line 1
    new-instance v0, Ls8/z4;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p1, v1}, Ls8/z4;-><init>(Lg8/r;I)V

    .line 5
    .line 6
    .line 7
    invoke-interface {p1, v0}, Lg8/r;->onSubscribe(Li8/b;)V

    .line 8
    .line 9
    .line 10
    iget-object p1, p0, Ls8/a;->j:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast p1, Lg8/p;

    .line 13
    .line 14
    invoke-interface {p1, v0}, Lg8/p;->subscribe(Lg8/r;)V

    .line 15
    .line 16
    .line 17
    iget-object p1, v0, Ls8/z4;->s:Ljava/util/concurrent/atomic/AtomicReference;

    .line 18
    .line 19
    check-cast p1, Lr8/a;

    .line 20
    .line 21
    iget-object v0, p0, Ls8/a5;->k:Lg8/j;

    .line 22
    .line 23
    check-cast v0, Lg8/h;

    .line 24
    .line 25
    invoke-virtual {v0, p1}, Lg8/h;->b(Lg8/i;)V

    .line 26
    .line 27
    .line 28
    return-void
.end method
