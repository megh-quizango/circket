.class public final Lcom/personal/sdk/x;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic j:Lcom/personal/sdk/a0;


# direct methods
.method public constructor <init>(Lcom/personal/sdk/a0;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/personal/sdk/x;->j:Lcom/personal/sdk/a0;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 0

    .line 1
    sget-object p1, Lcom/personal/sdk/BaseSplashActivity;->dialog:Landroid/app/Dialog;

    .line 2
    .line 3
    invoke-virtual {p1}, Landroid/app/Dialog;->dismiss()V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lcom/personal/sdk/x;->j:Lcom/personal/sdk/a0;

    .line 7
    .line 8
    iget-object p1, p1, Lcom/personal/sdk/a0;->o:Lcom/personal/sdk/BaseSplashActivity;

    .line 9
    .line 10
    invoke-virtual {p1}, Landroid/app/Activity;->finishAffinity()V

    .line 11
    .line 12
    .line 13
    return-void
.end method
