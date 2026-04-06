.class public final synthetic Lj2/a;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Landroid/widget/CompoundButton$OnCheckedChangeListener;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Landroid/view/KeyEvent$Callback;


# direct methods
.method public synthetic constructor <init>(Landroid/view/KeyEvent$Callback;I)V
    .locals 0

    .line 1
    iput p2, p0, Lj2/a;->a:I

    .line 2
    .line 3
    iput-object p1, p0, Lj2/a;->b:Landroid/view/KeyEvent$Callback;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onCheckedChanged(Landroid/widget/CompoundButton;Z)V
    .locals 3

    .line 1
    iget v0, p0, Lj2/a;->a:I

    .line 2
    .line 3
    iget-object v1, p0, Lj2/a;->b:Landroid/view/KeyEvent$Callback;

    .line 4
    .line 5
    packed-switch v0, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    check-cast v1, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/Privacy_Policy_Activity;

    .line 9
    .line 10
    sget p1, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/Privacy_Policy_Activity;->u:I

    .line 11
    .line 12
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 13
    .line 14
    .line 15
    if-eqz p2, :cond_0

    .line 16
    .line 17
    sget p1, Lcom/livecricket/matchupdate/fastcricketscore/R$color;->checkbox_filter_tint:I

    .line 18
    .line 19
    invoke-static {v1, p1}, Landroidx/core/content/ContextCompat;->getColorStateList(Landroid/content/Context;I)Landroid/content/res/ColorStateList;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    iget-object p2, v1, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/Privacy_Policy_Activity;->r:Landroid/widget/CheckBox;

    .line 24
    .line 25
    invoke-static {p2, p1}, Landroidx/core/widget/CompoundButtonCompat;->setButtonTintList(Landroid/widget/CompoundButton;Landroid/content/res/ColorStateList;)V

    .line 26
    .line 27
    .line 28
    iget-object p1, v1, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/Privacy_Policy_Activity;->l:Landroid/widget/TextView;

    .line 29
    .line 30
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 31
    .line 32
    .line 33
    move-result-object p2

    .line 34
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$color;->white:I

    .line 35
    .line 36
    invoke-virtual {p2, v0}, Landroid/content/res/Resources;->getColor(I)I

    .line 37
    .line 38
    .line 39
    move-result p2

    .line 40
    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setTextColor(I)V

    .line 41
    .line 42
    .line 43
    iget-object p1, v1, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/Privacy_Policy_Activity;->r:Landroid/widget/CheckBox;

    .line 44
    .line 45
    const/4 p2, 0x0

    .line 46
    invoke-virtual {p1, p2}, Landroid/view/View;->setClickable(Z)V

    .line 47
    .line 48
    .line 49
    iget-object p1, v1, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/Privacy_Policy_Activity;->r:Landroid/widget/CheckBox;

    .line 50
    .line 51
    invoke-virtual {p1, p2}, Landroid/view/View;->setEnabled(Z)V

    .line 52
    .line 53
    .line 54
    iget-object p1, v1, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/Privacy_Policy_Activity;->r:Landroid/widget/CheckBox;

    .line 55
    .line 56
    invoke-virtual {p1, p2}, Landroid/view/View;->setFocusable(Z)V

    .line 57
    .line 58
    .line 59
    iget-object p1, v1, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/Privacy_Policy_Activity;->k:Landroid/widget/TextView;

    .line 60
    .line 61
    sget p2, Lcom/livecricket/matchupdate/fastcricketscore/R$drawable;->ic_ad_bg_btn_pressed:I

    .line 62
    .line 63
    invoke-virtual {p1, p2}, Landroid/view/View;->setBackgroundResource(I)V

    .line 64
    .line 65
    .line 66
    iget-object p1, v1, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/Privacy_Policy_Activity;->k:Landroid/widget/TextView;

    .line 67
    .line 68
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 69
    .line 70
    .line 71
    move-result-object p2

    .line 72
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$color;->app_color:I

    .line 73
    .line 74
    invoke-virtual {p2, v0}, Landroid/content/res/Resources;->getColor(I)I

    .line 75
    .line 76
    .line 77
    move-result p2

    .line 78
    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setTextColor(I)V

    .line 79
    .line 80
    .line 81
    goto :goto_0

    .line 82
    :cond_0
    sget p1, Lcom/livecricket/matchupdate/fastcricketscore/R$color;->checkbox_filter_tint:I

    .line 83
    .line 84
    invoke-static {v1, p1}, Landroidx/core/content/ContextCompat;->getColorStateList(Landroid/content/Context;I)Landroid/content/res/ColorStateList;

    .line 85
    .line 86
    .line 87
    move-result-object p1

    .line 88
    iget-object p2, v1, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/Privacy_Policy_Activity;->r:Landroid/widget/CheckBox;

    .line 89
    .line 90
    invoke-static {p2, p1}, Landroidx/core/widget/CompoundButtonCompat;->setButtonTintList(Landroid/widget/CompoundButton;Landroid/content/res/ColorStateList;)V

    .line 91
    .line 92
    .line 93
    iget-object p1, v1, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/Privacy_Policy_Activity;->l:Landroid/widget/TextView;

    .line 94
    .line 95
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 96
    .line 97
    .line 98
    move-result-object p2

    .line 99
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$color;->white:I

    .line 100
    .line 101
    invoke-virtual {p2, v0}, Landroid/content/res/Resources;->getColor(I)I

    .line 102
    .line 103
    .line 104
    move-result p2

    .line 105
    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setTextColor(I)V

    .line 106
    .line 107
    .line 108
    iget-object p1, v1, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/Privacy_Policy_Activity;->r:Landroid/widget/CheckBox;

    .line 109
    .line 110
    const/4 p2, 0x1

    .line 111
    invoke-virtual {p1, p2}, Landroid/view/View;->setClickable(Z)V

    .line 112
    .line 113
    .line 114
    iget-object p1, v1, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/Privacy_Policy_Activity;->r:Landroid/widget/CheckBox;

    .line 115
    .line 116
    invoke-virtual {p1, p2}, Landroid/view/View;->setEnabled(Z)V

    .line 117
    .line 118
    .line 119
    iget-object p1, v1, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/Privacy_Policy_Activity;->r:Landroid/widget/CheckBox;

    .line 120
    .line 121
    invoke-virtual {p1, p2}, Landroid/view/View;->setFocusable(Z)V

    .line 122
    .line 123
    .line 124
    iget-object p1, v1, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/Privacy_Policy_Activity;->k:Landroid/widget/TextView;

    .line 125
    .line 126
    sget p2, Lcom/livecricket/matchupdate/fastcricketscore/R$drawable;->ic_ad_bg_btn_normal:I

    .line 127
    .line 128
    invoke-virtual {p1, p2}, Landroid/view/View;->setBackgroundResource(I)V

    .line 129
    .line 130
    .line 131
    iget-object p1, v1, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/Privacy_Policy_Activity;->k:Landroid/widget/TextView;

    .line 132
    .line 133
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 134
    .line 135
    .line 136
    move-result-object p2

    .line 137
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$color;->app_color:I

    .line 138
    .line 139
    invoke-virtual {p2, v0}, Landroid/content/res/Resources;->getColor(I)I

    .line 140
    .line 141
    .line 142
    move-result p2

    .line 143
    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setTextColor(I)V

    .line 144
    .line 145
    .line 146
    :goto_0
    return-void

    .line 147
    :pswitch_0
    check-cast v1, Lcom/google/android/material/chip/Chip;

    .line 148
    .line 149
    iget-object v0, v1, Lcom/google/android/material/chip/Chip;->o:Ls2/j;

    .line 150
    .line 151
    if-eqz v0, :cond_2

    .line 152
    .line 153
    check-cast v0, Lo3/x;

    .line 154
    .line 155
    iget-object v0, v0, Lo3/x;->k:Ljava/lang/Object;

    .line 156
    .line 157
    check-cast v0, Ls2/a;

    .line 158
    .line 159
    if-eqz p2, :cond_1

    .line 160
    .line 161
    invoke-virtual {v0, v1}, Ls2/a;->a(Ls2/k;)Z

    .line 162
    .line 163
    .line 164
    move-result v2

    .line 165
    if-eqz v2, :cond_2

    .line 166
    .line 167
    goto :goto_1

    .line 168
    :cond_1
    iget-boolean v2, v0, Ls2/a;->e:Z

    .line 169
    .line 170
    invoke-virtual {v0, v1, v2}, Ls2/a;->e(Ls2/k;Z)Z

    .line 171
    .line 172
    .line 173
    move-result v2

    .line 174
    if-eqz v2, :cond_2

    .line 175
    .line 176
    :goto_1
    invoke-virtual {v0}, Ls2/a;->d()V

    .line 177
    .line 178
    .line 179
    :cond_2
    iget-object v0, v1, Lcom/google/android/material/chip/Chip;->n:Landroid/widget/CompoundButton$OnCheckedChangeListener;

    .line 180
    .line 181
    if-eqz v0, :cond_3

    .line 182
    .line 183
    invoke-interface {v0, p1, p2}, Landroid/widget/CompoundButton$OnCheckedChangeListener;->onCheckedChanged(Landroid/widget/CompoundButton;Z)V

    .line 184
    .line 185
    .line 186
    :cond_3
    return-void

    .line 187
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
