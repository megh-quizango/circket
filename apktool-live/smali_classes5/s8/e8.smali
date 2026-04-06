.class public final Ls8/e8;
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
    iput-object p2, p0, Ls8/e8;->k:Lg8/p;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final subscribeActual(Lg8/r;)V
    .locals 2

    .line 1
    new-instance v0, Ls8/v1;

    .line 2
    .line 3
    iget-object v1, p0, Ls8/e8;->k:Lg8/p;

    .line 4
    .line 5
    invoke-direct {v0, p1, v1}, Ls8/v1;-><init>(Lg8/r;Lg8/p;)V

    .line 6
    .line 7
    .line 8
    iget-object v1, v0, Ls8/v1;->l:Ll8/g;

    .line 9
    .line 10
    invoke-interface {p1, v1}, Lg8/r;->onSubscribe(Li8/b;)V

    .line 11
    .line 12
    .line 13
    iget-object p1, p0, Ls8/a;->j:Ljava/lang/Object;

    .line 14
    .line 15
    check-cast p1, Lg8/p;

    .line 16
    .line 17
    invoke-interface {p1, v0}, Lg8/p;->subscribe(Lg8/r;)V

    .line 18
    .line 19
    .line 20
    return-void
.end method
