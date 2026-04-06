.class public final Ls8/b8;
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
    iput-object p2, p0, Ls8/b8;->k:Lg8/p;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final subscribeActual(Lg8/r;)V
    .locals 3

    .line 1
    new-instance v0, Lz8/e;

    .line 2
    .line 3
    invoke-direct {v0, p1}, Lz8/e;-><init>(Lg8/r;)V

    .line 4
    .line 5
    .line 6
    new-instance p1, Ll8/a;

    .line 7
    .line 8
    const/4 v1, 0x2

    .line 9
    invoke-direct {p1, v1}, Ll8/a;-><init>(I)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0, p1}, Lz8/e;->onSubscribe(Li8/b;)V

    .line 13
    .line 14
    .line 15
    new-instance v1, Ls8/a8;

    .line 16
    .line 17
    invoke-direct {v1, v0, p1}, Ls8/a8;-><init>(Lz8/e;Ll8/a;)V

    .line 18
    .line 19
    .line 20
    new-instance v2, Ls8/z7;

    .line 21
    .line 22
    invoke-direct {v2, p1, v1, v0}, Ls8/z7;-><init>(Ll8/a;Ls8/a8;Lz8/e;)V

    .line 23
    .line 24
    .line 25
    iget-object p1, p0, Ls8/b8;->k:Lg8/p;

    .line 26
    .line 27
    invoke-interface {p1, v2}, Lg8/p;->subscribe(Lg8/r;)V

    .line 28
    .line 29
    .line 30
    iget-object p1, p0, Ls8/a;->j:Ljava/lang/Object;

    .line 31
    .line 32
    check-cast p1, Lg8/p;

    .line 33
    .line 34
    invoke-interface {p1, v1}, Lg8/p;->subscribe(Lg8/r;)V

    .line 35
    .line 36
    .line 37
    return-void
.end method
