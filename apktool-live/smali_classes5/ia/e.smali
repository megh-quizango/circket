.class public final Lia/e;
.super Lk9/j;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Ls9/e;


# instance fields
.field public final synthetic j:I

.field public k:I

.field public synthetic l:Ljava/lang/Object;

.field public final synthetic m:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;Li9/e;I)V
    .locals 0

    .line 1
    iput p3, p0, Lia/e;->j:I

    .line 2
    .line 3
    iput-object p1, p0, Lia/e;->m:Ljava/lang/Object;

    .line 4
    .line 5
    const/4 p1, 0x2

    .line 6
    invoke-direct {p0, p1, p2}, Lk9/j;-><init>(ILi9/e;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Li9/e;)Li9/e;
    .locals 3

    .line 1
    iget v0, p0, Lia/e;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    new-instance v0, Lia/e;

    .line 7
    .line 8
    iget-object v1, p0, Lia/e;->m:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast v1, Lha/k;

    .line 11
    .line 12
    const/4 v2, 0x2

    .line 13
    invoke-direct {v0, v1, p2, v2}, Lia/e;-><init>(Ljava/lang/Object;Li9/e;I)V

    .line 14
    .line 15
    .line 16
    iput-object p1, v0, Lia/e;->l:Ljava/lang/Object;

    .line 17
    .line 18
    return-object v0

    .line 19
    :pswitch_0
    new-instance v0, Lia/e;

    .line 20
    .line 21
    iget-object v1, p0, Lia/e;->m:Ljava/lang/Object;

    .line 22
    .line 23
    check-cast v1, Lia/g;

    .line 24
    .line 25
    const/4 v2, 0x1

    .line 26
    invoke-direct {v0, v1, p2, v2}, Lia/e;-><init>(Ljava/lang/Object;Li9/e;I)V

    .line 27
    .line 28
    .line 29
    iput-object p1, v0, Lia/e;->l:Ljava/lang/Object;

    .line 30
    .line 31
    return-object v0

    .line 32
    :pswitch_1
    new-instance v0, Lia/e;

    .line 33
    .line 34
    iget-object v1, p0, Lia/e;->m:Ljava/lang/Object;

    .line 35
    .line 36
    check-cast v1, Lia/f;

    .line 37
    .line 38
    const/4 v2, 0x0

    .line 39
    invoke-direct {v0, v1, p2, v2}, Lia/e;-><init>(Ljava/lang/Object;Li9/e;I)V

    .line 40
    .line 41
    .line 42
    iput-object p1, v0, Lia/e;->l:Ljava/lang/Object;

    .line 43
    .line 44
    return-object v0

    .line 45
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    iget v0, p0, Lia/e;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    check-cast p2, Li9/e;

    .line 7
    .line 8
    invoke-virtual {p0, p1, p2}, Lia/e;->create(Ljava/lang/Object;Li9/e;)Li9/e;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    check-cast p1, Lia/e;

    .line 13
    .line 14
    sget-object p2, Ld9/r0;->a:Ld9/r0;

    .line 15
    .line 16
    invoke-virtual {p1, p2}, Lia/e;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    return-object p1

    .line 21
    :pswitch_0
    check-cast p1, Lha/k;

    .line 22
    .line 23
    check-cast p2, Li9/e;

    .line 24
    .line 25
    invoke-virtual {p0, p1, p2}, Lia/e;->create(Ljava/lang/Object;Li9/e;)Li9/e;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    check-cast p1, Lia/e;

    .line 30
    .line 31
    sget-object p2, Ld9/r0;->a:Ld9/r0;

    .line 32
    .line 33
    invoke-virtual {p1, p2}, Lia/e;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    return-object p1

    .line 38
    :pswitch_1
    check-cast p1, Lga/w;

    .line 39
    .line 40
    check-cast p2, Li9/e;

    .line 41
    .line 42
    invoke-virtual {p0, p1, p2}, Lia/e;->create(Ljava/lang/Object;Li9/e;)Li9/e;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    check-cast p1, Lia/e;

    .line 47
    .line 48
    sget-object p2, Ld9/r0;->a:Ld9/r0;

    .line 49
    .line 50
    invoke-virtual {p1, p2}, Lia/e;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    return-object p1

    .line 55
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    iget v0, p0, Lia/e;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    sget-object v0, Lj9/a;->j:Lj9/a;

    .line 7
    .line 8
    iget v1, p0, Lia/e;->k:I

    .line 9
    .line 10
    const/4 v2, 0x1

    .line 11
    if-eqz v1, :cond_1

    .line 12
    .line 13
    if-ne v1, v2, :cond_0

    .line 14
    .line 15
    invoke-static {p1}, Lcom/bumptech/glide/d;->p0(Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 20
    .line 21
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 22
    .line 23
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    throw p1

    .line 27
    :cond_1
    invoke-static {p1}, Lcom/bumptech/glide/d;->p0(Ljava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    iget-object p1, p0, Lia/e;->l:Ljava/lang/Object;

    .line 31
    .line 32
    iget-object v1, p0, Lia/e;->m:Ljava/lang/Object;

    .line 33
    .line 34
    check-cast v1, Lha/k;

    .line 35
    .line 36
    iput v2, p0, Lia/e;->k:I

    .line 37
    .line 38
    invoke-interface {v1, p1, p0}, Lha/k;->emit(Ljava/lang/Object;Li9/e;)Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    if-ne p1, v0, :cond_2

    .line 43
    .line 44
    goto :goto_1

    .line 45
    :cond_2
    :goto_0
    sget-object v0, Ld9/r0;->a:Ld9/r0;

    .line 46
    .line 47
    :goto_1
    return-object v0

    .line 48
    :pswitch_0
    sget-object v0, Lj9/a;->j:Lj9/a;

    .line 49
    .line 50
    iget v1, p0, Lia/e;->k:I

    .line 51
    .line 52
    const/4 v2, 0x1

    .line 53
    if-eqz v1, :cond_4

    .line 54
    .line 55
    if-ne v1, v2, :cond_3

    .line 56
    .line 57
    invoke-static {p1}, Lcom/bumptech/glide/d;->p0(Ljava/lang/Object;)V

    .line 58
    .line 59
    .line 60
    goto :goto_2

    .line 61
    :cond_3
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 62
    .line 63
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 64
    .line 65
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 66
    .line 67
    .line 68
    throw p1

    .line 69
    :cond_4
    invoke-static {p1}, Lcom/bumptech/glide/d;->p0(Ljava/lang/Object;)V

    .line 70
    .line 71
    .line 72
    iget-object p1, p0, Lia/e;->l:Ljava/lang/Object;

    .line 73
    .line 74
    check-cast p1, Lha/k;

    .line 75
    .line 76
    iget-object v1, p0, Lia/e;->m:Ljava/lang/Object;

    .line 77
    .line 78
    check-cast v1, Lia/g;

    .line 79
    .line 80
    iput v2, p0, Lia/e;->k:I

    .line 81
    .line 82
    invoke-virtual {v1, p1, p0}, Lia/g;->i(Lha/k;Li9/e;)Ljava/lang/Object;

    .line 83
    .line 84
    .line 85
    move-result-object p1

    .line 86
    if-ne p1, v0, :cond_5

    .line 87
    .line 88
    goto :goto_3

    .line 89
    :cond_5
    :goto_2
    sget-object v0, Ld9/r0;->a:Ld9/r0;

    .line 90
    .line 91
    :goto_3
    return-object v0

    .line 92
    :pswitch_1
    sget-object v0, Lj9/a;->j:Lj9/a;

    .line 93
    .line 94
    iget v1, p0, Lia/e;->k:I

    .line 95
    .line 96
    const/4 v2, 0x1

    .line 97
    if-eqz v1, :cond_7

    .line 98
    .line 99
    if-ne v1, v2, :cond_6

    .line 100
    .line 101
    invoke-static {p1}, Lcom/bumptech/glide/d;->p0(Ljava/lang/Object;)V

    .line 102
    .line 103
    .line 104
    goto :goto_4

    .line 105
    :cond_6
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 106
    .line 107
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 108
    .line 109
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 110
    .line 111
    .line 112
    throw p1

    .line 113
    :cond_7
    invoke-static {p1}, Lcom/bumptech/glide/d;->p0(Ljava/lang/Object;)V

    .line 114
    .line 115
    .line 116
    iget-object p1, p0, Lia/e;->l:Ljava/lang/Object;

    .line 117
    .line 118
    check-cast p1, Lga/w;

    .line 119
    .line 120
    iget-object v1, p0, Lia/e;->m:Ljava/lang/Object;

    .line 121
    .line 122
    check-cast v1, Lia/f;

    .line 123
    .line 124
    iput v2, p0, Lia/e;->k:I

    .line 125
    .line 126
    invoke-virtual {v1, p1, p0}, Lia/f;->e(Lga/w;Li9/e;)Ljava/lang/Object;

    .line 127
    .line 128
    .line 129
    move-result-object p1

    .line 130
    if-ne p1, v0, :cond_8

    .line 131
    .line 132
    goto :goto_5

    .line 133
    :cond_8
    :goto_4
    sget-object v0, Ld9/r0;->a:Ld9/r0;

    .line 134
    .line 135
    :goto_5
    return-object v0

    .line 136
    nop

    .line 137
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
