.class public final Lva/a0;
.super Lk9/i;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Ls9/f;


# instance fields
.field public j:I

.field public synthetic k:Ld9/c;

.field public final synthetic l:Lva/c0;


# direct methods
.method public constructor <init>(Lva/c0;Li9/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lva/a0;->l:Lva/c0;

    .line 2
    .line 3
    const/4 p1, 0x3

    .line 4
    invoke-direct {p0, p1, p2}, Lk9/i;-><init>(ILi9/e;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    check-cast p1, Ld9/c;

    .line 2
    .line 3
    check-cast p2, Ld9/r0;

    .line 4
    .line 5
    check-cast p3, Li9/e;

    .line 6
    .line 7
    new-instance p2, Lva/a0;

    .line 8
    .line 9
    iget-object v0, p0, Lva/a0;->l:Lva/c0;

    .line 10
    .line 11
    invoke-direct {p2, v0, p3}, Lva/a0;-><init>(Lva/c0;Li9/e;)V

    .line 12
    .line 13
    .line 14
    iput-object p1, p2, Lva/a0;->k:Ld9/c;

    .line 15
    .line 16
    sget-object p1, Ld9/r0;->a:Ld9/r0;

    .line 17
    .line 18
    invoke-virtual {p2, p1}, Lva/a0;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    iget-object v0, p0, Lva/a0;->l:Lva/c0;

    .line 2
    .line 3
    iget-object v1, v0, Lva/c0;->a:Lva/a;

    .line 4
    .line 5
    sget-object v2, Lj9/a;->j:Lj9/a;

    .line 6
    .line 7
    iget v3, p0, Lva/a0;->j:I

    .line 8
    .line 9
    const/4 v4, 0x1

    .line 10
    if-eqz v3, :cond_1

    .line 11
    .line 12
    if-ne v3, v4, :cond_0

    .line 13
    .line 14
    invoke-static {p1}, Lcom/bumptech/glide/d;->p0(Ljava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 19
    .line 20
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 21
    .line 22
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    throw p1

    .line 26
    :cond_1
    invoke-static {p1}, Lcom/bumptech/glide/d;->p0(Ljava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    iget-object p1, p0, Lva/a0;->k:Ld9/c;

    .line 30
    .line 31
    invoke-virtual {v1}, Lva/a;->s()B

    .line 32
    .line 33
    .line 34
    move-result v3

    .line 35
    if-ne v3, v4, :cond_2

    .line 36
    .line 37
    invoke-virtual {v0, v4}, Lva/c0;->d(Z)Lua/w;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    return-object p1

    .line 42
    :cond_2
    const/4 v5, 0x0

    .line 43
    if-nez v3, :cond_3

    .line 44
    .line 45
    invoke-virtual {v0, v5}, Lva/c0;->d(Z)Lua/w;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    return-object p1

    .line 50
    :cond_3
    const/4 v6, 0x6

    .line 51
    if-ne v3, v6, :cond_5

    .line 52
    .line 53
    iput v4, p0, Lva/a0;->j:I

    .line 54
    .line 55
    invoke-static {v0, p1, p0}, Lva/c0;->a(Lva/c0;Ld9/c;Lk9/a;)Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    if-ne p1, v2, :cond_4

    .line 60
    .line 61
    return-object v2

    .line 62
    :cond_4
    :goto_0
    check-cast p1, Lua/i;

    .line 63
    .line 64
    return-object p1

    .line 65
    :cond_5
    const/16 p1, 0x8

    .line 66
    .line 67
    if-ne v3, p1, :cond_6

    .line 68
    .line 69
    invoke-virtual {v0}, Lva/c0;->c()Lua/c;

    .line 70
    .line 71
    .line 72
    move-result-object p1

    .line 73
    return-object p1

    .line 74
    :cond_6
    const-string p1, "Can\'t begin reading element, unexpected token"

    .line 75
    .line 76
    const/4 v0, 0x0

    .line 77
    invoke-static {v1, p1, v5, v0, v6}, Lva/a;->n(Lva/a;Ljava/lang/String;ILjava/lang/String;I)V

    .line 78
    .line 79
    .line 80
    throw v0
.end method
