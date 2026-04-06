.class public final Ls8/w1;
.super Lg8/l;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# instance fields
.field public final j:Lg8/p;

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
    invoke-direct {p0}, Lg8/l;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ls8/w1;->j:Lg8/p;

    .line 5
    .line 6
    iput-object p2, p0, Ls8/w1;->k:Lg8/p;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final subscribeActual(Lg8/r;)V
    .locals 2

    .line 1
    new-instance v0, Ll8/g;

    .line 2
    .line 3
    invoke-direct {v0}, Ll8/g;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-interface {p1, v0}, Lg8/r;->onSubscribe(Li8/b;)V

    .line 7
    .line 8
    .line 9
    new-instance v1, Ls8/v1;

    .line 10
    .line 11
    invoke-direct {v1, p0, v0, p1}, Ls8/v1;-><init>(Ls8/w1;Ll8/g;Lg8/r;)V

    .line 12
    .line 13
    .line 14
    iget-object p1, p0, Ls8/w1;->k:Lg8/p;

    .line 15
    .line 16
    invoke-interface {p1, v1}, Lg8/p;->subscribe(Lg8/r;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method
