.class public final Ls8/i7;
.super Ls8/a;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# instance fields
.field public final k:Lg8/p;

.field public final l:Z


# direct methods
.method public constructor <init>(Lg8/p;Lg8/p;Z)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lg8/p;",
            "Lg8/p;",
            "Z)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, Ls8/a;-><init>(Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Ls8/i7;->k:Lg8/p;

    .line 5
    .line 6
    iput-boolean p3, p0, Ls8/i7;->l:Z

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final subscribeActual(Lg8/r;)V
    .locals 3

    .line 1
    iget-object v0, p0, Ls8/a;->j:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lg8/p;

    .line 4
    .line 5
    new-instance v1, Lz8/e;

    .line 6
    .line 7
    invoke-direct {v1, p1}, Lz8/e;-><init>(Lg8/r;)V

    .line 8
    .line 9
    .line 10
    iget-boolean p1, p0, Ls8/i7;->l:Z

    .line 11
    .line 12
    iget-object v2, p0, Ls8/i7;->k:Lg8/p;

    .line 13
    .line 14
    if-eqz p1, :cond_0

    .line 15
    .line 16
    new-instance p1, Ls8/f7;

    .line 17
    .line 18
    invoke-direct {p1, v1, v2}, Ls8/f7;-><init>(Lz8/e;Lg8/p;)V

    .line 19
    .line 20
    .line 21
    invoke-interface {v0, p1}, Lg8/p;->subscribe(Lg8/r;)V

    .line 22
    .line 23
    .line 24
    return-void

    .line 25
    :cond_0
    new-instance p1, Ls8/g7;

    .line 26
    .line 27
    invoke-direct {p1, v1, v2}, Ls8/h7;-><init>(Lz8/e;Lg8/p;)V

    .line 28
    .line 29
    .line 30
    invoke-interface {v0, p1}, Lg8/p;->subscribe(Lg8/r;)V

    .line 31
    .line 32
    .line 33
    return-void
.end method
