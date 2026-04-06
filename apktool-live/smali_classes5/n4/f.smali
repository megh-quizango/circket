.class public final Ln4/f;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic j:I

.field public final synthetic k:Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/Privacy_Policy_Activity;


# direct methods
.method public synthetic constructor <init>(Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/Privacy_Policy_Activity;I)V
    .locals 0

    .line 1
    iput p2, p0, Ln4/f;->j:I

    .line 2
    .line 3
    iput-object p1, p0, Ln4/f;->k:Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/Privacy_Policy_Activity;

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
    .locals 1

    .line 1
    iget p1, p0, Ln4/f;->j:I

    .line 2
    .line 3
    packed-switch p1, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Ln4/f;->k:Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/Privacy_Policy_Activity;

    .line 7
    .line 8
    const-string v0, "https://onesignal.com/privacy_policy"

    .line 9
    .line 10
    invoke-static {p1, v0}, Lcom/personal/sdk/FlowManage;->openChromeCustomTabUrl(Landroid/content/Context;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    return-void

    .line 14
    :pswitch_0
    iget-object p1, p0, Ln4/f;->k:Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/Privacy_Policy_Activity;

    .line 15
    .line 16
    const-string v0, "https://www.facebook.com/about/privacy/update/printable"

    .line 17
    .line 18
    invoke-static {p1, v0}, Lcom/personal/sdk/FlowManage;->openChromeCustomTabUrl(Landroid/content/Context;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    return-void

    .line 22
    :pswitch_1
    iget-object p1, p0, Ln4/f;->k:Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/Privacy_Policy_Activity;

    .line 23
    .line 24
    const-string v0, "https://firebase.google.com/support/privacy/"

    .line 25
    .line 26
    invoke-static {p1, v0}, Lcom/personal/sdk/FlowManage;->openChromeCustomTabUrl(Landroid/content/Context;Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    return-void

    .line 30
    :pswitch_2
    iget-object p1, p0, Ln4/f;->k:Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/Privacy_Policy_Activity;

    .line 31
    .line 32
    const-string v0, "https://support.google.com/admob/answer/6128543?hl=en"

    .line 33
    .line 34
    invoke-static {p1, v0}, Lcom/personal/sdk/FlowManage;->openChromeCustomTabUrl(Landroid/content/Context;Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    return-void

    .line 38
    :pswitch_3
    iget-object p1, p0, Ln4/f;->k:Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/Privacy_Policy_Activity;

    .line 39
    .line 40
    const-string v0, "https://policies.google.com/privacy"

    .line 41
    .line 42
    invoke-static {p1, v0}, Lcom/personal/sdk/FlowManage;->openChromeCustomTabUrl(Landroid/content/Context;Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    return-void

    .line 46
    :pswitch_4
    iget-object p1, p0, Ln4/f;->k:Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/Privacy_Policy_Activity;

    .line 47
    .line 48
    invoke-static {p1}, Lcom/personal/sdk/FlowManage;->showPrivacyPolicyLink(Landroid/content/Context;)V

    .line 49
    .line 50
    .line 51
    return-void

    .line 52
    nop

    .line 53
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
