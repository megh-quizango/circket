.class public final Ls8/g4;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Lk8/a;
.implements Lk8/f;


# instance fields
.field public final synthetic j:I

.field public final k:Lg8/r;


# direct methods
.method public synthetic constructor <init>(Lg8/r;I)V
    .locals 0

    .line 1
    iput p2, p0, Ls8/g4;->j:I

    .line 2
    .line 3
    iput-object p1, p0, Ls8/g4;->k:Lg8/r;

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
    .locals 1

    .line 1
    iget v0, p0, Ls8/g4;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Ls8/g4;->k:Lg8/r;

    .line 7
    .line 8
    invoke-interface {v0, p1}, Lg8/r;->onNext(Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    return-void

    .line 12
    :pswitch_0
    check-cast p1, Ljava/lang/Throwable;

    .line 13
    .line 14
    iget-object v0, p0, Ls8/g4;->k:Lg8/r;

    .line 15
    .line 16
    invoke-interface {v0, p1}, Lg8/r;->onError(Ljava/lang/Throwable;)V

    .line 17
    .line 18
    .line 19
    return-void

    .line 20
    nop

    .line 21
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_0
    .end packed-switch
.end method

.method public run()V
    .locals 1

    .line 1
    iget-object v0, p0, Ls8/g4;->k:Lg8/r;

    .line 2
    .line 3
    invoke-interface {v0}, Lg8/r;->onComplete()V

    .line 4
    .line 5
    .line 6
    return-void
.end method
