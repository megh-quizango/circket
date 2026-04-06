.class public final Lha/k0;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Lha/k;


# instance fields
.field public final synthetic j:Ls9/e;

.field public final synthetic k:Lkotlin/jvm/internal/l0;


# direct methods
.method public constructor <init>(Ls9/e;Lkotlin/jvm/internal/l0;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lha/k0;->j:Ls9/e;

    .line 2
    .line 3
    iput-object p2, p0, Lha/k0;->k:Lkotlin/jvm/internal/l0;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final emit(Ljava/lang/Object;Li9/e;)Ljava/lang/Object;
    .locals 4

    .line 1
    instance-of v0, p2, Lha/j0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Lha/j0;

    .line 7
    .line 8
    iget v1, v0, Lha/j0;->l:I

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
    iput v1, v0, Lha/j0;->l:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lha/j0;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, Lha/j0;-><init>(Lha/k0;Li9/e;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, Lha/j0;->k:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lj9/a;->j:Lj9/a;

    .line 28
    .line 29
    iget v2, v0, Lha/j0;->l:I

    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    if-eqz v2, :cond_2

    .line 33
    .line 34
    if-ne v2, v3, :cond_1

    .line 35
    .line 36
    iget-object p1, v0, Lha/j0;->n:Ljava/lang/Object;

    .line 37
    .line 38
    iget-object v0, v0, Lha/j0;->j:Lha/k0;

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
    iput-object p0, v0, Lha/j0;->j:Lha/k0;

    .line 56
    .line 57
    iput-object p1, v0, Lha/j0;->n:Ljava/lang/Object;

    .line 58
    .line 59
    iput v3, v0, Lha/j0;->l:I

    .line 60
    .line 61
    iget-object p2, p0, Lha/k0;->j:Ls9/e;

    .line 62
    .line 63
    invoke-interface {p2, p1, v0}, Ls9/e;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    move-result-object p2

    .line 67
    if-ne p2, v1, :cond_3

    .line 68
    .line 69
    return-object v1

    .line 70
    :cond_3
    move-object v0, p0

    .line 71
    :goto_1
    check-cast p2, Ljava/lang/Boolean;

    .line 72
    .line 73
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 74
    .line 75
    .line 76
    move-result p2

    .line 77
    if-nez p2, :cond_4

    .line 78
    .line 79
    sget-object p1, Ld9/r0;->a:Ld9/r0;

    .line 80
    .line 81
    return-object p1

    .line 82
    :cond_4
    iget-object p2, v0, Lha/k0;->k:Lkotlin/jvm/internal/l0;

    .line 83
    .line 84
    iput-object p1, p2, Lkotlin/jvm/internal/l0;->j:Ljava/lang/Object;

    .line 85
    .line 86
    new-instance p1, Lia/a;

    .line 87
    .line 88
    invoke-direct {p1, v0}, Lia/a;-><init>(Ljava/lang/Object;)V

    .line 89
    .line 90
    .line 91
    throw p1
.end method
