.class public final Lm4/c;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Lretrofit2/Callback;


# instance fields
.field public final synthetic j:Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentSummary;


# direct methods
.method public synthetic constructor <init>(Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentSummary;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lm4/c;->j:Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentSummary;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public a()V
    .locals 2

    .line 1
    iget-object v0, p0, Lm4/c;->j:Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentSummary;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {v1}, Landroid/app/Activity;->isDestroyed()Z

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    if-nez v1, :cond_0

    .line 18
    .line 19
    invoke-virtual {v0}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentSummary;->d()V

    .line 20
    .line 21
    .line 22
    :cond_0
    return-void
.end method

.method public onFailure(Lretrofit2/Call;Ljava/lang/Throwable;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lm4/c;->j:Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentSummary;

    .line 2
    .line 3
    iget-object p1, p1, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentSummary;->m:Lq4/d;

    .line 4
    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    iget-object p1, p1, Lq4/d;->k:Landroid/widget/ImageView;

    .line 8
    .line 9
    const/16 p2, 0x8

    .line 10
    .line 11
    invoke-virtual {p1, p2}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
.end method

.method public onResponse(Lretrofit2/Call;Lretrofit2/Response;)V
    .locals 18

    move-object/from16 v1, p0

    .line 1
    iget-object v2, v1, Lm4/c;->j:Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentSummary;

    invoke-virtual {v2}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    move-result-object v0

    const/16 v3, 0x8

    if-eqz v0, :cond_29

    .line 2
    invoke-virtual {v2}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    move-result-object v0

    invoke-virtual {v0}, Landroid/app/Activity;->isDestroyed()Z

    move-result v0

    if-nez v0, :cond_29

    .line 3
    invoke-virtual/range {p2 .. p2}, Lretrofit2/Response;->body()Ljava/lang/Object;

    move-result-object v0

    if-eqz v0, :cond_29

    .line 4
    check-cast v0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Summary;

    sput-object v0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentSummary;->o:Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Summary;

    .line 5
    iget-object v4, v2, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentSummary;->l:Lq4/h;

    .line 6
    iget-object v4, v4, Lq4/h;->n:Landroidx/appcompat/widget/AppCompatTextView;

    .line 7
    invoke-virtual {v0}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Summary;->getFixture()Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Fixture;

    move-result-object v0

    invoke-virtual {v0}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Fixture;->getCompetition()Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Competition;

    move-result-object v0

    if-eqz v0, :cond_0

    .line 8
    sget-object v0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentSummary;->o:Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Summary;

    invoke-virtual {v0}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Summary;->getFixture()Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Fixture;

    move-result-object v0

    invoke-virtual {v0}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Fixture;->getCompetition()Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Competition;

    move-result-object v0

    invoke-virtual {v0}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Competition;->getName()Ljava/lang/String;

    move-result-object v0

    goto :goto_0

    .line 9
    :cond_0
    sget-object v0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentSummary;->o:Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Summary;

    invoke-virtual {v0}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Summary;->getFixture()Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Fixture;

    move-result-object v0

    invoke-virtual {v0}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Fixture;->getName()Ljava/lang/String;

    move-result-object v0

    .line 10
    :goto_0
    invoke-virtual {v4, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 11
    iget-object v0, v2, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentSummary;->l:Lq4/h;

    iget-object v0, v0, Lq4/h;->m:Landroidx/appcompat/widget/AppCompatTextView;

    sget-object v4, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentSummary;->o:Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Summary;

    invoke-virtual {v4}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Summary;->getFixture()Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Fixture;

    move-result-object v4

    invoke-virtual {v4}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Fixture;->getGameStatus()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v0, v4}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 12
    iget-object v0, v2, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentSummary;->l:Lq4/h;

    iget-object v0, v0, Lq4/h;->u:Landroidx/appcompat/widget/AppCompatTextView;

    .line 13
    sget-object v4, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentSummary;->o:Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Summary;

    invoke-virtual {v4}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Summary;->getFixture()Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Fixture;

    move-result-object v4

    invoke-virtual {v4}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Fixture;->getCompetition()Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Competition;

    move-result-object v4

    const/4 v5, 0x0

    if-eqz v4, :cond_1

    sget-object v4, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentSummary;->o:Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Summary;

    invoke-virtual {v4}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Summary;->getFixture()Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Fixture;

    move-result-object v4

    invoke-virtual {v4}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Fixture;->getCompetition()Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Competition;

    move-result-object v4

    invoke-virtual {v4}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Competition;->getFormats()Ljava/util/ArrayList;

    move-result-object v4

    if-eqz v4, :cond_1

    sget-object v4, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentSummary;->o:Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Summary;

    invoke-virtual {v4}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Summary;->getFixture()Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Fixture;

    move-result-object v4

    invoke-virtual {v4}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Fixture;->getCompetition()Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Competition;

    move-result-object v4

    invoke-virtual {v4}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Competition;->getFormats()Ljava/util/ArrayList;

    move-result-object v4

    invoke-virtual {v4}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v4

    if-nez v4, :cond_1

    .line 14
    sget-object v4, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentSummary;->o:Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Summary;

    invoke-virtual {v4}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Summary;->getFixture()Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Fixture;

    move-result-object v4

    invoke-virtual {v4}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Fixture;->getCompetition()Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Competition;

    move-result-object v4

    invoke-virtual {v4}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Competition;->getFormats()Ljava/util/ArrayList;

    move-result-object v4

    invoke-virtual {v4, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Format;

    invoke-virtual {v4}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Format;->getAssociatedMatchType()Ljava/lang/String;

    move-result-object v4

    goto :goto_1

    .line 15
    :cond_1
    sget-object v4, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentSummary;->o:Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Summary;

    invoke-virtual {v4}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Summary;->getFixture()Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Fixture;

    move-result-object v4

    invoke-virtual {v4}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Fixture;->getGameType()Ljava/lang/String;

    move-result-object v4

    .line 16
    :goto_1
    invoke-virtual {v0, v4}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 17
    iget-object v0, v2, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentSummary;->l:Lq4/h;

    iget-object v4, v0, Lq4/h;->v:Landroidx/appcompat/widget/AppCompatTextView;

    .line 18
    sget-object v0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentSummary;->o:Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Summary;

    invoke-virtual {v0}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Summary;->getFixture()Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Fixture;

    move-result-object v0

    invoke-virtual {v0}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Fixture;->getResultText()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    move-result v0

    const-string v6, "UTC"

    const-string v7, "yyyy-MM-dd\'T\'HH:mm:ss\'Z\'"

    if-eqz v0, :cond_2

    .line 19
    sget-object v0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentSummary;->o:Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Summary;

    invoke-virtual {v0}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Summary;->getFixture()Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Fixture;

    move-result-object v0

    invoke-virtual {v0}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Fixture;->getStartDateTime()Ljava/lang/String;

    move-result-object v0

    .line 20
    new-instance v8, Ljava/text/SimpleDateFormat;

    invoke-direct {v8, v7}, Ljava/text/SimpleDateFormat;-><init>(Ljava/lang/String;)V

    .line 21
    invoke-static {v6}, Ljava/util/TimeZone;->getTimeZone(Ljava/lang/String;)Ljava/util/TimeZone;

    move-result-object v9

    invoke-virtual {v8, v9}, Ljava/text/DateFormat;->setTimeZone(Ljava/util/TimeZone;)V

    .line 22
    new-instance v9, Ljava/text/SimpleDateFormat;

    const-string v10, "dd MMM yyyy  hh:mmaa"

    invoke-direct {v9, v10}, Ljava/text/SimpleDateFormat;-><init>(Ljava/lang/String;)V

    .line 23
    invoke-static {}, Ljava/util/TimeZone;->getDefault()Ljava/util/TimeZone;

    move-result-object v10

    invoke-virtual {v9, v10}, Ljava/text/DateFormat;->setTimeZone(Ljava/util/TimeZone;)V

    .line 24
    :try_start_0
    invoke-virtual {v8, v0}, Ljava/text/DateFormat;->parse(Ljava/lang/String;)Ljava/util/Date;

    move-result-object v0

    invoke-virtual {v9, v0}, Ljava/text/DateFormat;->format(Ljava/util/Date;)Ljava/lang/String;

    move-result-object v0
    :try_end_0
    .catch Ljava/text/ParseException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_2

    :catch_0
    move-exception v0

    .line 25
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V

    const/4 v0, 0x0

    goto :goto_2

    .line 26
    :cond_2
    sget-object v0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentSummary;->o:Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Summary;

    invoke-virtual {v0}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Summary;->getFixture()Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Fixture;

    move-result-object v0

    invoke-virtual {v0}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Fixture;->getResultText()Ljava/lang/String;

    move-result-object v0

    .line 27
    :goto_2
    invoke-virtual {v4, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 28
    iget-object v0, v2, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentSummary;->m:Lq4/d;

    iget-object v0, v0, Lq4/d;->M:Landroidx/appcompat/widget/AppCompatTextView;

    .line 29
    sget-object v4, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentSummary;->o:Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Summary;

    invoke-virtual {v4}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Summary;->getFixture()Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Fixture;

    move-result-object v4

    invoke-virtual {v4}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Fixture;->getHomeTeam()Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/HomeTeam;

    move-result-object v4

    const-string v8, "Home"

    if-eqz v4, :cond_3

    .line 30
    sget-object v4, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentSummary;->o:Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Summary;

    invoke-virtual {v4}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Summary;->getFixture()Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Fixture;

    move-result-object v4

    invoke-virtual {v4}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Fixture;->getHomeTeam()Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/HomeTeam;

    move-result-object v4

    invoke-virtual {v4}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/HomeTeam;->getShortName()Ljava/lang/String;

    move-result-object v4

    goto :goto_3

    :cond_3
    move-object v4, v8

    .line 31
    :goto_3
    invoke-virtual {v0, v4}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 32
    iget-object v0, v2, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentSummary;->m:Lq4/d;

    iget-object v0, v0, Lq4/d;->L:Landroid/widget/TextView;

    .line 33
    sget-object v4, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentSummary;->o:Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Summary;

    invoke-virtual {v4}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Summary;->getFixture()Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Fixture;

    move-result-object v4

    invoke-virtual {v4}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Fixture;->getHomeTeam()Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/HomeTeam;

    move-result-object v4

    if-eqz v4, :cond_4

    .line 34
    sget-object v4, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentSummary;->o:Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Summary;

    invoke-virtual {v4}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Summary;->getFixture()Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Fixture;

    move-result-object v4

    invoke-virtual {v4}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Fixture;->getHomeTeam()Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/HomeTeam;

    move-result-object v4

    invoke-virtual {v4}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/HomeTeam;->getName()Ljava/lang/String;

    move-result-object v4

    goto :goto_4

    .line 35
    :cond_4
    const-string v4, "Left Side View"

    .line 36
    :goto_4
    invoke-virtual {v0, v4}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 37
    iget-object v0, v2, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentSummary;->m:Lq4/d;

    iget-object v0, v0, Lq4/d;->r:Landroidx/appcompat/widget/AppCompatTextView;

    .line 38
    sget-object v4, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentSummary;->o:Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Summary;

    invoke-virtual {v4}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Summary;->getFixture()Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Fixture;

    move-result-object v4

    invoke-virtual {v4}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Fixture;->getAwayTeam()Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/AwayTeam;

    move-result-object v4

    const-string v9, "Away"

    if-eqz v4, :cond_5

    .line 39
    sget-object v4, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentSummary;->o:Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Summary;

    invoke-virtual {v4}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Summary;->getFixture()Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Fixture;

    move-result-object v4

    invoke-virtual {v4}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Fixture;->getAwayTeam()Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/AwayTeam;

    move-result-object v4

    invoke-virtual {v4}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/AwayTeam;->getShortName()Ljava/lang/String;

    move-result-object v4

    goto :goto_5

    :cond_5
    move-object v4, v9

    .line 40
    :goto_5
    invoke-virtual {v0, v4}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 41
    iget-object v0, v2, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentSummary;->m:Lq4/d;

    iget-object v0, v0, Lq4/d;->q:Landroid/widget/TextView;

    .line 42
    sget-object v4, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentSummary;->o:Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Summary;

    invoke-virtual {v4}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Summary;->getFixture()Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Fixture;

    move-result-object v4

    invoke-virtual {v4}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Fixture;->getAwayTeam()Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/AwayTeam;

    move-result-object v4

    if-eqz v4, :cond_6

    .line 43
    sget-object v4, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentSummary;->o:Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Summary;

    invoke-virtual {v4}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Summary;->getFixture()Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Fixture;

    move-result-object v4

    invoke-virtual {v4}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Fixture;->getAwayTeam()Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/AwayTeam;

    move-result-object v4

    invoke-virtual {v4}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/AwayTeam;->getName()Ljava/lang/String;

    move-result-object v4

    goto :goto_6

    .line 44
    :cond_6
    const-string v4, "Right Side View"

    .line 45
    :goto_6
    invoke-virtual {v0, v4}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 46
    invoke-virtual {v2}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    move-result-object v0

    .line 47
    sget-object v4, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentSummary;->o:Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Summary;

    invoke-virtual {v4}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Summary;->getFixture()Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Fixture;

    move-result-object v4

    invoke-virtual {v4}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Fixture;->getHomeTeam()Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/HomeTeam;

    move-result-object v4

    if-eqz v4, :cond_7

    .line 48
    sget-object v4, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentSummary;->o:Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Summary;

    invoke-virtual {v4}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Summary;->getFixture()Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Fixture;

    move-result-object v4

    invoke-virtual {v4}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Fixture;->getHomeTeam()Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/HomeTeam;

    move-result-object v4

    invoke-virtual {v4}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/HomeTeam;->getLogoUrl()Ljava/lang/String;

    move-result-object v4

    goto :goto_7

    .line 49
    :cond_7
    sget v4, Lcom/livecricket/matchupdate/fastcricketscore/R$drawable;->ic_flag:I

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    .line 50
    :goto_7
    invoke-static {v0}, Lcom/bumptech/glide/c;->d(Landroid/app/Activity;)Lcom/bumptech/glide/p;

    move-result-object v0

    .line 51
    const-class v10, Landroid/graphics/drawable/Drawable;

    invoke-virtual {v0, v10}, Lcom/bumptech/glide/p;->i(Ljava/lang/Class;)Lcom/bumptech/glide/m;

    move-result-object v0

    .line 52
    invoke-virtual {v0, v4}, Lcom/bumptech/glide/m;->B(Ljava/lang/Object;)Lcom/bumptech/glide/m;

    move-result-object v0

    .line 53
    iget-object v4, v2, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentSummary;->l:Lq4/h;

    iget-object v4, v4, Lq4/h;->k:Lde/hdodenhof/circleimageview/CircleImageView;

    .line 54
    invoke-virtual {v0, v4}, Lcom/bumptech/glide/m;->x(Landroid/widget/ImageView;)V

    .line 55
    invoke-virtual {v2}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    move-result-object v0

    .line 56
    sget-object v4, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentSummary;->o:Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Summary;

    invoke-virtual {v4}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Summary;->getFixture()Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Fixture;

    move-result-object v4

    invoke-virtual {v4}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Fixture;->getAwayTeam()Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/AwayTeam;

    move-result-object v4

    if-eqz v4, :cond_8

    .line 57
    sget-object v4, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentSummary;->o:Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Summary;

    invoke-virtual {v4}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Summary;->getFixture()Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Fixture;

    move-result-object v4

    invoke-virtual {v4}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Fixture;->getAwayTeam()Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/AwayTeam;

    move-result-object v4

    invoke-virtual {v4}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/AwayTeam;->getLogoUrl()Ljava/lang/String;

    move-result-object v4

    goto :goto_8

    .line 58
    :cond_8
    sget v4, Lcom/livecricket/matchupdate/fastcricketscore/R$drawable;->ic_flag:I

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    .line 59
    :goto_8
    invoke-static {v0}, Lcom/bumptech/glide/c;->d(Landroid/app/Activity;)Lcom/bumptech/glide/p;

    move-result-object v0

    .line 60
    invoke-virtual {v0, v10}, Lcom/bumptech/glide/p;->i(Ljava/lang/Class;)Lcom/bumptech/glide/m;

    move-result-object v0

    .line 61
    invoke-virtual {v0, v4}, Lcom/bumptech/glide/m;->B(Ljava/lang/Object;)Lcom/bumptech/glide/m;

    move-result-object v0

    .line 62
    iget-object v4, v2, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentSummary;->l:Lq4/h;

    iget-object v4, v4, Lq4/h;->l:Lde/hdodenhof/circleimageview/CircleImageView;

    .line 63
    invoke-virtual {v0, v4}, Lcom/bumptech/glide/m;->x(Landroid/widget/ImageView;)V

    .line 64
    iget-object v0, v2, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentSummary;->l:Lq4/h;

    iget-object v0, v0, Lq4/h;->o:Landroidx/appcompat/widget/AppCompatTextView;

    .line 65
    sget-object v4, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentSummary;->o:Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Summary;

    invoke-virtual {v4}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Summary;->getFixture()Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Fixture;

    move-result-object v4

    invoke-virtual {v4}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Fixture;->getHomeTeam()Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/HomeTeam;

    move-result-object v4

    if-eqz v4, :cond_9

    .line 66
    sget-object v4, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentSummary;->o:Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Summary;

    invoke-virtual {v4}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Summary;->getFixture()Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Fixture;

    move-result-object v4

    invoke-virtual {v4}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Fixture;->getHomeTeam()Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/HomeTeam;

    move-result-object v4

    invoke-virtual {v4}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/HomeTeam;->getShortName()Ljava/lang/String;

    move-result-object v8

    .line 67
    :cond_9
    invoke-virtual {v0, v8}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 68
    iget-object v0, v2, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentSummary;->l:Lq4/h;

    iget-object v0, v0, Lq4/h;->r:Landroidx/appcompat/widget/AppCompatTextView;

    .line 69
    sget-object v4, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentSummary;->o:Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Summary;

    invoke-virtual {v4}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Summary;->getFixture()Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Fixture;

    move-result-object v4

    invoke-virtual {v4}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Fixture;->getAwayTeam()Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/AwayTeam;

    move-result-object v4

    if-eqz v4, :cond_a

    .line 70
    sget-object v4, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentSummary;->o:Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Summary;

    invoke-virtual {v4}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Summary;->getFixture()Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Fixture;

    move-result-object v4

    invoke-virtual {v4}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Fixture;->getAwayTeam()Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/AwayTeam;

    move-result-object v4

    invoke-virtual {v4}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/AwayTeam;->getShortName()Ljava/lang/String;

    move-result-object v9

    .line 71
    :cond_a
    invoke-virtual {v0, v9}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 72
    sget-object v0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentSummary;->o:Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Summary;

    invoke-virtual {v0}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Summary;->getFixture()Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Fixture;

    move-result-object v0

    invoke-virtual {v0}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Fixture;->getHomeTeam()Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/HomeTeam;

    move-result-object v0

    if-eqz v0, :cond_b

    .line 73
    sget-object v0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentSummary;->o:Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Summary;

    invoke-virtual {v0}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Summary;->getFixture()Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Fixture;

    move-result-object v0

    invoke-virtual {v0}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Fixture;->getHomeTeam()Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/HomeTeam;

    move-result-object v0

    invoke-virtual {v0}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/HomeTeam;->getName()Ljava/lang/String;

    move-result-object v0

    goto :goto_9

    .line 74
    :cond_b
    const-string v0, "Home Team"

    .line 75
    :goto_9
    sget-object v4, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentSummary;->o:Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Summary;

    invoke-virtual {v4}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Summary;->getFixture()Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Fixture;

    move-result-object v4

    invoke-virtual {v4}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Fixture;->getAwayTeam()Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/AwayTeam;

    move-result-object v4

    if-eqz v4, :cond_c

    .line 76
    sget-object v4, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentSummary;->o:Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Summary;

    invoke-virtual {v4}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Summary;->getFixture()Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Fixture;

    move-result-object v4

    invoke-virtual {v4}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Fixture;->getAwayTeam()Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/AwayTeam;

    move-result-object v4

    invoke-virtual {v4}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/AwayTeam;->getName()Ljava/lang/String;

    move-result-object v4

    goto :goto_a

    .line 77
    :cond_c
    const-string v4, "Away Team"

    .line 78
    :goto_a
    iget-object v8, v2, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentSummary;->m:Lq4/d;

    iget-object v8, v8, Lq4/d;->K:Landroid/widget/TextView;

    invoke-virtual {v8, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 79
    iget-object v0, v2, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentSummary;->m:Lq4/d;

    iget-object v0, v0, Lq4/d;->p:Landroid/widget/TextView;

    invoke-virtual {v0, v4}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 80
    iget-object v0, v2, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentSummary;->m:Lq4/d;

    iget-object v0, v0, Lq4/d;->m:Landroid/widget/LinearLayout;

    new-instance v4, Lm4/d;

    const/4 v8, 0x0

    invoke-direct {v4, v2, v8}, Lm4/d;-><init>(Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentSummary;I)V

    invoke-virtual {v0, v4}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 81
    iget-object v0, v2, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentSummary;->m:Lq4/d;

    iget-object v0, v0, Lq4/d;->l:Landroid/widget/LinearLayout;

    new-instance v4, Lm4/d;

    const/4 v8, 0x1

    invoke-direct {v4, v2, v8}, Lm4/d;-><init>(Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentSummary;I)V

    invoke-virtual {v0, v4}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 82
    sget-object v0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentSummary;->o:Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Summary;

    invoke-virtual {v0}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Summary;->getFixture()Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Fixture;

    move-result-object v0

    invoke-virtual {v0}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Fixture;->getIsLive()Ljava/lang/Boolean;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    const-string v4, ", "

    const-string v8, " "

    const-string v9, ""

    const-string v10, "-"

    if-nez v0, :cond_d

    sget-object v0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentSummary;->o:Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Summary;

    invoke-virtual {v0}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Summary;->getFixture()Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Fixture;

    move-result-object v0

    invoke-virtual {v0}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Fixture;->getIsCompleted()Ljava/lang/Boolean;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-nez v0, :cond_d

    sget-object v0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentSummary;->o:Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Summary;

    invoke-virtual {v0}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Summary;->getFixture()Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Fixture;

    move-result-object v0

    invoke-virtual {v0}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Fixture;->getIsInProgress()Ljava/lang/Boolean;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-nez v0, :cond_d

    .line 83
    iget-object v0, v2, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentSummary;->m:Lq4/d;

    iget-object v0, v0, Lq4/d;->o:Landroid/widget/LinearLayout;

    invoke-virtual {v0, v3}, Landroid/view/View;->setVisibility(I)V

    goto/16 :goto_11

    .line 84
    :cond_d
    sget-object v0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentSummary;->o:Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Summary;

    invoke-virtual {v0}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Summary;->getFixture()Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Fixture;

    move-result-object v0

    invoke-virtual {v0}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Fixture;->getInnings()Ljava/util/ArrayList;

    move-result-object v0

    if-eqz v0, :cond_19

    sget-object v0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentSummary;->o:Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Summary;

    invoke-virtual {v0}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Summary;->getFixture()Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Fixture;

    move-result-object v0

    invoke-virtual {v0}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Fixture;->getInnings()Ljava/util/ArrayList;

    move-result-object v0

    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v0

    if-lez v0, :cond_19

    .line 85
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 86
    new-instance v11, Ljava/lang/StringBuilder;

    invoke-direct {v11}, Ljava/lang/StringBuilder;-><init>()V

    .line 87
    new-instance v12, Ljava/lang/StringBuilder;

    invoke-direct {v12}, Ljava/lang/StringBuilder;-><init>()V

    .line 88
    new-instance v13, Ljava/lang/StringBuilder;

    invoke-direct {v13}, Ljava/lang/StringBuilder;-><init>()V

    .line 89
    sget-object v14, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentSummary;->o:Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Summary;

    invoke-virtual {v14}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Summary;->getFixture()Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Fixture;

    move-result-object v14

    invoke-virtual {v14}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Fixture;->getInnings()Ljava/util/ArrayList;

    move-result-object v14

    .line 90
    invoke-virtual {v14}, Ljava/util/ArrayList;->size()I

    move-result v15

    move v3, v5

    :goto_b
    if-ge v3, v15, :cond_13

    .line 91
    invoke-virtual {v14, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v16

    check-cast v16, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Inning;

    add-int/lit8 v3, v3, 0x1

    .line 92
    sget-object v17, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentSummary;->o:Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Summary;

    invoke-virtual/range {v17 .. v17}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Summary;->getFixture()Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Fixture;

    move-result-object v17

    invoke-virtual/range {v17 .. v17}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Fixture;->getHomeTeamId()Ljava/lang/Integer;

    move-result-object v5

    invoke-virtual/range {v16 .. v16}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Inning;->getBattingTeamId()Ljava/lang/Integer;

    move-result-object v1

    invoke-virtual {v5, v1}, Ljava/lang/Integer;->equals(Ljava/lang/Object;)Z

    move-result v1

    const-string v5, "d-"

    move/from16 v17, v1

    const-string v1, " & "

    if-eqz v17, :cond_10

    move/from16 v17, v3

    .line 93
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v3, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_e

    .line 94
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 95
    invoke-virtual {v12, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 96
    :cond_e
    invoke-virtual/range {v16 .. v16}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Inning;->getIsDeclared()Ljava/lang/Boolean;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    if-eqz v1, :cond_f

    .line 97
    invoke-virtual/range {v16 .. v16}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Inning;->getNumberOfWicketsFallen()Ljava/lang/Integer;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 98
    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 99
    invoke-virtual/range {v16 .. v16}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Inning;->getRunsScored()Ljava/lang/Integer;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    goto :goto_c

    .line 100
    :cond_f
    invoke-virtual/range {v16 .. v16}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Inning;->getNumberOfWicketsFallen()Ljava/lang/Integer;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 101
    invoke-virtual {v0, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 102
    invoke-virtual/range {v16 .. v16}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Inning;->getRunsScored()Ljava/lang/Integer;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 103
    :goto_c
    invoke-virtual/range {v16 .. v16}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Inning;->getOversBowled()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v12, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    goto :goto_e

    :cond_10
    move/from16 v17, v3

    .line 104
    invoke-virtual {v11}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v3, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_11

    .line 105
    invoke-virtual {v11, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 106
    invoke-virtual {v13, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 107
    :cond_11
    invoke-virtual/range {v16 .. v16}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Inning;->getIsDeclared()Ljava/lang/Boolean;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    if-eqz v1, :cond_12

    .line 108
    invoke-virtual/range {v16 .. v16}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Inning;->getNumberOfWicketsFallen()Ljava/lang/Integer;

    move-result-object v1

    invoke-virtual {v11, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 109
    invoke-virtual {v11, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 110
    invoke-virtual/range {v16 .. v16}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Inning;->getRunsScored()Ljava/lang/Integer;

    move-result-object v1

    invoke-virtual {v11, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    goto :goto_d

    .line 111
    :cond_12
    invoke-virtual/range {v16 .. v16}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Inning;->getNumberOfWicketsFallen()Ljava/lang/Integer;

    move-result-object v1

    invoke-virtual {v11, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 112
    invoke-virtual {v11, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 113
    invoke-virtual/range {v16 .. v16}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Inning;->getRunsScored()Ljava/lang/Integer;

    move-result-object v1

    invoke-virtual {v11, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 114
    :goto_d
    invoke-virtual/range {v16 .. v16}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Inning;->getOversBowled()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v13, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :goto_e
    move-object/from16 v1, p0

    move/from16 v3, v17

    const/4 v5, 0x0

    goto/16 :goto_b

    .line 115
    :cond_13
    iget-object v1, v2, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentSummary;->l:Lq4/h;

    iget-object v1, v1, Lq4/h;->q:Landroidx/appcompat/widget/AppCompatTextView;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 116
    iget-object v0, v2, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentSummary;->l:Lq4/h;

    iget-object v0, v0, Lq4/h;->p:Landroidx/appcompat/widget/AppCompatTextView;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v3, "("

    invoke-direct {v1, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v5, ")"

    invoke-virtual {v1, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 117
    iget-object v0, v2, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentSummary;->l:Lq4/h;

    iget-object v0, v0, Lq4/h;->t:Landroidx/appcompat/widget/AppCompatTextView;

    invoke-virtual {v11}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 118
    iget-object v0, v2, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentSummary;->l:Lq4/h;

    iget-object v0, v0, Lq4/h;->s:Landroidx/appcompat/widget/AppCompatTextView;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 119
    sget-object v0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentSummary;->o:Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Summary;

    invoke-virtual {v0}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Summary;->getFixture()Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Fixture;

    move-result-object v0

    invoke-virtual {v0}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Fixture;->getInnings()Ljava/util/ArrayList;

    move-result-object v0

    sget-object v1, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentSummary;->o:Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Summary;

    invoke-virtual {v1}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Summary;->getFixture()Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Fixture;

    move-result-object v1

    invoke-virtual {v1}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Fixture;->getInnings()Ljava/util/ArrayList;

    move-result-object v1

    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    move-result v1

    add-int/lit8 v1, v1, -0x1

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Inning;

    .line 120
    new-instance v1, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentSummary$a;

    invoke-direct {v1, v2}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentSummary$a;-><init>(Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentSummary;)V

    .line 121
    filled-new-array {v0}, [Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Inning;

    move-result-object v3

    .line 122
    invoke-virtual {v1, v3}, Landroid/os/AsyncTask;->execute([Ljava/lang/Object;)Landroid/os/AsyncTask;

    .line 123
    invoke-virtual {v0}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Inning;->getPartnership()Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Partnership;

    move-result-object v1

    if-eqz v1, :cond_14

    .line 124
    iget-object v1, v2, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentSummary;->m:Lq4/d;

    iget-object v1, v1, Lq4/d;->T:Landroid/widget/TextView;

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v0}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Inning;->getPartnership()Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Partnership;

    move-result-object v5

    invoke-virtual {v5}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Partnership;->getTotalRunsScored()Ljava/lang/Integer;

    move-result-object v5

    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v5, " Runs, "

    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Inning;->getPartnership()Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Partnership;

    move-result-object v5

    invoke-virtual {v5}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Partnership;->getTotalBallsFaced()Ljava/lang/Integer;

    move-result-object v5

    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v5, " balls, RR: "

    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Inning;->getPartnership()Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Partnership;

    move-result-object v5

    invoke-virtual {v5}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Partnership;->getRunrate()Ljava/lang/Double;

    move-result-object v5

    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v1, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 125
    iget-object v1, v2, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentSummary;->m:Lq4/d;

    iget-object v1, v1, Lq4/d;->U:Landroid/widget/TextView;

    .line 126
    new-instance v3, Ljava/lang/StringBuilder;

    const-string v5, "( "

    invoke-direct {v3, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 127
    invoke-virtual {v0}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Inning;->getPartnership()Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Partnership;

    move-result-object v5

    invoke-virtual {v5}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Partnership;->getFirstPlayerId()Ljava/lang/Integer;

    move-result-object v5

    .line 128
    sget-object v11, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 129
    invoke-static {v5, v11}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentSummary;->c(Ljava/lang/Integer;Ljava/lang/Boolean;)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 130
    invoke-virtual {v3, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 131
    invoke-virtual {v0}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Inning;->getPartnership()Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Partnership;

    move-result-object v5

    invoke-virtual {v5}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Partnership;->getFirstPlayerRunsScored()Ljava/lang/Integer;

    move-result-object v5

    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 132
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 133
    invoke-virtual {v0}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Inning;->getPartnership()Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Partnership;

    move-result-object v5

    invoke-virtual {v5}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Partnership;->getSecondPlayerId()Ljava/lang/Integer;

    move-result-object v5

    invoke-static {v5, v11}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentSummary;->c(Ljava/lang/Integer;Ljava/lang/Boolean;)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 134
    invoke-virtual {v3, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 135
    invoke-virtual {v0}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Inning;->getPartnership()Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Partnership;

    move-result-object v5

    invoke-virtual {v5}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Partnership;->getSecondPlayerRunsScored()Ljava/lang/Integer;

    move-result-object v5

    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 136
    const-string v5, " )"

    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 137
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v1, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 138
    :cond_14
    invoke-virtual {v0}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Inning;->getBowlers()Ljava/util/ArrayList;

    move-result-object v1

    if-eqz v1, :cond_17

    invoke-virtual {v0}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Inning;->getBowlers()Ljava/util/ArrayList;

    move-result-object v1

    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    move-result v1

    if-lez v1, :cond_17

    const/4 v1, 0x0

    .line 139
    :goto_f
    invoke-virtual {v0}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Inning;->getBowlers()Ljava/util/ArrayList;

    move-result-object v3

    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    move-result v3

    if-lt v1, v3, :cond_15

    goto/16 :goto_10

    .line 140
    :cond_15
    invoke-virtual {v0}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Inning;->getBowlers()Ljava/util/ArrayList;

    move-result-object v3

    invoke-virtual {v3, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Bowler;

    invoke-virtual {v3}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Bowler;->getIsOnStrike()Ljava/lang/Boolean;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v3

    if-eqz v3, :cond_16

    .line 141
    invoke-virtual {v0}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Inning;->getBowlers()Ljava/util/ArrayList;

    move-result-object v3

    invoke-virtual {v3, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Bowler;

    .line 142
    iget-object v3, v2, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentSummary;->m:Lq4/d;

    iget-object v3, v3, Lq4/d;->G:Landroidx/appcompat/widget/AppCompatTextView;

    invoke-virtual {v1}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Bowler;->getPlayerId()Ljava/lang/Integer;

    move-result-object v5

    sget-object v11, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-static {v5, v11}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentSummary;->c(Ljava/lang/Integer;Ljava/lang/Boolean;)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v3, v5}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 143
    iget-object v3, v2, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentSummary;->m:Lq4/d;

    iget-object v3, v3, Lq4/d;->H:Landroidx/appcompat/widget/AppCompatTextView;

    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v1}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Bowler;->getOversBowled()Ljava/lang/String;

    move-result-object v11

    invoke-virtual {v11}, Ljava/lang/String;->toString()Ljava/lang/String;

    move-result-object v11

    invoke-virtual {v5, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v11, "."

    invoke-virtual {v5, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Bowler;->getBallsBowled()Ljava/lang/Integer;

    move-result-object v11

    invoke-virtual {v5, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v3, v5}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 144
    iget-object v3, v2, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentSummary;->m:Lq4/d;

    iget-object v3, v3, Lq4/d;->F:Landroidx/appcompat/widget/AppCompatTextView;

    invoke-virtual {v1}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Bowler;->getMaidensBowled()Ljava/lang/Integer;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/Integer;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v3, v5}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 145
    iget-object v3, v2, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentSummary;->m:Lq4/d;

    iget-object v3, v3, Lq4/d;->I:Landroidx/appcompat/widget/AppCompatTextView;

    invoke-virtual {v1}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Bowler;->getRunsConceded()Ljava/lang/Integer;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/Integer;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v3, v5}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 146
    iget-object v3, v2, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentSummary;->m:Lq4/d;

    iget-object v3, v3, Lq4/d;->J:Landroidx/appcompat/widget/AppCompatTextView;

    invoke-virtual {v1}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Bowler;->getWicketsTaken()Ljava/lang/Integer;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/Integer;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v3, v5}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 147
    iget-object v3, v2, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentSummary;->m:Lq4/d;

    iget-object v3, v3, Lq4/d;->E:Landroidx/appcompat/widget/AppCompatTextView;

    invoke-virtual {v1}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Bowler;->getEconomy()Ljava/lang/Double;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Double;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v3, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    goto :goto_10

    :cond_16
    add-int/lit8 v1, v1, 0x1

    goto/16 :goto_f

    .line 148
    :cond_17
    :goto_10
    invoke-virtual {v0}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Inning;->getBattingTeamId()Ljava/lang/Integer;

    move-result-object v0

    sget-object v1, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentSummary;->o:Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Summary;

    invoke-virtual {v1}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Summary;->getFixture()Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Fixture;

    move-result-object v1

    invoke-virtual {v1}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Fixture;->getHomeTeamId()Ljava/lang/Integer;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/Integer;->equals(Ljava/lang/Object;)Z

    move-result v0

    const/4 v1, 0x4

    if-eqz v0, :cond_18

    .line 149
    iget-object v0, v2, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentSummary;->m:Lq4/d;

    iget-object v0, v0, Lq4/d;->n:Lq4/h;

    iget-object v0, v0, Lq4/h;->x:Landroid/widget/ImageView;

    const/4 v3, 0x0

    invoke-virtual {v0, v3}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 150
    iget-object v0, v2, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentSummary;->m:Lq4/d;

    iget-object v0, v0, Lq4/d;->n:Lq4/h;

    iget-object v0, v0, Lq4/h;->w:Landroid/widget/ImageView;

    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setVisibility(I)V

    goto :goto_11

    .line 151
    :cond_18
    iget-object v0, v2, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentSummary;->m:Lq4/d;

    iget-object v0, v0, Lq4/d;->n:Lq4/h;

    iget-object v0, v0, Lq4/h;->x:Landroid/widget/ImageView;

    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 152
    iget-object v0, v2, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentSummary;->m:Lq4/d;

    iget-object v0, v0, Lq4/d;->n:Lq4/h;

    iget-object v0, v0, Lq4/h;->w:Landroid/widget/ImageView;

    const/4 v3, 0x0

    invoke-virtual {v0, v3}, Landroid/widget/ImageView;->setVisibility(I)V

    goto :goto_11

    .line 153
    :cond_19
    iget-object v0, v2, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentSummary;->l:Lq4/h;

    iget-object v0, v0, Lq4/h;->q:Landroidx/appcompat/widget/AppCompatTextView;

    const-string v1, "0-00"

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 154
    iget-object v0, v2, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentSummary;->l:Lq4/h;

    iget-object v0, v0, Lq4/h;->p:Landroidx/appcompat/widget/AppCompatTextView;

    const-string v3, "(0.0)"

    invoke-virtual {v0, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 155
    iget-object v0, v2, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentSummary;->l:Lq4/h;

    iget-object v0, v0, Lq4/h;->t:Landroidx/appcompat/widget/AppCompatTextView;

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 156
    iget-object v0, v2, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentSummary;->l:Lq4/h;

    iget-object v0, v0, Lq4/h;->s:Landroidx/appcompat/widget/AppCompatTextView;

    invoke-virtual {v0, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 157
    :goto_11
    sget-object v0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentSummary;->o:Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Summary;

    invoke-virtual {v0}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Summary;->getFixture()Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Fixture;

    move-result-object v0

    invoke-virtual {v0}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Fixture;->getCompetition()Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Competition;

    move-result-object v0

    if-nez v0, :cond_1b

    .line 158
    sget-object v0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentSummary;->o:Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Summary;

    invoke-virtual {v0}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Summary;->getFixture()Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Fixture;

    move-result-object v0

    invoke-virtual {v0}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Fixture;->getGameType()Ljava/lang/String;

    :cond_1a
    const/4 v3, 0x0

    goto :goto_12

    .line 159
    :cond_1b
    sget-object v0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentSummary;->o:Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Summary;

    invoke-virtual {v0}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Summary;->getFixture()Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Fixture;

    move-result-object v0

    invoke-virtual {v0}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Fixture;->getCompetition()Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Competition;

    move-result-object v0

    invoke-virtual {v0}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Competition;->getFormats()Ljava/util/ArrayList;

    move-result-object v0

    if-eqz v0, :cond_1a

    sget-object v0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentSummary;->o:Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Summary;

    invoke-virtual {v0}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Summary;->getFixture()Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Fixture;

    move-result-object v0

    invoke-virtual {v0}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Fixture;->getCompetition()Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Competition;

    move-result-object v0

    invoke-virtual {v0}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Competition;->getFormats()Ljava/util/ArrayList;

    move-result-object v0

    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_1a

    sget-object v0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentSummary;->o:Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Summary;

    invoke-virtual {v0}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Summary;->getFixture()Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Fixture;

    move-result-object v0

    invoke-virtual {v0}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Fixture;->getCompetition()Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Competition;

    move-result-object v0

    invoke-virtual {v0}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Competition;->getFormats()Ljava/util/ArrayList;

    move-result-object v0

    const/4 v3, 0x0

    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Format;

    invoke-virtual {v0}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Format;->getAssociatedMatchType()Ljava/lang/String;

    move-result-object v0

    const-string v1, "Test"

    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1c

    .line 160
    sget-object v0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentSummary;->o:Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Summary;

    invoke-virtual {v0}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Summary;->getFixture()Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Fixture;

    move-result-object v0

    invoke-virtual {v0}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Fixture;->getMatchDay()Ljava/lang/Integer;

    .line 161
    :cond_1c
    :goto_12
    sget-object v0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentSummary;->o:Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Summary;

    invoke-virtual {v0}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Summary;->getFixture()Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Fixture;

    move-result-object v0

    invoke-virtual {v0}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Fixture;->getVenue()Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Venue;

    move-result-object v0

    if-eqz v0, :cond_1d

    .line 162
    sget-object v0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentSummary;->o:Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Summary;

    invoke-virtual {v0}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Summary;->getFixture()Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Fixture;

    move-result-object v0

    invoke-virtual {v0}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Fixture;->getVenue()Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Venue;

    move-result-object v0

    invoke-virtual {v0}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Venue;->getName()Ljava/lang/String;

    .line 163
    :cond_1d
    iget-object v0, v2, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentSummary;->m:Lq4/d;

    iget-object v1, v0, Lq4/d;->N:Landroid/widget/TextView;

    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$string;->str_match_date:I

    invoke-virtual {v2, v0}, Landroidx/fragment/app/Fragment;->getString(I)Ljava/lang/String;

    move-result-object v5

    sget-object v0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentSummary;->o:Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Summary;

    invoke-virtual {v0}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Summary;->getFixture()Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Fixture;

    move-result-object v0

    invoke-virtual {v0}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Fixture;->getStartDateTime()Ljava/lang/String;

    move-result-object v0

    sget-object v11, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentSummary;->o:Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Summary;

    invoke-virtual {v11}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Summary;->getFixture()Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Fixture;

    move-result-object v11

    invoke-virtual {v11}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Fixture;->getEndDateTime()Ljava/lang/String;

    move-result-object v11

    .line 164
    new-instance v12, Ljava/text/SimpleDateFormat;

    invoke-direct {v12, v7}, Ljava/text/SimpleDateFormat;-><init>(Ljava/lang/String;)V

    .line 165
    invoke-static {v6}, Ljava/util/TimeZone;->getTimeZone(Ljava/lang/String;)Ljava/util/TimeZone;

    move-result-object v6

    invoke-virtual {v12, v6}, Ljava/text/DateFormat;->setTimeZone(Ljava/util/TimeZone;)V

    .line 166
    new-instance v6, Ljava/text/SimpleDateFormat;

    const-string v7, "EEE dd MMM yyyy hh:mmaa"

    invoke-direct {v6, v7}, Ljava/text/SimpleDateFormat;-><init>(Ljava/lang/String;)V

    .line 167
    invoke-static {}, Ljava/util/TimeZone;->getDefault()Ljava/util/TimeZone;

    move-result-object v7

    invoke-virtual {v6, v7}, Ljava/text/DateFormat;->setTimeZone(Ljava/util/TimeZone;)V

    .line 168
    :try_start_1
    invoke-virtual {v12, v0}, Ljava/text/DateFormat;->parse(Ljava/lang/String;)Ljava/util/Date;

    move-result-object v0

    .line 169
    invoke-virtual {v12, v11}, Ljava/text/DateFormat;->parse(Ljava/lang/String;)Ljava/util/Date;

    move-result-object v7

    .line 170
    new-instance v11, Ljava/lang/StringBuilder;

    invoke-direct {v11, v9}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v6, v0}, Ljava/text/DateFormat;->format(Ljava/util/Date;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v11, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, " - "

    invoke-virtual {v11, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6, v7}, Ljava/text/DateFormat;->format(Ljava/util/Date;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v11, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v11}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0
    :try_end_1
    .catch Ljava/text/ParseException; {:try_start_1 .. :try_end_1} :catch_1

    goto :goto_13

    :catch_1
    move-exception v0

    .line 171
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V

    move-object v0, v9

    .line 172
    :goto_13
    filled-new-array {v0}, [Ljava/lang/Object;

    move-result-object v0

    invoke-static {v5, v0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Landroid/text/Html;->fromHtml(Ljava/lang/String;)Landroid/text/Spanned;

    move-result-object v0

    invoke-virtual {v1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 173
    iget-object v0, v2, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentSummary;->m:Lq4/d;

    iget-object v0, v0, Lq4/d;->S:Landroid/widget/TextView;

    .line 174
    sget v1, Lcom/livecricket/matchupdate/fastcricketscore/R$string;->str_match_vanue:I

    invoke-virtual {v2, v1}, Landroidx/fragment/app/Fragment;->getString(I)Ljava/lang/String;

    move-result-object v1

    .line 175
    sget-object v5, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentSummary;->o:Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Summary;

    invoke-virtual {v5}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Summary;->getFixture()Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Fixture;

    move-result-object v5

    invoke-virtual {v5}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Fixture;->getVenue()Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Venue;

    move-result-object v5

    if-nez v5, :cond_1e

    move-object v5, v10

    goto :goto_14

    .line 176
    :cond_1e
    sget-object v5, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentSummary;->o:Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Summary;

    invoke-virtual {v5}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Summary;->getFixture()Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Fixture;

    move-result-object v5

    invoke-virtual {v5}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Fixture;->getVenue()Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Venue;

    move-result-object v5

    invoke-virtual {v5}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Venue;->getName()Ljava/lang/String;

    move-result-object v5

    .line 177
    :goto_14
    filled-new-array {v5}, [Ljava/lang/Object;

    move-result-object v5

    invoke-static {v1, v5}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Landroid/text/Html;->fromHtml(Ljava/lang/String;)Landroid/text/Spanned;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 178
    iget-object v0, v2, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentSummary;->m:Lq4/d;

    iget-object v0, v0, Lq4/d;->P:Landroid/widget/TextView;

    sget v1, Lcom/livecricket/matchupdate/fastcricketscore/R$string;->st_tv_match_toss:I

    invoke-virtual {v2, v1}, Landroidx/fragment/app/Fragment;->getString(I)Ljava/lang/String;

    move-result-object v1

    sget-object v5, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentSummary;->o:Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Summary;

    invoke-virtual {v5}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Summary;->getFixture()Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Fixture;

    move-result-object v5

    invoke-virtual {v5}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Fixture;->getTossResult()Ljava/lang/String;

    move-result-object v5

    filled-new-array {v5}, [Ljava/lang/Object;

    move-result-object v5

    invoke-static {v1, v5}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Landroid/text/Html;->fromHtml(Ljava/lang/String;)Landroid/text/Spanned;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 179
    sget-object v0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentSummary;->o:Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Summary;

    invoke-virtual {v0}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Summary;->getFixture()Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Fixture;

    move-result-object v0

    invoke-virtual {v0}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Fixture;->getOfficials()Ljava/util/ArrayList;

    move-result-object v0

    if-eqz v0, :cond_29

    sget-object v0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentSummary;->o:Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Summary;

    invoke-virtual {v0}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Summary;->getFixture()Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Fixture;

    move-result-object v0

    invoke-virtual {v0}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Fixture;->getOfficials()Ljava/util/ArrayList;

    move-result-object v0

    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v0

    if-lez v0, :cond_29

    .line 180
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 181
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 182
    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 183
    sget-object v6, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentSummary;->o:Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Summary;

    invoke-virtual {v6}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Summary;->getFixture()Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Fixture;

    move-result-object v6

    invoke-virtual {v6}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Fixture;->getOfficials()Ljava/util/ArrayList;

    move-result-object v6

    .line 184
    invoke-virtual {v6}, Ljava/util/ArrayList;->size()I

    move-result v7

    :cond_1f
    :goto_15
    if-ge v3, v7, :cond_25

    .line 185
    invoke-virtual {v6, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Official;

    add-int/lit8 v3, v3, 0x1

    .line 186
    invoke-virtual {v11}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Official;->getUmpireType()Ljava/lang/String;

    move-result-object v12

    const-string v13, "OnField"

    invoke-virtual {v12, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v12

    if-eqz v12, :cond_21

    .line 187
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v12

    invoke-virtual {v12, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v12

    if-nez v12, :cond_20

    .line 188
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 189
    :cond_20
    invoke-virtual {v11}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Official;->getFirstName()Ljava/lang/String;

    move-result-object v12

    invoke-virtual {v0, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 190
    invoke-virtual {v0, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 191
    invoke-virtual {v11}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Official;->getLastName()Ljava/lang/String;

    move-result-object v12

    invoke-virtual {v0, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 192
    :cond_21
    invoke-virtual {v11}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Official;->getUmpireType()Ljava/lang/String;

    move-result-object v12

    const-string v13, "Video"

    invoke-virtual {v12, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v12

    if-eqz v12, :cond_23

    .line 193
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v12

    invoke-virtual {v12, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v12

    if-nez v12, :cond_22

    .line 194
    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 195
    :cond_22
    invoke-virtual {v11}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Official;->getFirstName()Ljava/lang/String;

    move-result-object v12

    invoke-virtual {v1, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 196
    const-string v12, "  "

    invoke-virtual {v1, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 197
    invoke-virtual {v11}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Official;->getLastName()Ljava/lang/String;

    move-result-object v12

    invoke-virtual {v1, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 198
    :cond_23
    invoke-virtual {v11}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Official;->getUmpireType()Ljava/lang/String;

    move-result-object v12

    const-string v13, "MatchReferee"

    invoke-virtual {v12, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v12

    if-eqz v12, :cond_1f

    .line 199
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v12

    invoke-virtual {v12, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v12

    if-nez v12, :cond_24

    .line 200
    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 201
    :cond_24
    invoke-virtual {v11}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Official;->getFirstName()Ljava/lang/String;

    move-result-object v12

    invoke-virtual {v5, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 202
    invoke-virtual {v5, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 203
    invoke-virtual {v11}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Official;->getLastName()Ljava/lang/String;

    move-result-object v11

    invoke-virtual {v5, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    goto/16 :goto_15

    .line 204
    :cond_25
    iget-object v3, v2, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentSummary;->m:Lq4/d;

    iget-object v3, v3, Lq4/d;->R:Landroid/widget/TextView;

    .line 205
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->length()I

    move-result v4

    if-nez v4, :cond_26

    move-object v0, v10

    goto :goto_16

    .line 206
    :cond_26
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    .line 207
    :goto_16
    invoke-static {v0}, Landroid/text/Html;->fromHtml(Ljava/lang/String;)Landroid/text/Spanned;

    move-result-object v0

    invoke-virtual {v3, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 208
    iget-object v0, v2, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentSummary;->m:Lq4/d;

    iget-object v0, v0, Lq4/d;->Q:Landroid/widget/TextView;

    .line 209
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->length()I

    move-result v3

    if-nez v3, :cond_27

    move-object v1, v10

    goto :goto_17

    .line 210
    :cond_27
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    .line 211
    :goto_17
    invoke-static {v1}, Landroid/text/Html;->fromHtml(Ljava/lang/String;)Landroid/text/Spanned;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 212
    iget-object v0, v2, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentSummary;->m:Lq4/d;

    iget-object v0, v0, Lq4/d;->O:Landroid/widget/TextView;

    .line 213
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->length()I

    move-result v1

    if-eqz v1, :cond_28

    .line 214
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v10

    .line 215
    :cond_28
    invoke-static {v10}, Landroid/text/Html;->fromHtml(Ljava/lang/String;)Landroid/text/Spanned;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 216
    :cond_29
    iget-object v0, v2, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentSummary;->m:Lq4/d;

    if-eqz v0, :cond_2a

    .line 217
    iget-object v0, v0, Lq4/d;->k:Landroid/widget/ImageView;

    const/16 v1, 0x8

    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setVisibility(I)V

    :cond_2a
    return-void
.end method
