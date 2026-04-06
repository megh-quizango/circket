.class public final Ls8/y4;
.super Ls8/a;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# instance fields
.field public final k:Lg8/d;


# direct methods
.method public constructor <init>(Lg8/l;Lg8/d;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lg8/l<",
            "Ljava/lang/Object;",
            ">;",
            "Lg8/d;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, Ls8/a;-><init>(Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Ls8/y4;->k:Lg8/d;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final subscribeActual(Lg8/r;)V
    .locals 1

    .line 1
    new-instance v0, Ls8/x4;

    .line 2
    .line 3
    invoke-direct {v0, p1}, Ls8/x4;-><init>(Lg8/r;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p1, v0}, Lg8/r;->onSubscribe(Li8/b;)V

    .line 7
    .line 8
    .line 9
    iget-object p1, p0, Ls8/a;->j:Ljava/lang/Object;

    .line 10
    .line 11
    check-cast p1, Lg8/p;

    .line 12
    .line 13
    invoke-interface {p1, v0}, Lg8/p;->subscribe(Lg8/r;)V

    .line 14
    .line 15
    .line 16
    iget-object p1, v0, Ls8/x4;->l:Lr8/a;

    .line 17
    .line 18
    iget-object v0, p0, Ls8/y4;->k:Lg8/d;

    .line 19
    .line 20
    check-cast v0, Lg8/b;

    .line 21
    .line 22
    invoke-virtual {v0, p1}, Lg8/b;->b(Lg8/c;)V

    .line 23
    .line 24
    .line 25
    return-void
.end method
