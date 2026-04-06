.class public final Lga/p;
.super Lk9/j;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Ls9/e;


# instance fields
.field public final synthetic j:I

.field public k:I

.field public synthetic l:Ljava/lang/Object;

.field public final synthetic m:Ljava/lang/Object;

.field public final synthetic n:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Lga/z;Ljava/lang/Object;Li9/e;)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, Lga/p;->j:I

    .line 1
    iput-object p1, p0, Lga/p;->n:Ljava/lang/Object;

    iput-object p2, p0, Lga/p;->m:Ljava/lang/Object;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p3}, Lk9/j;-><init>(ILi9/e;)V

    return-void
.end method

.method public constructor <init>(Lha/k;Lia/f;Li9/e;)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, Lga/p;->j:I

    .line 2
    iput-object p1, p0, Lga/p;->m:Ljava/lang/Object;

    iput-object p2, p0, Lga/p;->n:Ljava/lang/Object;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p3}, Lk9/j;-><init>(ILi9/e;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Li9/e;)Li9/e;
    .locals 3

    .line 1
    iget v0, p0, Lga/p;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    new-instance v0, Lga/p;

    .line 7
    .line 8
    iget-object v1, p0, Lga/p;->m:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast v1, Lha/k;

    .line 11
    .line 12
    iget-object v2, p0, Lga/p;->n:Ljava/lang/Object;

    .line 13
    .line 14
    check-cast v2, Lia/f;

    .line 15
    .line 16
    invoke-direct {v0, v1, v2, p2}, Lga/p;-><init>(Lha/k;Lia/f;Li9/e;)V

    .line 17
    .line 18
    .line 19
    iput-object p1, v0, Lga/p;->l:Ljava/lang/Object;

    .line 20
    .line 21
    return-object v0

    .line 22
    :pswitch_0
    new-instance v0, Lga/p;

    .line 23
    .line 24
    iget-object v1, p0, Lga/p;->n:Ljava/lang/Object;

    .line 25
    .line 26
    check-cast v1, Lga/z;

    .line 27
    .line 28
    iget-object v2, p0, Lga/p;->m:Ljava/lang/Object;

    .line 29
    .line 30
    invoke-direct {v0, v1, v2, p2}, Lga/p;-><init>(Lga/z;Ljava/lang/Object;Li9/e;)V

    .line 31
    .line 32
    .line 33
    iput-object p1, v0, Lga/p;->l:Ljava/lang/Object;

    .line 34
    .line 35
    return-object v0

    .line 36
    nop

    .line 37
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    iget v0, p0, Lga/p;->j:I

    .line 2
    .line 3
    check-cast p1, Lea/c0;

    .line 4
    .line 5
    check-cast p2, Li9/e;

    .line 6
    .line 7
    packed-switch v0, :pswitch_data_0

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0, p1, p2}, Lga/p;->create(Ljava/lang/Object;Li9/e;)Li9/e;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    check-cast p1, Lga/p;

    .line 15
    .line 16
    sget-object p2, Ld9/r0;->a:Ld9/r0;

    .line 17
    .line 18
    invoke-virtual {p1, p2}, Lga/p;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    return-object p1

    .line 23
    :pswitch_0
    invoke-virtual {p0, p1, p2}, Lga/p;->create(Ljava/lang/Object;Li9/e;)Li9/e;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    check-cast p1, Lga/p;

    .line 28
    .line 29
    sget-object p2, Ld9/r0;->a:Ld9/r0;

    .line 30
    .line 31
    invoke-virtual {p1, p2}, Lga/p;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    return-object p1

    .line 36
    nop

    .line 37
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    iget v0, p0, Lga/p;->j:I

    .line 2
    .line 3
    iget-object v1, p0, Lga/p;->n:Ljava/lang/Object;

    .line 4
    .line 5
    iget-object v2, p0, Lga/p;->m:Ljava/lang/Object;

    .line 6
    .line 7
    const-string v3, "call to \'resume\' before \'invoke\' with coroutine"

    .line 8
    .line 9
    const/4 v4, 0x1

    .line 10
    sget-object v5, Ld9/r0;->a:Ld9/r0;

    .line 11
    .line 12
    packed-switch v0, :pswitch_data_0

    .line 13
    .line 14
    .line 15
    sget-object v0, Lj9/a;->j:Lj9/a;

    .line 16
    .line 17
    iget v6, p0, Lga/p;->k:I

    .line 18
    .line 19
    if-eqz v6, :cond_1

    .line 20
    .line 21
    if-ne v6, v4, :cond_0

    .line 22
    .line 23
    invoke-static {p1}, Lcom/bumptech/glide/d;->p0(Ljava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    goto :goto_1

    .line 27
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 28
    .line 29
    invoke-direct {p1, v3}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    throw p1

    .line 33
    :cond_1
    invoke-static {p1}, Lcom/bumptech/glide/d;->p0(Ljava/lang/Object;)V

    .line 34
    .line 35
    .line 36
    iget-object p1, p0, Lga/p;->l:Ljava/lang/Object;

    .line 37
    .line 38
    check-cast p1, Lea/c0;

    .line 39
    .line 40
    check-cast v2, Lha/k;

    .line 41
    .line 42
    check-cast v1, Lia/f;

    .line 43
    .line 44
    invoke-virtual {v1, p1}, Lia/f;->h(Lea/c0;)Lga/y;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    iput v4, p0, Lga/p;->k:I

    .line 49
    .line 50
    invoke-static {v2, p1, v4, p0}, Lha/m;->h(Lha/k;Lga/y;ZLi9/e;)Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    if-ne p1, v0, :cond_2

    .line 55
    .line 56
    goto :goto_0

    .line 57
    :cond_2
    move-object p1, v5

    .line 58
    :goto_0
    if-ne p1, v0, :cond_3

    .line 59
    .line 60
    move-object v5, v0

    .line 61
    :cond_3
    :goto_1
    return-object v5

    .line 62
    :pswitch_0
    sget-object v0, Lj9/a;->j:Lj9/a;

    .line 63
    .line 64
    iget v6, p0, Lga/p;->k:I

    .line 65
    .line 66
    if-eqz v6, :cond_5

    .line 67
    .line 68
    if-ne v6, v4, :cond_4

    .line 69
    .line 70
    :try_start_0
    invoke-static {p1}, Lcom/bumptech/glide/d;->p0(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 71
    .line 72
    .line 73
    goto :goto_2

    .line 74
    :catchall_0
    move-exception p1

    .line 75
    goto :goto_3

    .line 76
    :cond_4
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 77
    .line 78
    invoke-direct {p1, v3}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 79
    .line 80
    .line 81
    throw p1

    .line 82
    :cond_5
    invoke-static {p1}, Lcom/bumptech/glide/d;->p0(Ljava/lang/Object;)V

    .line 83
    .line 84
    .line 85
    iget-object p1, p0, Lga/p;->l:Ljava/lang/Object;

    .line 86
    .line 87
    check-cast p1, Lea/c0;

    .line 88
    .line 89
    check-cast v1, Lga/z;

    .line 90
    .line 91
    :try_start_1
    sget p1, Ld9/u;->j:I

    .line 92
    .line 93
    iput v4, p0, Lga/p;->k:I

    .line 94
    .line 95
    invoke-interface {v1, p0, v2}, Lga/z;->e(Li9/e;Ljava/lang/Object;)Ljava/lang/Object;

    .line 96
    .line 97
    .line 98
    move-result-object p1

    .line 99
    if-ne p1, v0, :cond_6

    .line 100
    .line 101
    goto :goto_6

    .line 102
    :cond_6
    :goto_2
    sget p1, Ld9/u;->j:I
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 103
    .line 104
    move-object p1, v5

    .line 105
    goto :goto_4

    .line 106
    :goto_3
    sget v0, Ld9/u;->j:I

    .line 107
    .line 108
    invoke-static {p1}, Lcom/bumptech/glide/d;->D(Ljava/lang/Throwable;)Ld9/t;

    .line 109
    .line 110
    .line 111
    move-result-object p1

    .line 112
    :goto_4
    instance-of v0, p1, Ld9/t;

    .line 113
    .line 114
    if-nez v0, :cond_7

    .line 115
    .line 116
    sget-object p1, Lga/n;->b:Lga/l;

    .line 117
    .line 118
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 119
    .line 120
    .line 121
    goto :goto_5

    .line 122
    :cond_7
    sget-object v0, Lga/n;->b:Lga/l;

    .line 123
    .line 124
    invoke-static {p1}, Ld9/u;->a(Ljava/lang/Object;)Ljava/lang/Throwable;

    .line 125
    .line 126
    .line 127
    move-result-object p1

    .line 128
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 129
    .line 130
    .line 131
    invoke-static {p1}, Lga/l;->a(Ljava/lang/Throwable;)Lga/k;

    .line 132
    .line 133
    .line 134
    move-result-object v5

    .line 135
    :goto_5
    new-instance v0, Lga/n;

    .line 136
    .line 137
    invoke-direct {v0, v5}, Lga/n;-><init>(Ljava/lang/Object;)V

    .line 138
    .line 139
    .line 140
    :goto_6
    return-object v0

    .line 141
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
