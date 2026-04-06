.class public La4/i;
.super Landroidx/recyclerview/widget/RecyclerView$Adapter;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        La4/i$a;
    }
.end annotation


# instance fields
.field public final a:Ljava/util/List;

.field public final b:Landroid/app/Activity;


# direct methods
.method public constructor <init>(Landroid/app/Activity;Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/app/Activity;",
            "Ljava/util/List<",
            "Lcom/livecricket/matchupdate/fastcricketscore/Models/DON_ResultDatum;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Landroidx/recyclerview/widget/RecyclerView$Adapter;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, La4/i;->b:Landroid/app/Activity;

    .line 5
    .line 6
    iput-object p2, p0, La4/i;->a:Ljava/util/List;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final getItemCount()I
    .locals 1

    .line 1
    iget-object v0, p0, La4/i;->a:Ljava/util/List;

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
    .locals 9

    .line 1
    check-cast p1, La4/i$a;

    .line 2
    .line 3
    iget-object v0, p0, La4/i;->a:Ljava/util/List;

    .line 4
    .line 5
    invoke-interface {v0, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    check-cast v1, Lcom/livecricket/matchupdate/fastcricketscore/Models/DON_ResultDatum;

    .line 10
    .line 11
    invoke-virtual {v1}, Lcom/livecricket/matchupdate/fastcricketscore/Models/DON_ResultDatum;->getMatchDate()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    const-string v2, " "

    .line 16
    .line 17
    invoke-virtual {v1, v2}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    iget-object v3, p0, La4/i;->b:Landroid/app/Activity;

    .line 22
    .line 23
    invoke-static {v3}, Lcom/bumptech/glide/c;->d(Landroid/app/Activity;)Lcom/bumptech/glide/p;

    .line 24
    .line 25
    .line 26
    move-result-object v4

    .line 27
    invoke-interface {v0, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v5

    .line 31
    check-cast v5, Lcom/livecricket/matchupdate/fastcricketscore/Models/DON_ResultDatum;

    .line 32
    .line 33
    invoke-virtual {v5}, Lcom/livecricket/matchupdate/fastcricketscore/Models/DON_ResultDatum;->getTeam1data()Ljava/util/List;

    .line 34
    .line 35
    .line 36
    move-result-object v5

    .line 37
    const/4 v6, 0x0

    .line 38
    invoke-interface {v5, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object v5

    .line 42
    check-cast v5, Lcom/livecricket/matchupdate/fastcricketscore/Models/DON_Team1datum;

    .line 43
    .line 44
    invoke-virtual {v5}, Lcom/livecricket/matchupdate/fastcricketscore/Models/DON_Team1datum;->getTeamLogo()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v5

    .line 48
    invoke-virtual {v4, v5}, Lcom/bumptech/glide/p;->m(Ljava/lang/String;)Lcom/bumptech/glide/m;

    .line 49
    .line 50
    .line 51
    move-result-object v4

    .line 52
    iget-object v5, p1, La4/i$a;->b:Landroid/widget/ImageView;

    .line 53
    .line 54
    invoke-virtual {v4, v5}, Lcom/bumptech/glide/m;->x(Landroid/widget/ImageView;)V

    .line 55
    .line 56
    .line 57
    invoke-virtual {v3}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 58
    .line 59
    .line 60
    move-result-object v3

    .line 61
    invoke-static {v3}, Lcom/bumptech/glide/c;->e(Landroid/content/Context;)Lcom/bumptech/glide/p;

    .line 62
    .line 63
    .line 64
    move-result-object v3

    .line 65
    invoke-interface {v0, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    move-result-object v4

    .line 69
    check-cast v4, Lcom/livecricket/matchupdate/fastcricketscore/Models/DON_ResultDatum;

    .line 70
    .line 71
    invoke-virtual {v4}, Lcom/livecricket/matchupdate/fastcricketscore/Models/DON_ResultDatum;->getTeam2data()Ljava/util/List;

    .line 72
    .line 73
    .line 74
    move-result-object v4

    .line 75
    invoke-interface {v4, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object v4

    .line 79
    check-cast v4, Lcom/livecricket/matchupdate/fastcricketscore/Models/DON_Team2datum;

    .line 80
    .line 81
    invoke-virtual {v4}, Lcom/livecricket/matchupdate/fastcricketscore/Models/DON_Team2datum;->getTeamLogo()Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object v4

    .line 85
    invoke-virtual {v3, v4}, Lcom/bumptech/glide/p;->m(Ljava/lang/String;)Lcom/bumptech/glide/m;

    .line 86
    .line 87
    .line 88
    move-result-object v3

    .line 89
    iget-object v4, p1, La4/i$a;->a:Landroid/widget/ImageView;

    .line 90
    .line 91
    invoke-virtual {v3, v4}, Lcom/bumptech/glide/m;->x(Landroid/widget/ImageView;)V

    .line 92
    .line 93
    .line 94
    iget-object v3, p1, La4/i$a;->e:Landroid/widget/TextView;

    .line 95
    .line 96
    new-instance v4, Ljava/lang/StringBuilder;

    .line 97
    .line 98
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 99
    .line 100
    .line 101
    aget-object v5, v1, v6

    .line 102
    .line 103
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 104
    .line 105
    .line 106
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 107
    .line 108
    .line 109
    const/4 v2, 0x1

    .line 110
    aget-object v1, v1, v2

    .line 111
    .line 112
    const-string v2, " PM"

    .line 113
    .line 114
    const-string v5, " AM"

    .line 115
    .line 116
    :try_start_0
    new-instance v7, Ljava/text/SimpleDateFormat;

    .line 117
    .line 118
    const-string v8, "hh:mm"

    .line 119
    .line 120
    invoke-direct {v7, v8}, Ljava/text/SimpleDateFormat;-><init>(Ljava/lang/String;)V

    .line 121
    .line 122
    .line 123
    invoke-virtual {v7, v1}, Ljava/text/DateFormat;->parse(Ljava/lang/String;)Ljava/util/Date;

    .line 124
    .line 125
    .line 126
    move-result-object v8

    .line 127
    invoke-virtual {v7, v8}, Ljava/text/DateFormat;->format(Ljava/util/Date;)Ljava/lang/String;

    .line 128
    .line 129
    .line 130
    move-result-object v7

    .line 131
    invoke-virtual {v7, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 132
    .line 133
    .line 134
    move-result v8

    .line 135
    if-eqz v8, :cond_0

    .line 136
    .line 137
    invoke-virtual {v7, v5}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 138
    .line 139
    .line 140
    move-result-object v1

    .line 141
    goto :goto_1

    .line 142
    :catch_0
    move-exception v2

    .line 143
    goto :goto_0

    .line 144
    :cond_0
    invoke-virtual {v7, v2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 145
    .line 146
    .line 147
    move-result-object v1
    :try_end_0
    .catch Ljava/text/ParseException; {:try_start_0 .. :try_end_0} :catch_0

    .line 148
    goto :goto_1

    .line 149
    :goto_0
    invoke-virtual {v2}, Ljava/lang/Throwable;->printStackTrace()V

    .line 150
    .line 151
    .line 152
    :goto_1
    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 153
    .line 154
    .line 155
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 156
    .line 157
    .line 158
    move-result-object v1

    .line 159
    invoke-virtual {v3, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 160
    .line 161
    .line 162
    iget-object v1, p1, La4/i$a;->f:Landroid/widget/TextView;

    .line 163
    .line 164
    invoke-interface {v0, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 165
    .line 166
    .line 167
    move-result-object v2

    .line 168
    check-cast v2, Lcom/livecricket/matchupdate/fastcricketscore/Models/DON_ResultDatum;

    .line 169
    .line 170
    invoke-virtual {v2}, Lcom/livecricket/matchupdate/fastcricketscore/Models/DON_ResultDatum;->getTournamentName()Ljava/lang/String;

    .line 171
    .line 172
    .line 173
    move-result-object v2

    .line 174
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 175
    .line 176
    .line 177
    iget-object v1, p1, La4/i$a;->c:Landroid/widget/TextView;

    .line 178
    .line 179
    invoke-interface {v0, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 180
    .line 181
    .line 182
    move-result-object v2

    .line 183
    check-cast v2, Lcom/livecricket/matchupdate/fastcricketscore/Models/DON_ResultDatum;

    .line 184
    .line 185
    invoke-virtual {v2}, Lcom/livecricket/matchupdate/fastcricketscore/Models/DON_ResultDatum;->getTeam1data()Ljava/util/List;

    .line 186
    .line 187
    .line 188
    move-result-object v2

    .line 189
    invoke-interface {v2, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 190
    .line 191
    .line 192
    move-result-object v2

    .line 193
    check-cast v2, Lcom/livecricket/matchupdate/fastcricketscore/Models/DON_Team1datum;

    .line 194
    .line 195
    invoke-virtual {v2}, Lcom/livecricket/matchupdate/fastcricketscore/Models/DON_Team1datum;->getTeamName()Ljava/lang/String;

    .line 196
    .line 197
    .line 198
    move-result-object v2

    .line 199
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 200
    .line 201
    .line 202
    iget-object v1, p1, La4/i$a;->d:Landroid/widget/TextView;

    .line 203
    .line 204
    invoke-interface {v0, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 205
    .line 206
    .line 207
    move-result-object v0

    .line 208
    check-cast v0, Lcom/livecricket/matchupdate/fastcricketscore/Models/DON_ResultDatum;

    .line 209
    .line 210
    invoke-virtual {v0}, Lcom/livecricket/matchupdate/fastcricketscore/Models/DON_ResultDatum;->getTeam2data()Ljava/util/List;

    .line 211
    .line 212
    .line 213
    move-result-object v0

    .line 214
    invoke-interface {v0, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 215
    .line 216
    .line 217
    move-result-object v0

    .line 218
    check-cast v0, Lcom/livecricket/matchupdate/fastcricketscore/Models/DON_Team2datum;

    .line 219
    .line 220
    invoke-virtual {v0}, Lcom/livecricket/matchupdate/fastcricketscore/Models/DON_Team2datum;->getTeamName()Ljava/lang/String;

    .line 221
    .line 222
    .line 223
    move-result-object v0

    .line 224
    invoke-virtual {v1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 225
    .line 226
    .line 227
    iget-object p1, p1, Landroidx/recyclerview/widget/RecyclerView$ViewHolder;->itemView:Landroid/view/View;

    .line 228
    .line 229
    new-instance v0, La4/h;

    .line 230
    .line 231
    invoke-direct {v0, p0, p2}, La4/h;-><init>(La4/i;I)V

    .line 232
    .line 233
    .line 234
    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 235
    .line 236
    .line 237
    return-void
.end method

.method public final onCreateViewHolder(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$ViewHolder;
    .locals 3

    .line 1
    new-instance p2, La4/i$a;

    .line 2
    .line 3
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {v0}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    sget v1, Lcom/livecricket/matchupdate/fastcricketscore/R$layout;->don_prediction_item:I

    .line 12
    .line 13
    const/4 v2, 0x0

    .line 14
    invoke-virtual {v0, v1, p1, v2}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    invoke-direct {p2, p0, p1}, La4/i$a;-><init>(La4/i;Landroid/view/View;)V

    .line 19
    .line 20
    .line 21
    return-object p2
.end method
