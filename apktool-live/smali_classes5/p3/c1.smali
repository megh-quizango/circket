.class public final Lp3/c1;
.super Lp3/n0;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# instance fields
.field public final transient k:Lp3/u0;


# direct methods
.method public constructor <init>(Lp3/u0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/util/AbstractCollection;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lp3/c1;->k:Lp3/u0;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final b(I[Ljava/lang/Object;)I
    .locals 2

    .line 1
    iget-object v0, p0, Lp3/c1;->k:Lp3/u0;

    .line 2
    .line 3
    iget-object v0, v0, Lp3/u0;->n:Lp3/p2;

    .line 4
    .line 5
    invoke-virtual {v0}, Lp3/x0;->d()Lp3/n0;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Lp3/s0;

    .line 10
    .line 11
    const/4 v1, 0x0

    .line 12
    invoke-virtual {v0, v1}, Lp3/s0;->l(I)Lp3/q0;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    :goto_0
    invoke-virtual {v0}, Lp3/a;->hasNext()Z

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    if-eqz v1, :cond_0

    .line 21
    .line 22
    invoke-virtual {v0}, Lp3/a;->next()Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    check-cast v1, Lp3/n0;

    .line 27
    .line 28
    invoke-virtual {v1, p1, p2}, Lp3/n0;->b(I[Ljava/lang/Object;)I

    .line 29
    .line 30
    .line 31
    move-result p1

    .line 32
    goto :goto_0

    .line 33
    :cond_0
    return p1
.end method

.method public final contains(Ljava/lang/Object;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lp3/c1;->k:Lp3/u0;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lp3/u0;->c(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public final g()Lp3/c3;
    .locals 2

    .line 1
    iget-object v0, p0, Lp3/c1;->k:Lp3/u0;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    new-instance v1, Lp3/z0;

    .line 7
    .line 8
    invoke-direct {v1, v0}, Lp3/z0;-><init>(Lp3/u0;)V

    .line 9
    .line 10
    .line 11
    return-object v1
.end method

.method public final size()I
    .locals 1

    .line 1
    iget-object v0, p0, Lp3/c1;->k:Lp3/u0;

    .line 2
    .line 3
    iget v0, v0, Lp3/u0;->o:I

    .line 4
    .line 5
    return v0
.end method
