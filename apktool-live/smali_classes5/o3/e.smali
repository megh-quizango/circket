.class public abstract Lo3/e;
.super Lo3/k;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# virtual methods
.method public final apply(Ljava/lang/Object;)Z
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/Character;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Character;->charValue()C

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    invoke-virtual {p0, p1}, Lo3/k;->c(C)Z

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    return p1
.end method

.method public d()Lo3/k;
    .locals 1

    .line 1
    new-instance v0, Lo3/j;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lo3/i;-><init>(Lo3/k;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method
