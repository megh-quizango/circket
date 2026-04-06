.class public final Lm4/a;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Lretrofit2/Callback;


# instance fields
.field public final synthetic j:Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentCommentary;


# direct methods
.method public synthetic constructor <init>(Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentCommentary;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lm4/a;->j:Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentCommentary;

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
    iget-object v0, p0, Lm4/a;->j:Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentCommentary;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->isAdded()Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    iget-object v0, v0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentCommentary;->k:Ld4/k;

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    iget-object v0, v0, Ld4/k;->a:Ljava/util/ArrayList;

    .line 14
    .line 15
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    if-nez v1, :cond_0

    .line 20
    .line 21
    const/4 v1, 0x1

    .line 22
    invoke-static {v0, v1}, Landroidx/compose/ui/graphics/vector/a;->g(Ljava/util/ArrayList;I)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    check-cast v0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/CommonUtils/ViewPagerFragment;

    .line 27
    .line 28
    invoke-virtual {v0}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/CommonUtils/ViewPagerFragment;->b()V

    .line 29
    .line 30
    .line 31
    :cond_0
    return-void
.end method

.method public onFailure(Lretrofit2/Call;Ljava/lang/Throwable;)V
    .locals 0

    .line 1
    return-void
.end method

.method public onResponse(Lretrofit2/Call;Lretrofit2/Response;)V
    .locals 6

    .line 1
    iget-object p1, p0, Lm4/a;->j:Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentCommentary;

    .line 2
    .line 3
    invoke-virtual {p1}, Landroidx/fragment/app/Fragment;->isAdded()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_6

    .line 8
    .line 9
    invoke-virtual {p2}, Lretrofit2/Response;->body()Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    goto/16 :goto_0

    .line 16
    .line 17
    :cond_0
    invoke-virtual {p2}, Lretrofit2/Response;->body()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object p2

    .line 21
    check-cast p2, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/commantary/CommentsMain;

    .line 22
    .line 23
    invoke-virtual {p2}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/commantary/CommentsMain;->getInnings()Ljava/util/ArrayList;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    if-nez v0, :cond_1

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_1
    invoke-virtual {p2}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/commantary/CommentsMain;->getInnings()Ljava/util/ArrayList;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    const/4 v1, 0x1

    .line 39
    if-lt v0, v1, :cond_2

    .line 40
    .line 41
    iget-object v2, p1, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentCommentary;->k:Ld4/k;

    .line 42
    .line 43
    new-instance v3, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/commentary/Ing1stCommFragment;

    .line 44
    .line 45
    invoke-direct {v3}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/commentary/Ing1stCommFragment;-><init>()V

    .line 46
    .line 47
    .line 48
    const/4 v4, 0x0

    .line 49
    const-string v5, "1st"

    .line 50
    .line 51
    invoke-static {v4, v5, p2}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentCommentary;->b(ILjava/lang/String;Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/commantary/CommentsMain;)Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v4

    .line 55
    invoke-virtual {v2, v3, v4}, Ld4/k;->a(Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/CommonUtils/ViewPagerFragment;Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    :cond_2
    const/4 v2, 0x2

    .line 59
    if-lt v0, v2, :cond_3

    .line 60
    .line 61
    iget-object v3, p1, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentCommentary;->k:Ld4/k;

    .line 62
    .line 63
    new-instance v4, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/commentary/Ing2ndCommFragment;

    .line 64
    .line 65
    invoke-direct {v4}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/commentary/Ing2ndCommFragment;-><init>()V

    .line 66
    .line 67
    .line 68
    const-string v5, "2nd"

    .line 69
    .line 70
    invoke-static {v1, v5, p2}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentCommentary;->b(ILjava/lang/String;Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/commantary/CommentsMain;)Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object v1

    .line 74
    invoke-virtual {v3, v4, v1}, Ld4/k;->a(Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/CommonUtils/ViewPagerFragment;Ljava/lang/String;)V

    .line 75
    .line 76
    .line 77
    :cond_3
    const/4 v1, 0x3

    .line 78
    if-lt v0, v1, :cond_4

    .line 79
    .line 80
    iget-object v3, p1, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentCommentary;->k:Ld4/k;

    .line 81
    .line 82
    new-instance v4, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/commentary/Ing3rdCommFragment;

    .line 83
    .line 84
    invoke-direct {v4}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/commentary/Ing3rdCommFragment;-><init>()V

    .line 85
    .line 86
    .line 87
    const-string v5, "3rd"

    .line 88
    .line 89
    invoke-static {v2, v5, p2}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentCommentary;->b(ILjava/lang/String;Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/commantary/CommentsMain;)Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object v2

    .line 93
    invoke-virtual {v3, v4, v2}, Ld4/k;->a(Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/CommonUtils/ViewPagerFragment;Ljava/lang/String;)V

    .line 94
    .line 95
    .line 96
    :cond_4
    const/4 v2, 0x4

    .line 97
    if-lt v0, v2, :cond_5

    .line 98
    .line 99
    iget-object v2, p1, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentCommentary;->k:Ld4/k;

    .line 100
    .line 101
    new-instance v3, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/commentary/Ing4thCommFragment;

    .line 102
    .line 103
    invoke-direct {v3}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/commentary/Ing4thCommFragment;-><init>()V

    .line 104
    .line 105
    .line 106
    const-string v4, "4th"

    .line 107
    .line 108
    invoke-static {v1, v4, p2}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentCommentary;->b(ILjava/lang/String;Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/commantary/CommentsMain;)Ljava/lang/String;

    .line 109
    .line 110
    .line 111
    move-result-object p2

    .line 112
    invoke-virtual {v2, v3, p2}, Ld4/k;->a(Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/CommonUtils/ViewPagerFragment;Ljava/lang/String;)V

    .line 113
    .line 114
    .line 115
    :cond_5
    iget-object p2, p1, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentCommentary;->l:Ll0/h;

    .line 116
    .line 117
    iget-object p2, p2, Ll0/h;->m:Ljava/lang/Object;

    .line 118
    .line 119
    check-cast p2, Landroidx/viewpager/widget/ViewPager;

    .line 120
    .line 121
    invoke-virtual {p2, v0}, Landroidx/viewpager/widget/ViewPager;->setOffscreenPageLimit(I)V

    .line 122
    .line 123
    .line 124
    iget-object p2, p1, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentCommentary;->l:Ll0/h;

    .line 125
    .line 126
    iget-object p2, p2, Ll0/h;->m:Ljava/lang/Object;

    .line 127
    .line 128
    check-cast p2, Landroidx/viewpager/widget/ViewPager;

    .line 129
    .line 130
    iget-object v0, p1, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentCommentary;->k:Ld4/k;

    .line 131
    .line 132
    invoke-virtual {p2, v0}, Landroidx/viewpager/widget/ViewPager;->setAdapter(Landroidx/viewpager/widget/PagerAdapter;)V

    .line 133
    .line 134
    .line 135
    iget-object p1, p1, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentCommentary;->l:Ll0/h;

    .line 136
    .line 137
    iget-object p2, p1, Ll0/h;->l:Ljava/lang/Object;

    .line 138
    .line 139
    check-cast p2, Lcom/google/android/material/tabs/TabLayout;

    .line 140
    .line 141
    iget-object p1, p1, Ll0/h;->m:Ljava/lang/Object;

    .line 142
    .line 143
    check-cast p1, Landroidx/viewpager/widget/ViewPager;

    .line 144
    .line 145
    invoke-virtual {p2, p1}, Lcom/google/android/material/tabs/TabLayout;->setupWithViewPager(Landroidx/viewpager/widget/ViewPager;)V

    .line 146
    .line 147
    .line 148
    :cond_6
    :goto_0
    return-void
.end method
