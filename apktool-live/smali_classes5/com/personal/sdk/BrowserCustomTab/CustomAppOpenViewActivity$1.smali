.class Lcom/personal/sdk/BrowserCustomTab/CustomAppOpenViewActivity$1;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/personal/sdk/BrowserCustomTab/CustomAppOpenViewActivity;->onCreate(Landroid/os/Bundle;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/personal/sdk/BrowserCustomTab/CustomAppOpenViewActivity;


# direct methods
.method public constructor <init>(Lcom/personal/sdk/BrowserCustomTab/CustomAppOpenViewActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/personal/sdk/BrowserCustomTab/CustomAppOpenViewActivity$1;->this$0:Lcom/personal/sdk/BrowserCustomTab/CustomAppOpenViewActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/personal/sdk/BrowserCustomTab/CustomAppOpenViewActivity$1;->this$0:Lcom/personal/sdk/BrowserCustomTab/CustomAppOpenViewActivity;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/personal/sdk/BrowserCustomTab/CustomAppOpenViewActivity;->showQrecaLink(Landroid/app/Activity;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
