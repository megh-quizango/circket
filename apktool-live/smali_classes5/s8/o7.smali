.class public final Ls8/o7;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Lg8/r;


# instance fields
.field public final synthetic j:I

.field public final k:Lu8/d;

.field public final l:I

.field public volatile m:Z

.field public n:Ljava/lang/Throwable;

.field public final o:Ljava/util/concurrent/atomic/AtomicInteger;


# direct methods
.method public constructor <init>(Ls8/n7;II)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, Ls8/o7;->j:I

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Ls8/o7;->o:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 3
    iput p2, p0, Ls8/o7;->l:I

    .line 4
    new-instance p1, Lu8/d;

    invoke-direct {p1, p3}, Lu8/d;-><init>(I)V

    iput-object p1, p0, Ls8/o7;->k:Lu8/d;

    return-void
.end method

.method public constructor <init>(Ls8/n7;IIB)V
    .locals 0

    const/4 p4, 0x1

    iput p4, p0, Ls8/o7;->j:I

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    iput-object p1, p0, Ls8/o7;->o:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 7
    iput p2, p0, Ls8/o7;->l:I

    .line 8
    new-instance p1, Lu8/d;

    invoke-direct {p1, p3}, Lu8/d;-><init>(I)V

    iput-object p1, p0, Ls8/o7;->k:Lu8/d;

    return-void
.end method


# virtual methods
.method public final onComplete()V
    .locals 1

    .line 1
    iget v0, p0, Ls8/o7;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x1

    .line 7
    iput-boolean v0, p0, Ls8/o7;->m:Z

    .line 8
    .line 9
    iget-object v0, p0, Ls8/o7;->o:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 10
    .line 11
    check-cast v0, Ls8/n7;

    .line 12
    .line 13
    invoke-virtual {v0}, Ls8/n7;->a()V

    .line 14
    .line 15
    .line 16
    return-void

    .line 17
    :pswitch_0
    const/4 v0, 0x1

    .line 18
    iput-boolean v0, p0, Ls8/o7;->m:Z

    .line 19
    .line 20
    iget-object v0, p0, Ls8/o7;->o:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 21
    .line 22
    check-cast v0, Ls8/n7;

    .line 23
    .line 24
    invoke-virtual {v0}, Ls8/n7;->a()V

    .line 25
    .line 26
    .line 27
    return-void

    .line 28
    nop

    .line 29
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final onError(Ljava/lang/Throwable;)V
    .locals 1

    .line 1
    iget v0, p0, Ls8/o7;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Ls8/o7;->n:Ljava/lang/Throwable;

    .line 7
    .line 8
    const/4 p1, 0x1

    .line 9
    iput-boolean p1, p0, Ls8/o7;->m:Z

    .line 10
    .line 11
    iget-object p1, p0, Ls8/o7;->o:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 12
    .line 13
    check-cast p1, Ls8/n7;

    .line 14
    .line 15
    invoke-virtual {p1}, Ls8/n7;->a()V

    .line 16
    .line 17
    .line 18
    return-void

    .line 19
    :pswitch_0
    iput-object p1, p0, Ls8/o7;->n:Ljava/lang/Throwable;

    .line 20
    .line 21
    const/4 p1, 0x1

    .line 22
    iput-boolean p1, p0, Ls8/o7;->m:Z

    .line 23
    .line 24
    iget-object p1, p0, Ls8/o7;->o:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 25
    .line 26
    check-cast p1, Ls8/n7;

    .line 27
    .line 28
    invoke-virtual {p1}, Ls8/n7;->a()V

    .line 29
    .line 30
    .line 31
    return-void

    .line 32
    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final onNext(Ljava/lang/Object;)V
    .locals 1

    .line 1
    iget v0, p0, Ls8/o7;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Ls8/o7;->k:Lu8/d;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, Lu8/d;->offer(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    iget-object p1, p0, Ls8/o7;->o:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 12
    .line 13
    check-cast p1, Ls8/n7;

    .line 14
    .line 15
    invoke-virtual {p1}, Ls8/n7;->a()V

    .line 16
    .line 17
    .line 18
    return-void

    .line 19
    :pswitch_0
    iget-object v0, p0, Ls8/o7;->k:Lu8/d;

    .line 20
    .line 21
    invoke-virtual {v0, p1}, Lu8/d;->offer(Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    iget-object p1, p0, Ls8/o7;->o:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 25
    .line 26
    check-cast p1, Ls8/n7;

    .line 27
    .line 28
    invoke-virtual {p1}, Ls8/n7;->a()V

    .line 29
    .line 30
    .line 31
    return-void

    .line 32
    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final onSubscribe(Li8/b;)V
    .locals 2

    .line 1
    iget v0, p0, Ls8/o7;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Ls8/o7;->o:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 7
    .line 8
    check-cast v0, Ls8/n7;

    .line 9
    .line 10
    iget v1, p0, Ls8/o7;->l:I

    .line 11
    .line 12
    iget-object v0, v0, Ls8/n7;->l:Ll8/a;

    .line 13
    .line 14
    invoke-virtual {v0, v1, p1}, Ll8/a;->a(ILi8/b;)Z

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :pswitch_0
    iget-object v0, p0, Ls8/o7;->o:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 19
    .line 20
    check-cast v0, Ls8/n7;

    .line 21
    .line 22
    iget v1, p0, Ls8/o7;->l:I

    .line 23
    .line 24
    iget-object v0, v0, Ls8/n7;->l:Ll8/a;

    .line 25
    .line 26
    invoke-virtual {v0, v1, p1}, Ll8/a;->a(ILi8/b;)Z

    .line 27
    .line 28
    .line 29
    return-void

    .line 30
    nop

    .line 31
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
