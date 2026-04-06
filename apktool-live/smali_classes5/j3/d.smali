.class public final Lj3/d;
.super Landroid/animation/AnimatorListenerAdapter;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lk2/h;


# direct methods
.method public synthetic constructor <init>(Lk2/h;I)V
    .locals 0

    .line 1
    iput p2, p0, Lj3/d;->a:I

    .line 2
    .line 3
    iput-object p1, p0, Lj3/d;->b:Lk2/h;

    .line 4
    .line 5
    invoke-direct {p0}, Landroid/animation/AnimatorListenerAdapter;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onAnimationEnd(Landroid/animation/Animator;)V
    .locals 2

    .line 1
    iget p1, p0, Lj3/d;->a:I

    .line 2
    .line 3
    packed-switch p1, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lj3/d;->b:Lk2/h;

    .line 7
    .line 8
    invoke-interface {p1}, Lk2/h;->b()V

    .line 9
    .line 10
    .line 11
    return-void

    .line 12
    :pswitch_0
    iget-object p1, p0, Lj3/d;->b:Lk2/h;

    .line 13
    .line 14
    invoke-interface {p1}, Lk2/h;->getRevealInfo()Lk2/g;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    const v1, 0x7f7fffff    # Float.MAX_VALUE

    .line 19
    .line 20
    .line 21
    iput v1, v0, Lk2/g;->c:F

    .line 22
    .line 23
    invoke-interface {p1, v0}, Lk2/h;->setRevealInfo(Lk2/g;)V

    .line 24
    .line 25
    .line 26
    return-void

    .line 27
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public onAnimationStart(Landroid/animation/Animator;)V
    .locals 1

    .line 1
    iget v0, p0, Lj3/d;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1}, Landroid/animation/AnimatorListenerAdapter;->onAnimationStart(Landroid/animation/Animator;)V

    .line 7
    .line 8
    .line 9
    return-void

    .line 10
    :pswitch_0
    iget-object p1, p0, Lj3/d;->b:Lk2/h;

    .line 11
    .line 12
    invoke-interface {p1}, Lk2/h;->a()V

    .line 13
    .line 14
    .line 15
    return-void

    .line 16
    nop

    .line 17
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_0
    .end packed-switch
.end method
