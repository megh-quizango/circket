.class public Lcom/personal/sdk/MoreApps/AdRedirectActivity$MyRedirectAppsAdapter;
.super Landroidx/recyclerview/widget/RecyclerView$Adapter;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/personal/sdk/MoreApps/AdRedirectActivity;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "MyRedirectAppsAdapter"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/personal/sdk/MoreApps/AdRedirectActivity$MyRedirectAppsAdapter$MyViewHolder;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroidx/recyclerview/widget/RecyclerView$Adapter<",
        "Lcom/personal/sdk/MoreApps/AdRedirectActivity$MyRedirectAppsAdapter$MyViewHolder;",
        ">;"
    }
.end annotation


# instance fields
.field private activity:Landroid/app/Activity;

.field private mLastClickTime:J

.field private myRedirectAppsList:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Lcom/personal/sdk/MoreApps/RedirectAppsModel;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic this$0:Lcom/personal/sdk/MoreApps/AdRedirectActivity;


# direct methods
.method public constructor <init>(Lcom/personal/sdk/MoreApps/AdRedirectActivity;Landroid/app/Activity;Ljava/util/ArrayList;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/app/Activity;",
            "Ljava/util/ArrayList<",
            "Lcom/personal/sdk/MoreApps/RedirectAppsModel;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/personal/sdk/MoreApps/AdRedirectActivity$MyRedirectAppsAdapter;->this$0:Lcom/personal/sdk/MoreApps/AdRedirectActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Landroidx/recyclerview/widget/RecyclerView$Adapter;-><init>()V

    .line 4
    .line 5
    .line 6
    const-wide/16 v0, 0x0

    .line 7
    .line 8
    iput-wide v0, p0, Lcom/personal/sdk/MoreApps/AdRedirectActivity$MyRedirectAppsAdapter;->mLastClickTime:J

    .line 9
    .line 10
    iput-object p2, p0, Lcom/personal/sdk/MoreApps/AdRedirectActivity$MyRedirectAppsAdapter;->activity:Landroid/app/Activity;

    .line 11
    .line 12
    iput-object p3, p0, Lcom/personal/sdk/MoreApps/AdRedirectActivity$MyRedirectAppsAdapter;->myRedirectAppsList:Ljava/util/ArrayList;

    .line 13
    .line 14
    return-void
.end method

.method public static synthetic access$000(Lcom/personal/sdk/MoreApps/AdRedirectActivity$MyRedirectAppsAdapter;)J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/personal/sdk/MoreApps/AdRedirectActivity$MyRedirectAppsAdapter;->mLastClickTime:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public static synthetic access$002(Lcom/personal/sdk/MoreApps/AdRedirectActivity$MyRedirectAppsAdapter;J)J
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/personal/sdk/MoreApps/AdRedirectActivity$MyRedirectAppsAdapter;->mLastClickTime:J

    .line 2
    .line 3
    return-wide p1
.end method

.method public static synthetic access$100(Lcom/personal/sdk/MoreApps/AdRedirectActivity$MyRedirectAppsAdapter;)Landroid/app/Activity;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/personal/sdk/MoreApps/AdRedirectActivity$MyRedirectAppsAdapter;->activity:Landroid/app/Activity;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public getItemCount()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/personal/sdk/MoreApps/AdRedirectActivity$MyRedirectAppsAdapter;->myRedirectAppsList:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public bridge synthetic onBindViewHolder(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V
    .locals 0

    .line 1
    check-cast p1, Lcom/personal/sdk/MoreApps/AdRedirectActivity$MyRedirectAppsAdapter$MyViewHolder;

    invoke-virtual {p0, p1, p2}, Lcom/personal/sdk/MoreApps/AdRedirectActivity$MyRedirectAppsAdapter;->onBindViewHolder(Lcom/personal/sdk/MoreApps/AdRedirectActivity$MyRedirectAppsAdapter$MyViewHolder;I)V

    return-void
.end method

.method public onBindViewHolder(Lcom/personal/sdk/MoreApps/AdRedirectActivity$MyRedirectAppsAdapter$MyViewHolder;I)V
    .locals 2

    .line 2
    :try_start_0
    iget-object v0, p0, Lcom/personal/sdk/MoreApps/AdRedirectActivity$MyRedirectAppsAdapter;->myRedirectAppsList:Ljava/util/ArrayList;

    invoke-virtual {v0, p2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Lcom/personal/sdk/MoreApps/RedirectAppsModel;

    .line 3
    iget-object v0, p1, Lcom/personal/sdk/MoreApps/AdRedirectActivity$MyRedirectAppsAdapter$MyViewHolder;->rvAppTitle:Landroid/widget/TextView;

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setSelected(Z)V

    .line 4
    iget-object v0, p0, Lcom/personal/sdk/MoreApps/AdRedirectActivity$MyRedirectAppsAdapter;->activity:Landroid/app/Activity;

    invoke-static {v0}, Lcom/bumptech/glide/c;->d(Landroid/app/Activity;)Lcom/bumptech/glide/p;

    move-result-object v0

    invoke-virtual {p2}, Lcom/personal/sdk/MoreApps/RedirectAppsModel;->getMy_appLogo()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lcom/bumptech/glide/p;->m(Ljava/lang/String;)Lcom/bumptech/glide/m;

    move-result-object v0

    iget-object v1, p1, Lcom/personal/sdk/MoreApps/AdRedirectActivity$MyRedirectAppsAdapter$MyViewHolder;->rvAppLogo:Lcom/makeramen/roundedimageview/RoundedImageView;

    invoke-virtual {v0, v1}, Lcom/bumptech/glide/m;->x(Landroid/widget/ImageView;)V

    .line 5
    iget-object v0, p1, Lcom/personal/sdk/MoreApps/AdRedirectActivity$MyRedirectAppsAdapter$MyViewHolder;->rvAppTitle:Landroid/widget/TextView;

    invoke-virtual {p2}, Lcom/personal/sdk/MoreApps/RedirectAppsModel;->getMy_appName()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 6
    invoke-virtual {p2}, Lcom/personal/sdk/MoreApps/RedirectAppsModel;->getMy_appRatting()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Ljava/lang/Float;->parseFloat(Ljava/lang/String;)F

    move-result v0

    .line 7
    iget-object v1, p1, Lcom/personal/sdk/MoreApps/AdRedirectActivity$MyRedirectAppsAdapter$MyViewHolder;->rbAppsRating:Landroid/widget/RatingBar;

    invoke-virtual {v1, v0}, Landroid/widget/RatingBar;->setRating(F)V

    .line 8
    iget-object v0, p1, Landroidx/recyclerview/widget/RecyclerView$ViewHolder;->itemView:Landroid/view/View;

    new-instance v1, Lcom/personal/sdk/MoreApps/AdRedirectActivity$MyRedirectAppsAdapter$1;

    invoke-direct {v1, p0, p2}, Lcom/personal/sdk/MoreApps/AdRedirectActivity$MyRedirectAppsAdapter$1;-><init>(Lcom/personal/sdk/MoreApps/AdRedirectActivity$MyRedirectAppsAdapter;Lcom/personal/sdk/MoreApps/RedirectAppsModel;)V

    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 9
    iget-object p2, p1, Lcom/personal/sdk/MoreApps/AdRedirectActivity$MyRedirectAppsAdapter$MyViewHolder;->btnAppInstall:Landroid/widget/TextView;

    new-instance v0, Lcom/personal/sdk/MoreApps/AdRedirectActivity$MyRedirectAppsAdapter$2;

    invoke-direct {v0, p0, p1}, Lcom/personal/sdk/MoreApps/AdRedirectActivity$MyRedirectAppsAdapter$2;-><init>(Lcom/personal/sdk/MoreApps/AdRedirectActivity$MyRedirectAppsAdapter;Lcom/personal/sdk/MoreApps/AdRedirectActivity$MyRedirectAppsAdapter$MyViewHolder;)V

    invoke-virtual {p2, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
    move-exception p1

    .line 10
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    return-void
.end method

.method public bridge synthetic onCreateViewHolder(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$ViewHolder;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/personal/sdk/MoreApps/AdRedirectActivity$MyRedirectAppsAdapter;->onCreateViewHolder(Landroid/view/ViewGroup;I)Lcom/personal/sdk/MoreApps/AdRedirectActivity$MyRedirectAppsAdapter$MyViewHolder;

    move-result-object p1

    return-object p1
.end method

.method public onCreateViewHolder(Landroid/view/ViewGroup;I)Lcom/personal/sdk/MoreApps/AdRedirectActivity$MyRedirectAppsAdapter$MyViewHolder;
    .locals 2

    .line 2
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object p2

    invoke-static {p2}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    move-result-object p2

    sget v0, Lcom/personal/sdk/R$layout;->layout_redirect_apps_adp:I

    const/4 v1, 0x0

    invoke-virtual {p2, v0, p1, v1}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    move-result-object p1

    .line 3
    new-instance p2, Lcom/personal/sdk/MoreApps/AdRedirectActivity$MyRedirectAppsAdapter$MyViewHolder;

    invoke-direct {p2, p0, p1}, Lcom/personal/sdk/MoreApps/AdRedirectActivity$MyRedirectAppsAdapter$MyViewHolder;-><init>(Lcom/personal/sdk/MoreApps/AdRedirectActivity$MyRedirectAppsAdapter;Landroid/view/View;)V

    return-object p2
.end method
