.class public Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/SelectTournamentActivity$a;
.super Landroidx/recyclerview/widget/RecyclerView$Adapter;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/SelectTournamentActivity;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/SelectTournamentActivity$a$a;
    }
.end annotation


# instance fields
.field public final a:Ljava/util/List;

.field public b:I

.field public final c:Ln4/k;

.field public final d:Landroid/app/Activity;


# direct methods
.method public constructor <init>(Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/SelectTournamentActivity;Landroid/app/Activity;Ljava/util/List;Ln4/k;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/app/Activity;",
            "Ljava/util/List<",
            "Lp4/d;",
            ">;",
            "Ln4/k;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Landroidx/recyclerview/widget/RecyclerView$Adapter;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 p1, -0x1

    .line 5
    iput p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/SelectTournamentActivity$a;->b:I

    .line 6
    .line 7
    iput-object p2, p0, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/SelectTournamentActivity$a;->d:Landroid/app/Activity;

    .line 8
    .line 9
    iput-object p3, p0, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/SelectTournamentActivity$a;->a:Ljava/util/List;

    .line 10
    .line 11
    iput-object p4, p0, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/SelectTournamentActivity$a;->c:Ln4/k;

    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final getItemCount()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/SelectTournamentActivity$a;->a:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final onBindViewHolder(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V
    .locals 4

    .line 1
    check-cast p1, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/SelectTournamentActivity$a$a;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/SelectTournamentActivity$a;->a:Ljava/util/List;

    .line 4
    .line 5
    invoke-interface {v0, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Lp4/d;

    .line 10
    .line 11
    iget-object v1, p1, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/SelectTournamentActivity$a$a;->a:Landroid/widget/TextView;

    .line 12
    .line 13
    const/4 v2, 0x1

    .line 14
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setSelected(Z)V

    .line 15
    .line 16
    .line 17
    iget-object v1, p1, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/SelectTournamentActivity$a$a;->a:Landroid/widget/TextView;

    .line 18
    .line 19
    iget-object v2, v0, Lp4/d;->b:Ljava/lang/String;

    .line 20
    .line 21
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 22
    .line 23
    .line 24
    iget-boolean v2, v0, Lp4/d;->c:Z

    .line 25
    .line 26
    iget-object v3, p0, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/SelectTournamentActivity$a;->d:Landroid/app/Activity;

    .line 27
    .line 28
    if-eqz v2, :cond_0

    .line 29
    .line 30
    sget v2, Lcom/livecricket/matchupdate/fastcricketscore/R$drawable;->ic_btn_extra_unselected:I

    .line 31
    .line 32
    invoke-virtual {v1, v2}, Landroid/view/View;->setBackgroundResource(I)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {v3}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    sget v3, Lcom/livecricket/matchupdate/fastcricketscore/R$color;->black:I

    .line 40
    .line 41
    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getColor(I)I

    .line 42
    .line 43
    .line 44
    move-result v2

    .line 45
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setTextColor(I)V

    .line 46
    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_0
    sget v2, Lcom/livecricket/matchupdate/fastcricketscore/R$drawable;->ic_btn_extra_selected:I

    .line 50
    .line 51
    invoke-virtual {v1, v2}, Landroid/view/View;->setBackgroundResource(I)V

    .line 52
    .line 53
    .line 54
    invoke-virtual {v3}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 55
    .line 56
    .line 57
    move-result-object v2

    .line 58
    sget v3, Lcom/livecricket/matchupdate/fastcricketscore/R$color;->white:I

    .line 59
    .line 60
    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getColor(I)I

    .line 61
    .line 62
    .line 63
    move-result v2

    .line 64
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setTextColor(I)V

    .line 65
    .line 66
    .line 67
    :goto_0
    iget-object p1, p1, Landroidx/recyclerview/widget/RecyclerView$ViewHolder;->itemView:Landroid/view/View;

    .line 68
    .line 69
    new-instance v1, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/b;

    .line 70
    .line 71
    invoke-direct {v1, p0, v0, p2}, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/b;-><init>(Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/SelectTournamentActivity$a;Lp4/d;I)V

    .line 72
    .line 73
    .line 74
    invoke-virtual {p1, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 75
    .line 76
    .line 77
    return-void
.end method

.method public final onCreateViewHolder(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$ViewHolder;
    .locals 2

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    invoke-static {p2}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 6
    .line 7
    .line 8
    move-result-object p2

    .line 9
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$layout;->_item_name:I

    .line 10
    .line 11
    const/4 v1, 0x0

    .line 12
    invoke-virtual {p2, v0, p1, v1}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    new-instance p2, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/SelectTournamentActivity$a$a;

    .line 17
    .line 18
    invoke-direct {p2, p0, p1}, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/SelectTournamentActivity$a$a;-><init>(Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/SelectTournamentActivity$a;Landroid/view/View;)V

    .line 19
    .line 20
    .line 21
    return-object p2
.end method
