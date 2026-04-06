.class public final Laa/b;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Ljava/util/Iterator;
.implements Lt9/a;


# instance fields
.field public final synthetic j:I

.field public k:I

.field public final l:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Laa/c;)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, Laa/b;->j:I

    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    iget-object v0, p1, Laa/c;->a:Laa/h;

    .line 11
    invoke-interface {v0}, Laa/h;->iterator()Ljava/util/Iterator;

    move-result-object v0

    iput-object v0, p0, Laa/b;->l:Ljava/lang/Object;

    .line 12
    iget p1, p1, Laa/c;->b:I

    .line 13
    iput p1, p0, Laa/b;->k:I

    return-void
.end method

.method public constructor <init>(Laa/v;)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, Laa/b;->j:I

    .line 4
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 5
    iget v0, p1, Laa/v;->b:I

    .line 6
    iput v0, p0, Laa/b;->k:I

    .line 7
    iget-object p1, p1, Laa/v;->a:Laa/h;

    .line 8
    invoke-interface {p1}, Laa/h;->iterator()Ljava/util/Iterator;

    move-result-object p1

    iput-object p1, p0, Laa/b;->l:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Lra/p;)V
    .locals 1

    const/4 v0, 0x2

    iput v0, p0, Laa/b;->j:I

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Laa/b;->l:Ljava/lang/Object;

    .line 3
    invoke-interface {p1}, Lra/p;->d()I

    move-result p1

    iput p1, p0, Laa/b;->k:I

    return-void
.end method


# virtual methods
.method public final hasNext()Z
    .locals 2

    .line 1
    iget v0, p0, Laa/b;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget v0, p0, Laa/b;->k:I

    .line 7
    .line 8
    if-lez v0, :cond_0

    .line 9
    .line 10
    const/4 v0, 0x1

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    :goto_0
    return v0

    .line 14
    :pswitch_0
    iget v0, p0, Laa/b;->k:I

    .line 15
    .line 16
    if-lez v0, :cond_1

    .line 17
    .line 18
    iget-object v0, p0, Laa/b;->l:Ljava/lang/Object;

    .line 19
    .line 20
    check-cast v0, Ljava/util/Iterator;

    .line 21
    .line 22
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    if-eqz v0, :cond_1

    .line 27
    .line 28
    const/4 v0, 0x1

    .line 29
    goto :goto_1

    .line 30
    :cond_1
    const/4 v0, 0x0

    .line 31
    :goto_1
    return v0

    .line 32
    :pswitch_1
    iget-object v0, p0, Laa/b;->l:Ljava/lang/Object;

    .line 33
    .line 34
    check-cast v0, Ljava/util/Iterator;

    .line 35
    .line 36
    :goto_2
    iget v1, p0, Laa/b;->k:I

    .line 37
    .line 38
    if-lez v1, :cond_2

    .line 39
    .line 40
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 41
    .line 42
    .line 43
    move-result v1

    .line 44
    if-eqz v1, :cond_2

    .line 45
    .line 46
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    iget v1, p0, Laa/b;->k:I

    .line 50
    .line 51
    add-int/lit8 v1, v1, -0x1

    .line 52
    .line 53
    iput v1, p0, Laa/b;->k:I

    .line 54
    .line 55
    goto :goto_2

    .line 56
    :cond_2
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 57
    .line 58
    .line 59
    move-result v0

    .line 60
    return v0

    .line 61
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final next()Ljava/lang/Object;
    .locals 4

    .line 1
    iget v0, p0, Laa/b;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Laa/b;->l:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Lra/p;

    .line 9
    .line 10
    invoke-interface {v0}, Lra/p;->d()I

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    iget v2, p0, Laa/b;->k:I

    .line 15
    .line 16
    add-int/lit8 v3, v2, -0x1

    .line 17
    .line 18
    iput v3, p0, Laa/b;->k:I

    .line 19
    .line 20
    sub-int/2addr v1, v2

    .line 21
    invoke-interface {v0, v1}, Lra/p;->g(I)Lra/p;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    return-object v0

    .line 26
    :pswitch_0
    iget v0, p0, Laa/b;->k:I

    .line 27
    .line 28
    if-eqz v0, :cond_0

    .line 29
    .line 30
    add-int/lit8 v0, v0, -0x1

    .line 31
    .line 32
    iput v0, p0, Laa/b;->k:I

    .line 33
    .line 34
    iget-object v0, p0, Laa/b;->l:Ljava/lang/Object;

    .line 35
    .line 36
    check-cast v0, Ljava/util/Iterator;

    .line 37
    .line 38
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    return-object v0

    .line 43
    :cond_0
    new-instance v0, Ljava/util/NoSuchElementException;

    .line 44
    .line 45
    invoke-direct {v0}, Ljava/util/NoSuchElementException;-><init>()V

    .line 46
    .line 47
    .line 48
    throw v0

    .line 49
    :pswitch_1
    iget-object v0, p0, Laa/b;->l:Ljava/lang/Object;

    .line 50
    .line 51
    check-cast v0, Ljava/util/Iterator;

    .line 52
    .line 53
    :goto_0
    iget v1, p0, Laa/b;->k:I

    .line 54
    .line 55
    if-lez v1, :cond_1

    .line 56
    .line 57
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 58
    .line 59
    .line 60
    move-result v1

    .line 61
    if-eqz v1, :cond_1

    .line 62
    .line 63
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    iget v1, p0, Laa/b;->k:I

    .line 67
    .line 68
    add-int/lit8 v1, v1, -0x1

    .line 69
    .line 70
    iput v1, p0, Laa/b;->k:I

    .line 71
    .line 72
    goto :goto_0

    .line 73
    :cond_1
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    return-object v0

    .line 78
    nop

    .line 79
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final remove()V
    .locals 2

    .line 1
    iget v0, p0, Laa/b;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    new-instance v0, Ljava/lang/UnsupportedOperationException;

    .line 7
    .line 8
    const-string v1, "Operation is not supported for read-only collection"

    .line 9
    .line 10
    invoke-direct {v0, v1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    throw v0

    .line 14
    :pswitch_0
    new-instance v0, Ljava/lang/UnsupportedOperationException;

    .line 15
    .line 16
    const-string v1, "Operation is not supported for read-only collection"

    .line 17
    .line 18
    invoke-direct {v0, v1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    throw v0

    .line 22
    :pswitch_1
    new-instance v0, Ljava/lang/UnsupportedOperationException;

    .line 23
    .line 24
    const-string v1, "Operation is not supported for read-only collection"

    .line 25
    .line 26
    invoke-direct {v0, v1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    throw v0

    .line 30
    nop

    .line 31
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
