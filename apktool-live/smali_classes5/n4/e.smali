.class public final Ln4/e;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic j:I

.field public final synthetic k:Lcom/google/android/material/bottomsheet/e;

.field public final synthetic l:Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/OneStartActivity;


# direct methods
.method public synthetic constructor <init>(Lcom/google/android/material/bottomsheet/e;Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/OneStartActivity;I)V
    .locals 0

    .line 1
    iput p3, p0, Ln4/e;->j:I

    .line 2
    .line 3
    iput-object p1, p0, Ln4/e;->k:Lcom/google/android/material/bottomsheet/e;

    .line 4
    .line 5
    iput-object p2, p0, Ln4/e;->l:Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/OneStartActivity;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 0

    .line 1
    iget p1, p0, Ln4/e;->j:I

    .line 2
    .line 3
    packed-switch p1, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Ln4/e;->k:Lcom/google/android/material/bottomsheet/e;

    .line 7
    .line 8
    invoke-virtual {p1}, Landroidx/appcompat/app/AppCompatDialog;->dismiss()V

    .line 9
    .line 10
    .line 11
    iget-object p1, p0, Ln4/e;->l:Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/OneStartActivity;

    .line 12
    .line 13
    invoke-virtual {p1}, Landroid/app/Activity;->finishAffinity()V

    .line 14
    .line 15
    .line 16
    const/4 p1, 0x0

    .line 17
    invoke-static {p1}, Ljava/lang/System;->exit(I)V

    .line 18
    .line 19
    .line 20
    return-void

    .line 21
    :pswitch_0
    iget-object p1, p0, Ln4/e;->k:Lcom/google/android/material/bottomsheet/e;

    .line 22
    .line 23
    invoke-virtual {p1}, Landroidx/appcompat/app/AppCompatDialog;->dismiss()V

    .line 24
    .line 25
    .line 26
    iget-object p1, p0, Ln4/e;->l:Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/OneStartActivity;

    .line 27
    .line 28
    invoke-virtual {p1}, Landroid/app/Activity;->finishAffinity()V

    .line 29
    .line 30
    .line 31
    const/4 p1, 0x0

    .line 32
    invoke-static {p1}, Ljava/lang/System;->exit(I)V

    .line 33
    .line 34
    .line 35
    return-void

    .line 36
    nop

    .line 37
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
