.class public final Lha/d;
.super Lha/f;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# instance fields
.field public final n:Ls9/e;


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
    invoke-direct {p0, p1, p2, p3, p4}, Lha/f;-><init>(Ls9/e;Li9/j;ILga/a;)V

    .line 5
    iput-object p1, p0, Lha/d;->n:Ls9/e;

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
    invoke-direct {p0, p1, p2, p3, p4}, Lha/d;-><init>(Ls9/e;Li9/j;ILga/a;)V

    return-void
.end method


# virtual methods
.method public final e(Lga/w;Li9/e;)Ljava/lang/Object;
    .locals 4

    .line 1
    instance-of v0, p2, Lha/c;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Lha/c;

    .line 7
    .line 8
    iget v1, v0, Lha/c;->m:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lha/c;->m:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lha/c;

    .line 21
    .line 22
    check-cast p2, Lk9/c;

    .line 23
    .line 24
    invoke-direct {v0, p0, p2}, Lha/c;-><init>(Lha/d;Lk9/c;)V

    .line 25
    .line 26
    .line 27
    :goto_0
    iget-object p2, v0, Lha/c;->k:Ljava/lang/Object;

    .line 28
    .line 29
    sget-object v1, Lj9/a;->j:Lj9/a;

    .line 30
    .line 31
    iget v2, v0, Lha/c;->m:I

    .line 32
    .line 33
    const/4 v3, 0x1

    .line 34
    if-eqz v2, :cond_2

    .line 35
    .line 36
    if-ne v2, v3, :cond_1

    .line 37
    .line 38
    iget-object p1, v0, Lha/c;->j:Lga/w;

    .line 39
    .line 40
    invoke-static {p2}, Lcom/bumptech/glide/d;->p0(Ljava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    goto :goto_1

    .line 44
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 45
    .line 46
    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    .line 47
    .line 48
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    throw p1

    .line 52
    :cond_2
    invoke-static {p2}, Lcom/bumptech/glide/d;->p0(Ljava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    iput-object p1, v0, Lha/c;->j:Lga/w;

    .line 56
    .line 57
    iput v3, v0, Lha/c;->m:I

    .line 58
    .line 59
    invoke-super {p0, p1, v0}, Lha/f;->e(Lga/w;Li9/e;)Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object p2

    .line 63
    if-ne p2, v1, :cond_3

    .line 64
    .line 65
    return-object v1

    .line 66
    :cond_3
    :goto_1
    check-cast p1, Lga/i;

    .line 67
    .line 68
    iget-object p1, p1, Lga/i;->m:Lga/h;

    .line 69
    .line 70
    invoke-interface {p1}, Lga/z;->r()Z

    .line 71
    .line 72
    .line 73
    move-result p1

    .line 74
    if-eqz p1, :cond_4

    .line 75
    .line 76
    sget-object p1, Ld9/r0;->a:Ld9/r0;

    .line 77
    .line 78
    return-object p1

    .line 79
    :cond_4
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 80
    .line 81
    const-string p2, "\'awaitClose { yourCallbackOrListener.cancel() }\' should be used in the end of callbackFlow block.\nOtherwise, a callback/listener may leak in case of external cancellation.\nSee callbackFlow API documentation for the details."

    .line 82
    .line 83
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 84
    .line 85
    .line 86
    throw p1
.end method

.method public final f(Li9/j;ILga/a;)Lia/f;
    .locals 2

    .line 1
    new-instance v0, Lha/d;

    .line 2
    .line 3
    iget-object v1, p0, Lha/d;->n:Ls9/e;

    .line 4
    .line 5
    invoke-direct {v0, v1, p1, p2, p3}, Lha/d;-><init>(Ls9/e;Li9/j;ILga/a;)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method
