.class public final Ls8/a4;
.super Ls8/a;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# instance fields
.field public final k:Lg8/p;

.field public final l:Lk8/n;

.field public final m:Lk8/n;

.field public final n:Lk8/c;


# direct methods
.method public constructor <init>(Lg8/p;Lg8/p;Lk8/n;Lk8/n;Lk8/c;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lg8/p;",
            "Lg8/p;",
            "Lk8/n;",
            "Lk8/n;",
            "Lk8/c;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, Ls8/a;-><init>(Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Ls8/a4;->k:Lg8/p;

    .line 5
    .line 6
    iput-object p3, p0, Ls8/a4;->l:Lk8/n;

    .line 7
    .line 8
    iput-object p4, p0, Ls8/a4;->m:Lk8/n;

    .line 9
    .line 10
    iput-object p5, p0, Ls8/a4;->n:Lk8/c;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final subscribeActual(Lg8/r;)V
    .locals 6

    .line 1
    new-instance v0, Ls8/w3;

    .line 2
    .line 3
    iget-object v4, p0, Ls8/a4;->n:Lk8/c;

    .line 4
    .line 5
    const/4 v5, 0x0

    .line 6
    iget-object v2, p0, Ls8/a4;->l:Lk8/n;

    .line 7
    .line 8
    iget-object v3, p0, Ls8/a4;->m:Lk8/n;

    .line 9
    .line 10
    move-object v1, p1

    .line 11
    invoke-direct/range {v0 .. v5}, Ls8/w3;-><init>(Lg8/r;Lk8/n;Lk8/n;Lk8/c;I)V

    .line 12
    .line 13
    .line 14
    invoke-interface {v1, v0}, Lg8/r;->onSubscribe(Li8/b;)V

    .line 15
    .line 16
    .line 17
    new-instance p1, Ls8/z3;

    .line 18
    .line 19
    const/4 v1, 0x1

    .line 20
    invoke-direct {p1, v0, v1}, Ls8/z3;-><init>(Ls8/x3;Z)V

    .line 21
    .line 22
    .line 23
    iget-object v1, v0, Ls8/w3;->m:Li8/a;

    .line 24
    .line 25
    invoke-virtual {v1, p1}, Li8/a;->a(Li8/b;)Z

    .line 26
    .line 27
    .line 28
    new-instance v2, Ls8/z3;

    .line 29
    .line 30
    const/4 v3, 0x0

    .line 31
    invoke-direct {v2, v0, v3}, Ls8/z3;-><init>(Ls8/x3;Z)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {v1, v2}, Li8/a;->a(Li8/b;)Z

    .line 35
    .line 36
    .line 37
    iget-object v0, p0, Ls8/a;->j:Ljava/lang/Object;

    .line 38
    .line 39
    check-cast v0, Lg8/p;

    .line 40
    .line 41
    invoke-interface {v0, p1}, Lg8/p;->subscribe(Lg8/r;)V

    .line 42
    .line 43
    .line 44
    iget-object p1, p0, Ls8/a4;->k:Lg8/p;

    .line 45
    .line 46
    invoke-interface {p1, v2}, Lg8/p;->subscribe(Lg8/r;)V

    .line 47
    .line 48
    .line 49
    return-void
.end method
