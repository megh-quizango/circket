.class public final Lp4/h;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic j:Landroid/widget/Button;

.field public final synthetic k:Landroid/widget/EditText;

.field public final synthetic l:Landroid/app/Dialog;

.field public final synthetic m:Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/OneStartActivity;


# direct methods
.method public constructor <init>(Landroid/widget/Button;Landroid/widget/EditText;Landroid/app/Dialog;Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/OneStartActivity;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lp4/h;->j:Landroid/widget/Button;

    .line 5
    .line 6
    iput-object p2, p0, Lp4/h;->k:Landroid/widget/EditText;

    .line 7
    .line 8
    iput-object p3, p0, Lp4/h;->l:Landroid/app/Dialog;

    .line 9
    .line 10
    iput-object p4, p0, Lp4/h;->m:Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/OneStartActivity;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 4

    .line 1
    iget-object p1, p0, Lp4/h;->j:Landroid/widget/Button;

    .line 2
    .line 3
    invoke-virtual {p1}, Landroid/widget/TextView;->getText()Ljava/lang/CharSequence;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-interface {p1}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    const-string v0, "Submit"

    .line 12
    .line 13
    invoke-virtual {p1, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    const/4 v0, 0x1

    .line 18
    iget-object v1, p0, Lp4/h;->l:Landroid/app/Dialog;

    .line 19
    .line 20
    iget-object v2, p0, Lp4/h;->m:Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/OneStartActivity;

    .line 21
    .line 22
    if-eqz p1, :cond_1

    .line 23
    .line 24
    iget-object p1, p0, Lp4/h;->k:Landroid/widget/EditText;

    .line 25
    .line 26
    invoke-virtual {p1}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    invoke-virtual {p1}, Ljava/lang/String;->isEmpty()Z

    .line 35
    .line 36
    .line 37
    move-result p1

    .line 38
    const/4 v3, 0x0

    .line 39
    if-nez p1, :cond_0

    .line 40
    .line 41
    invoke-virtual {v1}, Landroid/app/Dialog;->dismiss()V

    .line 42
    .line 43
    .line 44
    sget-object p1, Lcom/personal/sdk/AdConstValue;->isRateDialogCheck:Ljava/lang/String;

    .line 45
    .line 46
    invoke-static {p1, v0}, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/X_Utils/AppSharedPref;->putBoolean(Ljava/lang/String;Z)V

    .line 47
    .line 48
    .line 49
    const-string p1, "Thank you for your helpful feedback"

    .line 50
    .line 51
    invoke-static {v2, p1, v3}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    invoke-virtual {p1}, Landroid/widget/Toast;->show()V

    .line 56
    .line 57
    .line 58
    return-void

    .line 59
    :cond_0
    sget-object p1, Lcom/personal/sdk/AdConstValue;->isRateDialogCheck:Ljava/lang/String;

    .line 60
    .line 61
    invoke-static {p1, v3}, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/X_Utils/AppSharedPref;->putBoolean(Ljava/lang/String;Z)V

    .line 62
    .line 63
    .line 64
    const-string p1, "Please Write Your Comment"

    .line 65
    .line 66
    invoke-static {v2, p1, v3}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    .line 67
    .line 68
    .line 69
    move-result-object p1

    .line 70
    invoke-virtual {p1}, Landroid/widget/Toast;->show()V

    .line 71
    .line 72
    .line 73
    return-void

    .line 74
    :cond_1
    invoke-virtual {v1}, Landroid/app/Dialog;->dismiss()V

    .line 75
    .line 76
    .line 77
    sget-object p1, Lcom/personal/sdk/AdConstValue;->isRateDialogCheck:Ljava/lang/String;

    .line 78
    .line 79
    invoke-static {p1, v0}, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/X_Utils/AppSharedPref;->putBoolean(Ljava/lang/String;Z)V

    .line 80
    .line 81
    .line 82
    invoke-static {v2}, Lp4/a;->a(Landroid/content/Context;)V

    .line 83
    .line 84
    .line 85
    return-void
.end method
