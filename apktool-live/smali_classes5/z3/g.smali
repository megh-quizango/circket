.class public final Lz3/g;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Lcom/personal/sdk/MyCallback;


# instance fields
.field public final synthetic j:I

.field public final synthetic k:Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;


# direct methods
.method public synthetic constructor <init>(Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;I)V
    .locals 0

    .line 1
    iput p2, p0, Lz3/g;->j:I

    .line 2
    .line 3
    iput-object p1, p0, Lz3/g;->k:Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final callbackCall()V
    .locals 4

    .line 1
    iget v0, p0, Lz3/g;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lz3/g;->k:Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;

    .line 7
    .line 8
    invoke-virtual {v0}, Landroid/app/Activity;->finish()V

    .line 9
    .line 10
    .line 11
    return-void

    .line 12
    :pswitch_0
    sget-object v0, Lcom/personal/sdk/AdConstValue;->App_Not_Streaming_Status:Ljava/lang/String;

    .line 13
    .line 14
    const-string v1, ""

    .line 15
    .line 16
    invoke-static {v0, v1}, Lcom/personal/sdk/Ad_SharedPref;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    const-string v2, "1"

    .line 21
    .line 22
    invoke-virtual {v0, v2}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    iget-object v2, p0, Lz3/g;->k:Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;

    .line 27
    .line 28
    if-nez v0, :cond_1

    .line 29
    .line 30
    iget-object v0, v2, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->j:Ljava/lang/String;

    .line 31
    .line 32
    invoke-virtual {v0, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    if-eqz v0, :cond_0

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_0
    new-instance v0, Landroid/content/Intent;

    .line 40
    .line 41
    const-class v1, Lcom/livecricket/matchupdate/fastcricketscore/Activity/WebLiveStreamingActivity;

    .line 42
    .line 43
    invoke-direct {v0, v2, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 44
    .line 45
    .line 46
    const-string v1, "liveStreamingUrl"

    .line 47
    .line 48
    iget-object v3, v2, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->j:Ljava/lang/String;

    .line 49
    .line 50
    invoke-virtual {v0, v1, v3}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 51
    .line 52
    .line 53
    const-string v1, "HideLogo"

    .line 54
    .line 55
    iget-object v3, v2, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->k:Ljava/lang/String;

    .line 56
    .line 57
    invoke-virtual {v0, v1, v3}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 58
    .line 59
    .line 60
    const-string v1, "HideLogoBottom"

    .line 61
    .line 62
    iget-object v3, v2, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->l:Ljava/lang/String;

    .line 63
    .line 64
    invoke-virtual {v0, v1, v3}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 65
    .line 66
    .line 67
    invoke-virtual {v2, v0}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 68
    .line 69
    .line 70
    goto :goto_1

    .line 71
    :cond_1
    :goto_0
    new-instance v0, Landroid/content/Intent;

    .line 72
    .line 73
    const-class v1, Lcom/livecricket/matchupdate/fastcricketscore/Activity/NoLiveStreamingActivity;

    .line 74
    .line 75
    invoke-direct {v0, v2, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 76
    .line 77
    .line 78
    const-string v1, "league_name"

    .line 79
    .line 80
    iget-object v3, v2, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->R:Ljava/lang/String;

    .line 81
    .line 82
    invoke-virtual {v0, v1, v3}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 83
    .line 84
    .line 85
    const-string v1, "league_banner"

    .line 86
    .line 87
    iget-object v3, v2, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->S:Ljava/lang/String;

    .line 88
    .line 89
    invoke-virtual {v0, v1, v3}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 90
    .line 91
    .line 92
    invoke-virtual {v2, v0}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 93
    .line 94
    .line 95
    :goto_1
    return-void

    .line 96
    :pswitch_1
    sget-object v0, Lcom/personal/sdk/AdConstValue;->App_Not_Streaming_Status:Ljava/lang/String;

    .line 97
    .line 98
    const-string v1, ""

    .line 99
    .line 100
    invoke-static {v0, v1}, Lcom/personal/sdk/Ad_SharedPref;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    move-result-object v0

    .line 104
    const-string v2, "1"

    .line 105
    .line 106
    invoke-virtual {v0, v2}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 107
    .line 108
    .line 109
    move-result v0

    .line 110
    iget-object v2, p0, Lz3/g;->k:Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;

    .line 111
    .line 112
    if-nez v0, :cond_3

    .line 113
    .line 114
    iget-object v0, v2, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->j:Ljava/lang/String;

    .line 115
    .line 116
    invoke-virtual {v0, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 117
    .line 118
    .line 119
    move-result v0

    .line 120
    if-eqz v0, :cond_2

    .line 121
    .line 122
    goto :goto_2

    .line 123
    :cond_2
    new-instance v0, Landroid/content/Intent;

    .line 124
    .line 125
    const-class v1, Lcom/livecricket/matchupdate/fastcricketscore/Activity/WebLiveStreamingActivity;

    .line 126
    .line 127
    invoke-direct {v0, v2, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 128
    .line 129
    .line 130
    const-string v1, "liveStreamingUrl"

    .line 131
    .line 132
    iget-object v3, v2, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->j:Ljava/lang/String;

    .line 133
    .line 134
    invoke-virtual {v0, v1, v3}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 135
    .line 136
    .line 137
    const-string v1, "HideLogo"

    .line 138
    .line 139
    iget-object v3, v2, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->k:Ljava/lang/String;

    .line 140
    .line 141
    invoke-virtual {v0, v1, v3}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 142
    .line 143
    .line 144
    const-string v1, "HideLogoBottom"

    .line 145
    .line 146
    iget-object v3, v2, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->l:Ljava/lang/String;

    .line 147
    .line 148
    invoke-virtual {v0, v1, v3}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 149
    .line 150
    .line 151
    invoke-virtual {v2, v0}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 152
    .line 153
    .line 154
    goto :goto_3

    .line 155
    :cond_3
    :goto_2
    new-instance v0, Landroid/content/Intent;

    .line 156
    .line 157
    const-class v1, Lcom/livecricket/matchupdate/fastcricketscore/Activity/NoLiveStreamingActivity;

    .line 158
    .line 159
    invoke-direct {v0, v2, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 160
    .line 161
    .line 162
    const-string v1, "league_name"

    .line 163
    .line 164
    iget-object v3, v2, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->R:Ljava/lang/String;

    .line 165
    .line 166
    invoke-virtual {v0, v1, v3}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 167
    .line 168
    .line 169
    const-string v1, "league_banner"

    .line 170
    .line 171
    iget-object v3, v2, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->S:Ljava/lang/String;

    .line 172
    .line 173
    invoke-virtual {v0, v1, v3}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 174
    .line 175
    .line 176
    invoke-virtual {v2, v0}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 177
    .line 178
    .line 179
    :goto_3
    return-void

    .line 180
    nop

    .line 181
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
