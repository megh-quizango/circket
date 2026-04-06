.class public final Lm8/h;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Lk8/b;
.implements Lk8/n;


# instance fields
.field public final synthetic j:I

.field public final k:Lk8/n;


# direct methods
.method public synthetic constructor <init>(Lk8/n;I)V
    .locals 0

    .line 1
    iput p2, p0, Lm8/h;->j:I

    .line 2
    .line 3
    iput-object p1, p0, Lm8/h;->k:Lk8/n;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public accept(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 1

    .line 1
    check-cast p1, Ljava/util/Map;

    .line 2
    .line 3
    iget-object v0, p0, Lm8/h;->k:Lk8/n;

    .line 4
    .line 5
    invoke-interface {v0, p2}, Lk8/n;->apply(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-interface {p1, v0, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public apply(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    .line 1
    iget v0, p0, Lm8/h;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    check-cast p1, Ljava/util/List;

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    invoke-static {}, Lg8/l;->bufferSize()I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    iget-object v2, p0, Lm8/h;->k:Lk8/n;

    .line 14
    .line 15
    invoke-static {p1, v2, v0, v1}, Lg8/l;->zipIterable(Ljava/lang/Iterable;Lk8/n;ZI)Lg8/l;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    return-object p1

    .line 20
    :pswitch_0
    iget-object v0, p0, Lm8/h;->k:Lk8/n;

    .line 21
    .line 22
    invoke-interface {v0, p1}, Lk8/n;->apply(Ljava/lang/Object;)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    const-string v1, "The itemDelay returned a null ObservableSource"

    .line 27
    .line 28
    invoke-static {v0, v1}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    check-cast v0, Lg8/p;

    .line 32
    .line 33
    new-instance v1, Ls8/j8;

    .line 34
    .line 35
    const-wide/16 v2, 0x1

    .line 36
    .line 37
    invoke-direct {v1, v0, v2, v3}, Ls8/j8;-><init>(Lg8/p;J)V

    .line 38
    .line 39
    .line 40
    new-instance v0, Lh0/a;

    .line 41
    .line 42
    const/4 v2, 0x1

    .line 43
    invoke-direct {v0, p1, v2}, Lh0/a;-><init>(Ljava/lang/Object;I)V

    .line 44
    .line 45
    .line 46
    invoke-virtual {v1, v0}, Lg8/l;->map(Lk8/n;)Lg8/l;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    invoke-virtual {v0, p1}, Lg8/l;->defaultIfEmpty(Ljava/lang/Object;)Lg8/l;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    return-object p1

    .line 55
    :pswitch_1
    new-instance v0, Ls8/n3;

    .line 56
    .line 57
    iget-object v1, p0, Lm8/h;->k:Lk8/n;

    .line 58
    .line 59
    invoke-interface {v1, p1}, Lk8/n;->apply(Ljava/lang/Object;)Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    const-string v1, "The mapper returned a null Iterable"

    .line 64
    .line 65
    invoke-static {p1, v1}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 66
    .line 67
    .line 68
    check-cast p1, Ljava/lang/Iterable;

    .line 69
    .line 70
    invoke-direct {v0, p1}, Ls8/n3;-><init>(Ljava/lang/Iterable;)V

    .line 71
    .line 72
    .line 73
    return-object v0

    .line 74
    nop

    .line 75
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
