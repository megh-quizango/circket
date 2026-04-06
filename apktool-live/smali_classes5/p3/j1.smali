.class public final Lp3/j1;
.super Lp3/s0;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# instance fields
.field public final synthetic l:Lp3/f1;


# direct methods
.method public constructor <init>(Lp3/f1;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lp3/j1;->l:Lp3/f1;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/util/AbstractCollection;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final f()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lp3/j1;->l:Lp3/f1;

    .line 2
    .line 3
    invoke-virtual {v0}, Lp3/n0;->f()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final get(I)Ljava/lang/Object;
    .locals 2

    .line 1
    iget-object v0, p0, Lp3/j1;->l:Lp3/f1;

    .line 2
    .line 3
    iget v1, v0, Lp3/f1;->m:I

    .line 4
    .line 5
    packed-switch v1, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    iget-object v0, v0, Lp3/f1;->n:Lp3/g1;

    .line 9
    .line 10
    check-cast v0, Lp3/q2;

    .line 11
    .line 12
    iget-object v0, v0, Lp3/q2;->n:Lp3/g2;

    .line 13
    .line 14
    iget v1, v0, Lp3/g2;->c:I

    .line 15
    .line 16
    invoke-static {p1, v1}, Lcom/bumptech/glide/d;->t(II)V

    .line 17
    .line 18
    .line 19
    iget-object v0, v0, Lp3/g2;->a:[Ljava/lang/Object;

    .line 20
    .line 21
    aget-object p1, v0, p1

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :pswitch_0
    iget-object v0, v0, Lp3/f1;->n:Lp3/g1;

    .line 25
    .line 26
    check-cast v0, Lp3/q2;

    .line 27
    .line 28
    iget-object v0, v0, Lp3/q2;->n:Lp3/g2;

    .line 29
    .line 30
    iget v1, v0, Lp3/g2;->c:I

    .line 31
    .line 32
    invoke-static {p1, v1}, Lcom/bumptech/glide/d;->t(II)V

    .line 33
    .line 34
    .line 35
    new-instance v1, Lp3/f2;

    .line 36
    .line 37
    invoke-direct {v1, v0, p1}, Lp3/f2;-><init>(Lp3/g2;I)V

    .line 38
    .line 39
    .line 40
    move-object p1, v1

    .line 41
    :goto_0
    return-object p1

    .line 42
    nop

    .line 43
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final size()I
    .locals 1

    .line 1
    iget-object v0, p0, Lp3/j1;->l:Lp3/f1;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/AbstractCollection;->size()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method
