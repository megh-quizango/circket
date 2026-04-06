.class public final Ls8/y9;
.super Ls8/a;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# instance fields
.field public final k:Lg8/p;

.field public final l:Lk8/n;

.field public final m:I


# direct methods
.method public constructor <init>(Lg8/p;Lg8/p;Lk8/n;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lg8/p;",
            "Lg8/p;",
            "Lk8/n;",
            "I)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, Ls8/a;-><init>(Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Ls8/y9;->k:Lg8/p;

    .line 5
    .line 6
    iput-object p3, p0, Ls8/y9;->l:Lk8/n;

    .line 7
    .line 8
    iput p4, p0, Ls8/y9;->m:I

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final subscribeActual(Lg8/r;)V
    .locals 5

    .line 1
    iget-object v0, p0, Ls8/a;->j:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lg8/p;

    .line 4
    .line 5
    new-instance v1, Ls8/w9;

    .line 6
    .line 7
    new-instance v2, Lz8/e;

    .line 8
    .line 9
    invoke-direct {v2, p1}, Lz8/e;-><init>(Lg8/r;)V

    .line 10
    .line 11
    .line 12
    iget-object p1, p0, Ls8/y9;->l:Lk8/n;

    .line 13
    .line 14
    iget v3, p0, Ls8/y9;->m:I

    .line 15
    .line 16
    iget-object v4, p0, Ls8/y9;->k:Lg8/p;

    .line 17
    .line 18
    invoke-direct {v1, v2, v4, p1, v3}, Ls8/w9;-><init>(Lz8/e;Lg8/p;Lk8/n;I)V

    .line 19
    .line 20
    .line 21
    invoke-interface {v0, v1}, Lg8/p;->subscribe(Lg8/r;)V

    .line 22
    .line 23
    .line 24
    return-void
.end method
