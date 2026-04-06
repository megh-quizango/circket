.class public abstract Lp3/g1;
.super Lp3/n0;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Lp3/d2;


# static fields
.field public static final synthetic m:I


# instance fields
.field public transient k:Lp3/k2;

.field public transient l:Lp3/i1;


# virtual methods
.method public final a()Lp3/s0;
    .locals 2

    .line 1
    iget-object v0, p0, Lp3/g1;->k:Lp3/k2;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-super {p0}, Lp3/n0;->a()Lp3/s0;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    move-object v1, v0

    .line 10
    check-cast v1, Lp3/k2;

    .line 11
    .line 12
    iput-object v1, p0, Lp3/g1;->k:Lp3/k2;

    .line 13
    .line 14
    :cond_0
    return-object v0
.end method

.method public final b(I[Ljava/lang/Object;)I
    .locals 4

    .line 1
    invoke-virtual {p0}, Lp3/g1;->i()Lp3/i1;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lp3/n0;->g()Lp3/c3;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    check-cast v1, Lp3/f2;

    .line 20
    .line 21
    invoke-virtual {v1}, Lp3/f2;->a()I

    .line 22
    .line 23
    .line 24
    move-result v2

    .line 25
    add-int/2addr v2, p1

    .line 26
    iget-object v3, v1, Lp3/f2;->a:Ljava/lang/Object;

    .line 27
    .line 28
    invoke-static {p2, p1, v2, v3}, Ljava/util/Arrays;->fill([Ljava/lang/Object;IILjava/lang/Object;)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {v1}, Lp3/f2;->a()I

    .line 32
    .line 33
    .line 34
    move-result v1

    .line 35
    add-int/2addr p1, v1

    .line 36
    goto :goto_0

    .line 37
    :cond_0
    return p1
.end method

.method public final contains(Ljava/lang/Object;)Z
    .locals 1

    .line 1
    move-object v0, p0

    .line 2
    check-cast v0, Lp3/q2;

    .line 3
    .line 4
    iget-object v0, v0, Lp3/q2;->n:Lp3/g2;

    .line 5
    .line 6
    invoke-virtual {v0, p1}, Lp3/g2;->b(Ljava/lang/Object;)I

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    if-lez p1, :cond_0

    .line 11
    .line 12
    const/4 p1, 0x1

    .line 13
    return p1

    .line 14
    :cond_0
    const/4 p1, 0x0

    .line 15
    return p1
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 4

    .line 1
    if-ne p1, p0, :cond_0

    .line 2
    .line 3
    goto :goto_0

    .line 4
    :cond_0
    instance-of v0, p1, Lp3/d2;

    .line 5
    .line 6
    if-eqz v0, :cond_4

    .line 7
    .line 8
    check-cast p1, Lp3/d2;

    .line 9
    .line 10
    move-object v0, p0

    .line 11
    check-cast v0, Lp3/q2;

    .line 12
    .line 13
    invoke-virtual {v0}, Lp3/q2;->size()I

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    invoke-interface {p1}, Ljava/util/Collection;->size()I

    .line 18
    .line 19
    .line 20
    move-result v2

    .line 21
    if-ne v1, v2, :cond_4

    .line 22
    .line 23
    invoke-virtual {p0}, Lp3/g1;->i()Lp3/i1;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    invoke-interface {v1}, Ljava/util/Set;->size()I

    .line 28
    .line 29
    .line 30
    move-result v1

    .line 31
    check-cast p1, Lp3/g1;

    .line 32
    .line 33
    invoke-virtual {p1}, Lp3/g1;->i()Lp3/i1;

    .line 34
    .line 35
    .line 36
    move-result-object v2

    .line 37
    invoke-interface {v2}, Ljava/util/Set;->size()I

    .line 38
    .line 39
    .line 40
    move-result v2

    .line 41
    if-eq v1, v2, :cond_1

    .line 42
    .line 43
    goto :goto_1

    .line 44
    :cond_1
    invoke-virtual {p1}, Lp3/g1;->i()Lp3/i1;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    :cond_2
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 53
    .line 54
    .line 55
    move-result v1

    .line 56
    if-eqz v1, :cond_3

    .line 57
    .line 58
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    move-result-object v1

    .line 62
    check-cast v1, Lp3/f2;

    .line 63
    .line 64
    iget-object v2, v1, Lp3/f2;->a:Ljava/lang/Object;

    .line 65
    .line 66
    iget-object v3, v0, Lp3/q2;->n:Lp3/g2;

    .line 67
    .line 68
    invoke-virtual {v3, v2}, Lp3/g2;->b(Ljava/lang/Object;)I

    .line 69
    .line 70
    .line 71
    move-result v2

    .line 72
    invoke-virtual {v1}, Lp3/f2;->a()I

    .line 73
    .line 74
    .line 75
    move-result v1

    .line 76
    if-eq v2, v1, :cond_2

    .line 77
    .line 78
    goto :goto_1

    .line 79
    :cond_3
    :goto_0
    const/4 p1, 0x1

    .line 80
    return p1

    .line 81
    :cond_4
    :goto_1
    const/4 p1, 0x0

    .line 82
    return p1
.end method

.method public final g()Lp3/c3;
    .locals 2

    .line 1
    invoke-virtual {p0}, Lp3/g1;->i()Lp3/i1;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lp3/n0;->g()Lp3/c3;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    new-instance v1, Lp3/d1;

    .line 10
    .line 11
    invoke-direct {v1, v0}, Lp3/d1;-><init>(Lp3/c3;)V

    .line 12
    .line 13
    .line 14
    return-object v1
.end method

.method public abstract h()Lp3/i1;
.end method

.method public final hashCode()I
    .locals 1

    .line 1
    invoke-virtual {p0}, Lp3/g1;->i()Lp3/i1;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Lp3/v;->l(Ljava/util/Set;)I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    return v0
.end method

.method public final i()Lp3/i1;
    .locals 2

    .line 1
    iget-object v0, p0, Lp3/g1;->l:Lp3/i1;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    invoke-virtual {p0}, Ljava/util/AbstractCollection;->isEmpty()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    sget-object v0, Lp3/r2;->s:Lp3/r2;

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    new-instance v0, Lp3/f1;

    .line 15
    .line 16
    const/4 v1, 0x0

    .line 17
    invoke-direct {v0, p0, v1}, Lp3/f1;-><init>(Lp3/g1;I)V

    .line 18
    .line 19
    .line 20
    :goto_0
    iput-object v0, p0, Lp3/g1;->l:Lp3/i1;

    .line 21
    .line 22
    :cond_1
    return-object v0
.end method

.method public final toString()Ljava/lang/String;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lp3/g1;->i()Lp3/i1;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method
