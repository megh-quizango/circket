.class public final synthetic Ld8/a;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic j:I

.field public final synthetic k:Lcom/tbuonomo/viewpagerdotsindicator/a;


# direct methods
.method public synthetic constructor <init>(Lcom/tbuonomo/viewpagerdotsindicator/a;I)V
    .locals 0

    .line 1
    iput p2, p0, Ld8/a;->j:I

    .line 2
    .line 3
    iput-object p1, p0, Ld8/a;->k:Lcom/tbuonomo/viewpagerdotsindicator/a;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 6

    .line 1
    iget v0, p0, Ld8/a;->j:I

    .line 2
    .line 3
    const-string v1, "this$0"

    .line 4
    .line 5
    iget-object v2, p0, Ld8/a;->k:Lcom/tbuonomo/viewpagerdotsindicator/a;

    .line 6
    .line 7
    packed-switch v0, :pswitch_data_0

    .line 8
    .line 9
    .line 10
    const-string v0, "$baseDotsIndicator"

    .line 11
    .line 12
    invoke-static {v2, v0}, Lkotlin/jvm/internal/s;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {v2}, Lcom/tbuonomo/viewpagerdotsindicator/a;->d()V

    .line 16
    .line 17
    .line 18
    return-void

    .line 19
    :pswitch_0
    sget v0, Lcom/tbuonomo/viewpagerdotsindicator/a;->q:I

    .line 20
    .line 21
    invoke-static {v2, v1}, Lkotlin/jvm/internal/s;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {v2}, Lcom/tbuonomo/viewpagerdotsindicator/a;->d()V

    .line 25
    .line 26
    .line 27
    return-void

    .line 28
    :pswitch_1
    sget v0, Lcom/tbuonomo/viewpagerdotsindicator/a;->q:I

    .line 29
    .line 30
    iget-object v0, v2, Lcom/tbuonomo/viewpagerdotsindicator/a;->j:Ljava/util/ArrayList;

    .line 31
    .line 32
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 33
    .line 34
    .line 35
    move-result v1

    .line 36
    iget-object v3, v2, Lcom/tbuonomo/viewpagerdotsindicator/a;->p:Ld8/b;

    .line 37
    .line 38
    invoke-static {v3}, Lkotlin/jvm/internal/s;->d(Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    invoke-interface {v3}, Ld8/b;->getCount()I

    .line 42
    .line 43
    .line 44
    move-result v3

    .line 45
    const/4 v4, 0x0

    .line 46
    if-ge v1, v3, :cond_0

    .line 47
    .line 48
    iget-object v1, v2, Lcom/tbuonomo/viewpagerdotsindicator/a;->p:Ld8/b;

    .line 49
    .line 50
    invoke-static {v1}, Lkotlin/jvm/internal/s;->d(Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    invoke-interface {v1}, Ld8/b;->getCount()I

    .line 54
    .line 55
    .line 56
    move-result v1

    .line 57
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 58
    .line 59
    .line 60
    move-result v3

    .line 61
    sub-int/2addr v1, v3

    .line 62
    move v3, v4

    .line 63
    :goto_0
    if-ge v3, v1, :cond_1

    .line 64
    .line 65
    invoke-virtual {v2, v3}, Lcom/tbuonomo/viewpagerdotsindicator/a;->a(I)V

    .line 66
    .line 67
    .line 68
    add-int/lit8 v3, v3, 0x1

    .line 69
    .line 70
    goto :goto_0

    .line 71
    :cond_0
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 72
    .line 73
    .line 74
    move-result v1

    .line 75
    iget-object v3, v2, Lcom/tbuonomo/viewpagerdotsindicator/a;->p:Ld8/b;

    .line 76
    .line 77
    invoke-static {v3}, Lkotlin/jvm/internal/s;->d(Ljava/lang/Object;)V

    .line 78
    .line 79
    .line 80
    invoke-interface {v3}, Ld8/b;->getCount()I

    .line 81
    .line 82
    .line 83
    move-result v3

    .line 84
    if-le v1, v3, :cond_1

    .line 85
    .line 86
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 87
    .line 88
    .line 89
    move-result v1

    .line 90
    iget-object v3, v2, Lcom/tbuonomo/viewpagerdotsindicator/a;->p:Ld8/b;

    .line 91
    .line 92
    invoke-static {v3}, Lkotlin/jvm/internal/s;->d(Ljava/lang/Object;)V

    .line 93
    .line 94
    .line 95
    invoke-interface {v3}, Ld8/b;->getCount()I

    .line 96
    .line 97
    .line 98
    move-result v3

    .line 99
    sub-int/2addr v1, v3

    .line 100
    move v3, v4

    .line 101
    :goto_1
    if-ge v3, v1, :cond_1

    .line 102
    .line 103
    invoke-virtual {v2}, Lcom/tbuonomo/viewpagerdotsindicator/a;->f()V

    .line 104
    .line 105
    .line 106
    add-int/lit8 v3, v3, 0x1

    .line 107
    .line 108
    goto :goto_1

    .line 109
    :cond_1
    invoke-virtual {v2}, Lcom/tbuonomo/viewpagerdotsindicator/a;->e()V

    .line 110
    .line 111
    .line 112
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 113
    .line 114
    .line 115
    move-result v1

    .line 116
    :goto_2
    if-ge v4, v1, :cond_2

    .line 117
    .line 118
    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 119
    .line 120
    .line 121
    move-result-object v3

    .line 122
    add-int/lit8 v4, v4, 0x1

    .line 123
    .line 124
    check-cast v3, Landroid/widget/ImageView;

    .line 125
    .line 126
    iget v5, v2, Lcom/tbuonomo/viewpagerdotsindicator/a;->m:F

    .line 127
    .line 128
    float-to-int v5, v5

    .line 129
    invoke-static {v3, v5}, Ld8/g;->a(Landroid/view/View;I)V

    .line 130
    .line 131
    .line 132
    goto :goto_2

    .line 133
    :cond_2
    iget-object v0, v2, Lcom/tbuonomo/viewpagerdotsindicator/a;->p:Ld8/b;

    .line 134
    .line 135
    invoke-static {v0}, Lkotlin/jvm/internal/s;->d(Ljava/lang/Object;)V

    .line 136
    .line 137
    .line 138
    invoke-interface {v0}, Ld8/b;->c()Z

    .line 139
    .line 140
    .line 141
    move-result v0

    .line 142
    if-eqz v0, :cond_3

    .line 143
    .line 144
    iget-object v0, v2, Lcom/tbuonomo/viewpagerdotsindicator/a;->p:Ld8/b;

    .line 145
    .line 146
    invoke-static {v0}, Lkotlin/jvm/internal/s;->d(Ljava/lang/Object;)V

    .line 147
    .line 148
    .line 149
    invoke-interface {v0}, Ld8/b;->d()V

    .line 150
    .line 151
    .line 152
    invoke-virtual {v2}, Lcom/tbuonomo/viewpagerdotsindicator/a;->b()Ld8/f;

    .line 153
    .line 154
    .line 155
    move-result-object v0

    .line 156
    iget-object v1, v2, Lcom/tbuonomo/viewpagerdotsindicator/a;->p:Ld8/b;

    .line 157
    .line 158
    invoke-static {v1}, Lkotlin/jvm/internal/s;->d(Ljava/lang/Object;)V

    .line 159
    .line 160
    .line 161
    invoke-interface {v1, v0}, Ld8/b;->e(Ld8/h;)V

    .line 162
    .line 163
    .line 164
    iget-object v1, v2, Lcom/tbuonomo/viewpagerdotsindicator/a;->p:Ld8/b;

    .line 165
    .line 166
    invoke-static {v1}, Lkotlin/jvm/internal/s;->d(Ljava/lang/Object;)V

    .line 167
    .line 168
    .line 169
    invoke-interface {v1}, Ld8/b;->a()I

    .line 170
    .line 171
    .line 172
    move-result v1

    .line 173
    const/4 v2, 0x0

    .line 174
    invoke-virtual {v0, v2, v1}, Ld8/h;->b(FI)V

    .line 175
    .line 176
    .line 177
    :cond_3
    return-void

    .line 178
    :pswitch_2
    sget v0, Lcom/tbuonomo/viewpagerdotsindicator/a;->q:I

    .line 179
    .line 180
    invoke-static {v2, v1}, Lkotlin/jvm/internal/s;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 181
    .line 182
    .line 183
    invoke-virtual {v2}, Lcom/tbuonomo/viewpagerdotsindicator/a;->d()V

    .line 184
    .line 185
    .line 186
    return-void

    .line 187
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
