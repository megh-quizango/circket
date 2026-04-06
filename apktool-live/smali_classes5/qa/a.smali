.class public abstract Lqa/a;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# direct methods
.method public static final a(Lz9/c;Lpa/b;)Lta/c1;
    .locals 1

    .line 1
    const-string v0, "elementSerializer"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/s;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lta/c1;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, Lta/c1;-><init>(Lz9/c;Lpa/b;)V

    .line 9
    .line 10
    .line 11
    return-object v0
.end method

.method public static final b(Lpa/b;)Lta/e;
    .locals 1

    .line 1
    const-string v0, "elementSerializer"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/s;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lta/e;

    .line 7
    .line 8
    invoke-direct {v0, p0}, Lta/e;-><init>(Lpa/b;)V

    .line 9
    .line 10
    .line 11
    return-object v0
.end method

.method public static final c(Lpa/b;)Lpa/b;
    .locals 1

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/s;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p0}, Lpa/i;->getDescriptor()Lra/p;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-interface {v0}, Lra/p;->b()Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    return-object p0

    .line 17
    :cond_0
    new-instance v0, Lta/r0;

    .line 18
    .line 19
    invoke-direct {v0, p0}, Lta/r0;-><init>(Lpa/b;)V

    .line 20
    .line 21
    .line 22
    return-object v0
.end method
