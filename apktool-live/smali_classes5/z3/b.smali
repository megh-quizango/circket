.class public final Lz3/b;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic j:I

.field public final synthetic k:Lcom/livecricket/matchupdate/fastcricketscore/Activity/FirstPageActivity;


# direct methods
.method public synthetic constructor <init>(Lcom/livecricket/matchupdate/fastcricketscore/Activity/FirstPageActivity;I)V
    .locals 0

    .line 1
    iput p2, p0, Lz3/b;->j:I

    .line 2
    .line 3
    iput-object p1, p0, Lz3/b;->k:Lcom/livecricket/matchupdate/fastcricketscore/Activity/FirstPageActivity;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 2

    .line 1
    iget p1, p0, Lz3/b;->j:I

    .line 2
    .line 3
    packed-switch p1, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    new-instance p1, Lo3/x;

    .line 7
    .line 8
    const/16 v0, 0x11

    .line 9
    .line 10
    invoke-direct {p1, p0, v0}, Lo3/x;-><init>(Ljava/lang/Object;I)V

    .line 11
    .line 12
    .line 13
    iget-object v0, p0, Lz3/b;->k:Lcom/livecricket/matchupdate/fastcricketscore/Activity/FirstPageActivity;

    .line 14
    .line 15
    const/4 v1, 0x1

    .line 16
    invoke-static {v0, p1, v1}, Lp4/j;->a(Landroid/app/Activity;Lp4/i;Z)V

    .line 17
    .line 18
    .line 19
    return-void

    .line 20
    :pswitch_0
    new-instance p1, Lo3/x;

    .line 21
    .line 22
    const/16 v0, 0xf

    .line 23
    .line 24
    invoke-direct {p1, p0, v0}, Lo3/x;-><init>(Ljava/lang/Object;I)V

    .line 25
    .line 26
    .line 27
    iget-object v0, p0, Lz3/b;->k:Lcom/livecricket/matchupdate/fastcricketscore/Activity/FirstPageActivity;

    .line 28
    .line 29
    const/4 v1, 0x1

    .line 30
    invoke-static {v0, p1, v1}, Lp4/j;->a(Landroid/app/Activity;Lp4/i;Z)V

    .line 31
    .line 32
    .line 33
    return-void

    .line 34
    :pswitch_1
    new-instance p1, Lo3/x;

    .line 35
    .line 36
    const/16 v0, 0xd

    .line 37
    .line 38
    invoke-direct {p1, p0, v0}, Lo3/x;-><init>(Ljava/lang/Object;I)V

    .line 39
    .line 40
    .line 41
    iget-object v0, p0, Lz3/b;->k:Lcom/livecricket/matchupdate/fastcricketscore/Activity/FirstPageActivity;

    .line 42
    .line 43
    const/4 v1, 0x1

    .line 44
    invoke-static {v0, p1, v1}, Lp4/j;->a(Landroid/app/Activity;Lp4/i;Z)V

    .line 45
    .line 46
    .line 47
    return-void

    .line 48
    nop

    .line 49
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
