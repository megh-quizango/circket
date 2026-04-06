.class public final Ls8/ia;
.super Ls8/a;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# instance fields
.field public final k:Lk8/c;

.field public final l:Lg8/p;


# direct methods
.method public constructor <init>(Lg8/p;Lk8/c;Lg8/p;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lg8/p;",
            "Lk8/c;",
            "Lg8/p;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, Ls8/a;-><init>(Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Ls8/ia;->k:Lk8/c;

    .line 5
    .line 6
    iput-object p3, p0, Ls8/ia;->l:Lg8/p;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final subscribeActual(Lg8/r;)V
    .locals 2

    .line 1
    new-instance v0, Lz8/e;

    .line 2
    .line 3
    invoke-direct {v0, p1}, Lz8/e;-><init>(Lg8/r;)V

    .line 4
    .line 5
    .line 6
    new-instance p1, Ls8/ha;

    .line 7
    .line 8
    iget-object v1, p0, Ls8/ia;->k:Lk8/c;

    .line 9
    .line 10
    invoke-direct {p1, v0, v1}, Ls8/ha;-><init>(Lz8/e;Lk8/c;)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {v0, p1}, Lz8/e;->onSubscribe(Li8/b;)V

    .line 14
    .line 15
    .line 16
    new-instance v0, Ls8/u1;

    .line 17
    .line 18
    const/4 v1, 0x2

    .line 19
    invoke-direct {v0, p1, v1}, Ls8/u1;-><init>(Lg8/r;I)V

    .line 20
    .line 21
    .line 22
    iget-object v1, p0, Ls8/ia;->l:Lg8/p;

    .line 23
    .line 24
    invoke-interface {v1, v0}, Lg8/p;->subscribe(Lg8/r;)V

    .line 25
    .line 26
    .line 27
    iget-object v0, p0, Ls8/a;->j:Ljava/lang/Object;

    .line 28
    .line 29
    check-cast v0, Lg8/p;

    .line 30
    .line 31
    invoke-interface {v0, p1}, Lg8/p;->subscribe(Lg8/r;)V

    .line 32
    .line 33
    .line 34
    return-void
.end method
