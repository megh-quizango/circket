.class public final Lha/r;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Lha/j;


# instance fields
.field public final synthetic j:Ls9/e;

.field public final synthetic k:Lha/j;


# direct methods
.method public constructor <init>(Ls9/e;Lha/j;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lha/r;->j:Ls9/e;

    .line 2
    .line 3
    iput-object p2, p0, Lha/r;->k:Lha/j;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final collect(Lha/k;Li9/e;)Ljava/lang/Object;
    .locals 6

    .line 1
    instance-of v0, p2, Lha/q;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Lha/q;

    .line 7
    .line 8
    iget v1, v0, Lha/q;->k:I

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
    iput v1, v0, Lha/q;->k:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lha/q;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, Lha/q;-><init>(Lha/r;Li9/e;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, Lha/q;->j:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lj9/a;->j:Lj9/a;

    .line 28
    .line 29
    iget v2, v0, Lha/q;->k:I

    .line 30
    .line 31
    const/4 v3, 0x2

    .line 32
    const/4 v4, 0x1

    .line 33
    if-eqz v2, :cond_3

    .line 34
    .line 35
    if-eq v2, v4, :cond_2

    .line 36
    .line 37
    if-ne v2, v3, :cond_1

    .line 38
    .line 39
    invoke-static {p2}, Lcom/bumptech/glide/d;->p0(Ljava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    goto :goto_3

    .line 43
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 44
    .line 45
    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    .line 46
    .line 47
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    throw p1

    .line 51
    :cond_2
    iget-object p1, v0, Lha/q;->o:Lia/s;

    .line 52
    .line 53
    iget-object v2, v0, Lha/q;->n:Lha/k;

    .line 54
    .line 55
    iget-object v4, v0, Lha/q;->m:Lha/r;

    .line 56
    .line 57
    :try_start_0
    invoke-static {p2}, Lcom/bumptech/glide/d;->p0(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 58
    .line 59
    .line 60
    goto :goto_1

    .line 61
    :catchall_0
    move-exception p2

    .line 62
    goto :goto_4

    .line 63
    :cond_3
    invoke-static {p2}, Lcom/bumptech/glide/d;->p0(Ljava/lang/Object;)V

    .line 64
    .line 65
    .line 66
    new-instance p2, Lia/s;

    .line 67
    .line 68
    invoke-interface {v0}, Li9/e;->getContext()Li9/j;

    .line 69
    .line 70
    .line 71
    move-result-object v2

    .line 72
    invoke-direct {p2, p1, v2}, Lia/s;-><init>(Lha/k;Li9/j;)V

    .line 73
    .line 74
    .line 75
    :try_start_1
    iget-object v2, p0, Lha/r;->j:Ls9/e;

    .line 76
    .line 77
    iput-object p0, v0, Lha/q;->m:Lha/r;

    .line 78
    .line 79
    iput-object p1, v0, Lha/q;->n:Lha/k;

    .line 80
    .line 81
    iput-object p2, v0, Lha/q;->o:Lia/s;

    .line 82
    .line 83
    iput v4, v0, Lha/q;->k:I

    .line 84
    .line 85
    invoke-interface {v2, p2, v0}, Ls9/e;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 86
    .line 87
    .line 88
    move-result-object v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 89
    if-ne v2, v1, :cond_4

    .line 90
    .line 91
    goto :goto_2

    .line 92
    :cond_4
    move-object v4, p0

    .line 93
    move-object v2, p1

    .line 94
    move-object p1, p2

    .line 95
    :goto_1
    invoke-virtual {p1}, Lk9/c;->releaseIntercepted()V

    .line 96
    .line 97
    .line 98
    iget-object p1, v4, Lha/r;->k:Lha/j;

    .line 99
    .line 100
    const/4 p2, 0x0

    .line 101
    iput-object p2, v0, Lha/q;->m:Lha/r;

    .line 102
    .line 103
    iput-object p2, v0, Lha/q;->n:Lha/k;

    .line 104
    .line 105
    iput-object p2, v0, Lha/q;->o:Lia/s;

    .line 106
    .line 107
    iput v3, v0, Lha/q;->k:I

    .line 108
    .line 109
    invoke-interface {p1, v2, v0}, Lha/j;->collect(Lha/k;Li9/e;)Ljava/lang/Object;

    .line 110
    .line 111
    .line 112
    move-result-object p1

    .line 113
    if-ne p1, v1, :cond_5

    .line 114
    .line 115
    :goto_2
    return-object v1

    .line 116
    :cond_5
    :goto_3
    sget-object p1, Ld9/r0;->a:Ld9/r0;

    .line 117
    .line 118
    return-object p1

    .line 119
    :catchall_1
    move-exception p1

    .line 120
    move-object v5, p2

    .line 121
    move-object p2, p1

    .line 122
    move-object p1, v5

    .line 123
    :goto_4
    invoke-virtual {p1}, Lk9/c;->releaseIntercepted()V

    .line 124
    .line 125
    .line 126
    throw p2
.end method
