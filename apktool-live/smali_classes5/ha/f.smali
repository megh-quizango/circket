.class public Lha/f;
.super Lia/f;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# instance fields
.field public final m:Ls9/e;


# direct methods
.method public constructor <init>(Ls9/e;Li9/j;ILga/a;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ls9/e;",
            "Li9/j;",
            "I",
            "Lga/a;",
            ")V"
        }
    .end annotation

    .line 4
    invoke-direct {p0, p2, p3, p4}, Lia/f;-><init>(Li9/j;ILga/a;)V

    .line 5
    iput-object p1, p0, Lha/f;->m:Ls9/e;

    return-void
.end method

.method public synthetic constructor <init>(Ls9/e;Li9/j;ILga/a;ILkotlin/jvm/internal/k;)V
    .locals 0

    and-int/lit8 p6, p5, 0x2

    if-eqz p6, :cond_0

    .line 1
    sget-object p2, Li9/k;->j:Li9/k;

    :cond_0
    and-int/lit8 p6, p5, 0x4

    if-eqz p6, :cond_1

    const/4 p3, -0x2

    :cond_1
    and-int/lit8 p5, p5, 0x8

    if-eqz p5, :cond_2

    .line 2
    sget-object p4, Lga/a;->j:Lga/a;

    .line 3
    :cond_2
    invoke-direct {p0, p1, p2, p3, p4}, Lha/f;-><init>(Ls9/e;Li9/j;ILga/a;)V

    return-void
.end method


# virtual methods
.method public e(Lga/w;Li9/e;)Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lha/f;->m:Ls9/e;

    .line 2
    .line 3
    invoke-interface {v0, p1, p2}, Ls9/e;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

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

.method public f(Li9/j;ILga/a;)Lia/f;
    .locals 2

    .line 1
    new-instance v0, Lha/f;

    .line 2
    .line 3
    iget-object v1, p0, Lha/f;->m:Ls9/e;

    .line 4
    .line 5
    invoke-direct {v0, v1, p1, p2, p3}, Lha/f;-><init>(Ls9/e;Li9/j;ILga/a;)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method

.method public final toString()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const-string v1, "block["

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v1, p0, Lha/f;->m:Ls9/e;

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    const-string v1, "] -> "

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    invoke-super {p0}, Lia/f;->toString()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    return-object v0
.end method
