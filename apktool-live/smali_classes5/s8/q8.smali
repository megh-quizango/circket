.class public final Ls8/q8;
.super Ls8/a;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# instance fields
.field public final k:Lg8/p;


# direct methods
.method public constructor <init>(Lg8/p;Lg8/p;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lg8/p;",
            "Lg8/p;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, Ls8/a;-><init>(Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Ls8/q8;->k:Lg8/p;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final subscribeActual(Lg8/r;)V
    .locals 2

    .line 1
    new-instance v0, Ls8/p8;

    .line 2
    .line 3
    invoke-direct {v0, p1}, Ls8/p8;-><init>(Lg8/r;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p1, v0}, Lg8/r;->onSubscribe(Li8/b;)V

    .line 7
    .line 8
    .line 9
    iget-object p1, p0, Ls8/q8;->k:Lg8/p;

    .line 10
    .line 11
    iget-object v1, v0, Ls8/p8;->l:Ls8/e6;

    .line 12
    .line 13
    invoke-interface {p1, v1}, Lg8/p;->subscribe(Lg8/r;)V

    .line 14
    .line 15
    .line 16
    iget-object p1, p0, Ls8/a;->j:Ljava/lang/Object;

    .line 17
    .line 18
    check-cast p1, Lg8/p;

    .line 19
    .line 20
    invoke-interface {p1, v0}, Lg8/p;->subscribe(Lg8/r;)V

    .line 21
    .line 22
    .line 23
    return-void
.end method
