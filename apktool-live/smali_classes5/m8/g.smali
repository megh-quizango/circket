.class public final Lm8/g;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Lk8/a;
.implements Lk8/f;
.implements Lk8/c;


# instance fields
.field public final synthetic j:I

.field public final k:Lk8/f;


# direct methods
.method public synthetic constructor <init>(Lk8/f;I)V
    .locals 0

    .line 1
    iput p2, p0, Lm8/g;->j:I

    .line 2
    .line 3
    iput-object p1, p0, Lm8/g;->k:Lk8/f;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public accept(Ljava/lang/Object;)V
    .locals 2

    .line 1
    iget v0, p0, Lm8/g;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    const-string v0, "value is null"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    new-instance v0, Lg8/k;

    .line 12
    .line 13
    invoke-direct {v0, p1}, Lg8/k;-><init>(Ljava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    iget-object p1, p0, Lm8/g;->k:Lk8/f;

    .line 17
    .line 18
    invoke-interface {p1, v0}, Lk8/f;->accept(Ljava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    return-void

    .line 22
    :pswitch_0
    check-cast p1, Ljava/lang/Throwable;

    .line 23
    .line 24
    const-string v0, "error is null"

    .line 25
    .line 26
    invoke-static {p1, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    new-instance v0, Lg8/k;

    .line 30
    .line 31
    new-instance v1, Lx8/k;

    .line 32
    .line 33
    invoke-direct {v1, p1}, Lx8/k;-><init>(Ljava/lang/Throwable;)V

    .line 34
    .line 35
    .line 36
    invoke-direct {v0, v1}, Lg8/k;-><init>(Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    iget-object p1, p0, Lm8/g;->k:Lk8/f;

    .line 40
    .line 41
    invoke-interface {p1, v0}, Lk8/f;->accept(Ljava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    return-void

    .line 45
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_0
    .end packed-switch
.end method

.method public apply(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    check-cast p2, Lg8/e;

    .line 2
    .line 3
    iget-object v0, p0, Lm8/g;->k:Lk8/f;

    .line 4
    .line 5
    invoke-interface {v0, p2}, Lk8/f;->accept(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    return-object p1
.end method

.method public run()V
    .locals 2

    .line 1
    iget-object v0, p0, Lm8/g;->k:Lk8/f;

    .line 2
    .line 3
    sget-object v1, Lg8/k;->b:Lg8/k;

    .line 4
    .line 5
    invoke-interface {v0, v1}, Lk8/f;->accept(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
