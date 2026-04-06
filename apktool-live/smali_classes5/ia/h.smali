.class public final Lia/h;
.super Lia/g;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# direct methods
.method public constructor <init>(Lha/j;Li9/j;ILga/a;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lha/j;",
            "Li9/j;",
            "I",
            "Lga/a;",
            ")V"
        }
    .end annotation

    .line 4
    invoke-direct {p0, p1, p2, p3, p4}, Lia/g;-><init>(Lha/j;Li9/j;ILga/a;)V

    return-void
.end method

.method public synthetic constructor <init>(Lha/j;Li9/j;ILga/a;ILkotlin/jvm/internal/k;)V
    .locals 0

    and-int/lit8 p6, p5, 0x2

    if-eqz p6, :cond_0

    .line 1
    sget-object p2, Li9/k;->j:Li9/k;

    :cond_0
    and-int/lit8 p6, p5, 0x4

    if-eqz p6, :cond_1

    const/4 p3, -0x3

    :cond_1
    and-int/lit8 p5, p5, 0x8

    if-eqz p5, :cond_2

    .line 2
    sget-object p4, Lga/a;->j:Lga/a;

    .line 3
    :cond_2
    invoke-direct {p0, p1, p2, p3, p4}, Lia/h;-><init>(Lha/j;Li9/j;ILga/a;)V

    return-void
.end method


# virtual methods
.method public final f(Li9/j;ILga/a;)Lia/f;
    .locals 2

    .line 1
    new-instance v0, Lia/h;

    .line 2
    .line 3
    iget-object v1, p0, Lia/g;->m:Lha/j;

    .line 4
    .line 5
    invoke-direct {v0, v1, p1, p2, p3}, Lia/h;-><init>(Lha/j;Li9/j;ILga/a;)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method

.method public final g()Lha/j;
    .locals 1

    .line 1
    iget-object v0, p0, Lia/g;->m:Lha/j;

    .line 2
    .line 3
    return-object v0
.end method

.method public final i(Lha/k;Li9/e;)Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lia/g;->m:Lha/j;

    .line 2
    .line 3
    invoke-interface {v0, p1, p2}, Lha/j;->collect(Lha/k;Li9/e;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    sget-object p2, Lj9/a;->j:Lj9/a;

    .line 8
    .line 9
    if-ne p1, p2, :cond_0

    .line 10
    .line 11
    return-object p1

    .line 12
    :cond_0
    sget-object p1, Ld9/r0;->a:Ld9/r0;

    .line 13
    .line 14
    return-object p1
.end method
