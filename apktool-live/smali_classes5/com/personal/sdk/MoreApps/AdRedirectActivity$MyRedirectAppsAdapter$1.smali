.class Lcom/personal/sdk/MoreApps/AdRedirectActivity$MyRedirectAppsAdapter$1;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/personal/sdk/MoreApps/AdRedirectActivity$MyRedirectAppsAdapter;->onBindViewHolder(Lcom/personal/sdk/MoreApps/AdRedirectActivity$MyRedirectAppsAdapter$MyViewHolder;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$1:Lcom/personal/sdk/MoreApps/AdRedirectActivity$MyRedirectAppsAdapter;

.field final synthetic val$model:Lcom/personal/sdk/MoreApps/RedirectAppsModel;


# direct methods
.method public constructor <init>(Lcom/personal/sdk/MoreApps/AdRedirectActivity$MyRedirectAppsAdapter;Lcom/personal/sdk/MoreApps/RedirectAppsModel;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/personal/sdk/MoreApps/AdRedirectActivity$MyRedirectAppsAdapter$1;->this$1:Lcom/personal/sdk/MoreApps/AdRedirectActivity$MyRedirectAppsAdapter;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/personal/sdk/MoreApps/AdRedirectActivity$MyRedirectAppsAdapter$1;->val$model:Lcom/personal/sdk/MoreApps/RedirectAppsModel;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 4

    .line 1
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    iget-object p1, p0, Lcom/personal/sdk/MoreApps/AdRedirectActivity$MyRedirectAppsAdapter$1;->this$1:Lcom/personal/sdk/MoreApps/AdRedirectActivity$MyRedirectAppsAdapter;

    .line 6
    .line 7
    invoke-static {p1}, Lcom/personal/sdk/MoreApps/AdRedirectActivity$MyRedirectAppsAdapter;->access$000(Lcom/personal/sdk/MoreApps/AdRedirectActivity$MyRedirectAppsAdapter;)J

    .line 8
    .line 9
    .line 10
    move-result-wide v2

    .line 11
    sub-long/2addr v0, v2

    .line 12
    const-wide/16 v2, 0x3e8

    .line 13
    .line 14
    cmp-long p1, v0, v2

    .line 15
    .line 16
    if-gez p1, :cond_0

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    iget-object p1, p0, Lcom/personal/sdk/MoreApps/AdRedirectActivity$MyRedirectAppsAdapter$1;->this$1:Lcom/personal/sdk/MoreApps/AdRedirectActivity$MyRedirectAppsAdapter;

    .line 20
    .line 21
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 22
    .line 23
    .line 24
    move-result-wide v0

    .line 25
    invoke-static {p1, v0, v1}, Lcom/personal/sdk/MoreApps/AdRedirectActivity$MyRedirectAppsAdapter;->access$002(Lcom/personal/sdk/MoreApps/AdRedirectActivity$MyRedirectAppsAdapter;J)J

    .line 26
    .line 27
    .line 28
    new-instance p1, Ljava/lang/StringBuilder;

    .line 29
    .line 30
    const-string v0, "market://details?id="

    .line 31
    .line 32
    invoke-direct {p1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    iget-object v0, p0, Lcom/personal/sdk/MoreApps/AdRedirectActivity$MyRedirectAppsAdapter$1;->val$model:Lcom/personal/sdk/MoreApps/RedirectAppsModel;

    .line 36
    .line 37
    invoke-virtual {v0}, Lcom/personal/sdk/MoreApps/RedirectAppsModel;->getMy_appPkg()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    invoke-static {p1}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    new-instance v0, Landroid/content/Intent;

    .line 53
    .line 54
    const-string v1, "android.intent.action.VIEW"

    .line 55
    .line 56
    invoke-direct {v0, v1, p1}, Landroid/content/Intent;-><init>(Ljava/lang/String;Landroid/net/Uri;)V

    .line 57
    .line 58
    .line 59
    :try_start_0
    iget-object p1, p0, Lcom/personal/sdk/MoreApps/AdRedirectActivity$MyRedirectAppsAdapter$1;->this$1:Lcom/personal/sdk/MoreApps/AdRedirectActivity$MyRedirectAppsAdapter;

    .line 60
    .line 61
    invoke-static {p1}, Lcom/personal/sdk/MoreApps/AdRedirectActivity$MyRedirectAppsAdapter;->access$100(Lcom/personal/sdk/MoreApps/AdRedirectActivity$MyRedirectAppsAdapter;)Landroid/app/Activity;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    invoke-virtual {p1, v0}, Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V
    :try_end_0
    .catch Landroid/content/ActivityNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 66
    .line 67
    .line 68
    :catch_0
    :goto_0
    return-void
.end method
