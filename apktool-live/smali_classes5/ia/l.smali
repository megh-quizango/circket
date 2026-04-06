.class public final Lia/l;
.super Lia/g;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# instance fields
.field public final n:Ls9/f;


# direct methods
.method public constructor <init>(Ls9/f;Lha/j;Li9/j;ILga/a;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ls9/f;",
            "Lha/j;",
            "Li9/j;",
            "I",
            "Lga/a;",
            ")V"
        }
    .end annotation

    .line 4
    invoke-direct {p0, p2, p3, p4, p5}, Lia/g;-><init>(Lha/j;Li9/j;ILga/a;)V

    .line 5
    iput-object p1, p0, Lia/l;->n:Ls9/f;

    return-void
.end method

.method public synthetic constructor <init>(Ls9/f;Lha/j;Li9/j;ILga/a;ILkotlin/jvm/internal/k;)V
    .locals 6

    and-int/lit8 p7, p6, 0x4

    if-eqz p7, :cond_0

    .line 1
    sget-object p3, Li9/k;->j:Li9/k;

    :cond_0
    move-object v3, p3

    and-int/lit8 p3, p6, 0x8

    if-eqz p3, :cond_1

    const/4 p4, -0x2

    :cond_1
    move v4, p4

    and-int/lit8 p3, p6, 0x10

    if-eqz p3, :cond_2

    .line 2
    sget-object p5, Lga/a;->j:Lga/a;

    :cond_2
    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object v5, p5

    .line 3
    invoke-direct/range {v0 .. v5}, Lia/l;-><init>(Ls9/f;Lha/j;Li9/j;ILga/a;)V

    return-void
.end method


# virtual methods
.method public final f(Li9/j;ILga/a;)Lia/f;
    .locals 6

    .line 1
    new-instance v0, Lia/l;

    .line 2
    .line 3
    iget-object v1, p0, Lia/l;->n:Ls9/f;

    .line 4
    .line 5
    iget-object v2, p0, Lia/g;->m:Lha/j;

    .line 6
    .line 7
    move-object v3, p1

    .line 8
    move v4, p2

    .line 9
    move-object v5, p3

    .line 10
    invoke-direct/range {v0 .. v5}, Lia/l;-><init>(Ls9/f;Lha/j;Li9/j;ILga/a;)V

    .line 11
    .line 12
    .line 13
    return-object v0
.end method

.method public final i(Lha/k;Li9/e;)Ljava/lang/Object;
    .locals 2

    .line 1
    new-instance v0, Lia/i;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, p1, v1}, Lia/i;-><init>(Lia/l;Lha/k;Li9/e;)V

    .line 5
    .line 6
    .line 7
    invoke-static {v0, p2}, Lcom/bumptech/glide/d;->B(Ls9/e;Li9/e;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    sget-object p2, Lj9/a;->j:Lj9/a;

    .line 12
    .line 13
    if-ne p1, p2, :cond_0

    .line 14
    .line 15
    return-object p1

    .line 16
    :cond_0
    sget-object p1, Ld9/r0;->a:Ld9/r0;

    .line 17
    .line 18
    return-object p1
.end method
