.class public final synthetic Lb4/j;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic j:I

.field public final synthetic k:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, Lb4/j;->j:I

    .line 2
    .line 3
    iput-object p1, p0, Lb4/j;->k:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 3

    .line 1
    iget p1, p0, Lb4/j;->j:I

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    iget-object v1, p0, Lb4/j;->k:Ljava/lang/Object;

    .line 5
    .line 6
    packed-switch p1, :pswitch_data_0

    .line 7
    .line 8
    .line 9
    check-cast v1, Lcom/livecricket/matchupdate/fastcricketscore/Activity/WebLiveStreamingActivity;

    .line 10
    .line 11
    sget p1, Lcom/livecricket/matchupdate/fastcricketscore/Activity/WebLiveStreamingActivity;->B:I

    .line 12
    .line 13
    invoke-virtual {v1}, Lcom/livecricket/matchupdate/fastcricketscore/Activity/WebLiveStreamingActivity;->onBackPressed()V

    .line 14
    .line 15
    .line 16
    return-void

    .line 17
    :pswitch_0
    check-cast v1, Lcom/livecricket/matchupdate/fastcricketscore/Activity/TournamentListActivity;

    .line 18
    .line 19
    sget p1, Lcom/livecricket/matchupdate/fastcricketscore/Activity/TournamentListActivity;->t:I

    .line 20
    .line 21
    invoke-virtual {v1}, Lcom/livecricket/matchupdate/fastcricketscore/Activity/TournamentListActivity;->onBackPressed()V

    .line 22
    .line 23
    .line 24
    return-void

    .line 25
    :pswitch_1
    check-cast v1, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/Privacy_Policy_Activity;

    .line 26
    .line 27
    iget-object p1, v1, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/Privacy_Policy_Activity;->r:Landroid/widget/CheckBox;

    .line 28
    .line 29
    invoke-virtual {p1}, Landroid/widget/CompoundButton;->isChecked()Z

    .line 30
    .line 31
    .line 32
    move-result p1

    .line 33
    if-eqz p1, :cond_0

    .line 34
    .line 35
    sget-object p1, Lcom/personal/sdk/AdConstValue;->isCheckPrivacy:Ljava/lang/String;

    .line 36
    .line 37
    const/4 v0, 0x1

    .line 38
    invoke-static {p1, v0}, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/X_Utils/AppSharedPref;->putBoolean(Ljava/lang/String;Z)V

    .line 39
    .line 40
    .line 41
    new-instance p1, La4/g;

    .line 42
    .line 43
    const/16 v0, 0x19

    .line 44
    .line 45
    invoke-direct {p1, v1, v0}, La4/g;-><init>(Ljava/lang/Object;I)V

    .line 46
    .line 47
    .line 48
    const/4 v0, 0x0

    .line 49
    invoke-static {v1, p1, v0}, Lp4/j;->a(Landroid/app/Activity;Lp4/i;Z)V

    .line 50
    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_0
    sget p1, Lcom/personal/sdk/R$anim;->ad_shake:I

    .line 54
    .line 55
    invoke-static {v1, p1}, Landroid/view/animation/AnimationUtils;->loadAnimation(Landroid/content/Context;I)Landroid/view/animation/Animation;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    iget-object v0, v1, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/Privacy_Policy_Activity;->s:Landroid/widget/LinearLayout;

    .line 60
    .line 61
    invoke-virtual {v0, p1}, Landroid/view/View;->startAnimation(Landroid/view/animation/Animation;)V

    .line 62
    .line 63
    .line 64
    :goto_0
    return-void

    .line 65
    :pswitch_2
    check-cast v1, Lg3/x;

    .line 66
    .line 67
    iget-object p1, v1, Lg3/x;->f:Landroid/widget/EditText;

    .line 68
    .line 69
    if-nez p1, :cond_1

    .line 70
    .line 71
    goto :goto_2

    .line 72
    :cond_1
    invoke-virtual {p1}, Landroid/widget/TextView;->getSelectionEnd()I

    .line 73
    .line 74
    .line 75
    move-result p1

    .line 76
    iget-object v2, v1, Lg3/x;->f:Landroid/widget/EditText;

    .line 77
    .line 78
    if-eqz v2, :cond_2

    .line 79
    .line 80
    invoke-virtual {v2}, Landroid/widget/TextView;->getTransformationMethod()Landroid/text/method/TransformationMethod;

    .line 81
    .line 82
    .line 83
    move-result-object v2

    .line 84
    instance-of v2, v2, Landroid/text/method/PasswordTransformationMethod;

    .line 85
    .line 86
    if-eqz v2, :cond_2

    .line 87
    .line 88
    iget-object v2, v1, Lg3/x;->f:Landroid/widget/EditText;

    .line 89
    .line 90
    invoke-virtual {v2, v0}, Landroid/widget/TextView;->setTransformationMethod(Landroid/text/method/TransformationMethod;)V

    .line 91
    .line 92
    .line 93
    goto :goto_1

    .line 94
    :cond_2
    iget-object v0, v1, Lg3/x;->f:Landroid/widget/EditText;

    .line 95
    .line 96
    invoke-static {}, Landroid/text/method/PasswordTransformationMethod;->getInstance()Landroid/text/method/PasswordTransformationMethod;

    .line 97
    .line 98
    .line 99
    move-result-object v2

    .line 100
    invoke-virtual {v0, v2}, Landroid/widget/TextView;->setTransformationMethod(Landroid/text/method/TransformationMethod;)V

    .line 101
    .line 102
    .line 103
    :goto_1
    if-ltz p1, :cond_3

    .line 104
    .line 105
    iget-object v0, v1, Lg3/x;->f:Landroid/widget/EditText;

    .line 106
    .line 107
    invoke-virtual {v0, p1}, Landroid/widget/EditText;->setSelection(I)V

    .line 108
    .line 109
    .line 110
    :cond_3
    invoke-virtual {v1}, Lg3/q;->p()V

    .line 111
    .line 112
    .line 113
    :goto_2
    return-void

    .line 114
    :pswitch_3
    check-cast v1, Lg3/l;

    .line 115
    .line 116
    invoke-virtual {v1}, Lg3/l;->t()V

    .line 117
    .line 118
    .line 119
    return-void

    .line 120
    :pswitch_4
    check-cast v1, Lg3/d;

    .line 121
    .line 122
    iget-object p1, v1, Lg3/d;->i:Landroid/widget/EditText;

    .line 123
    .line 124
    if-nez p1, :cond_4

    .line 125
    .line 126
    goto :goto_3

    .line 127
    :cond_4
    invoke-virtual {p1}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    .line 128
    .line 129
    .line 130
    move-result-object p1

    .line 131
    if-eqz p1, :cond_5

    .line 132
    .line 133
    invoke-interface {p1}, Landroid/text/Editable;->clear()V

    .line 134
    .line 135
    .line 136
    :cond_5
    invoke-virtual {v1}, Lg3/q;->p()V

    .line 137
    .line 138
    .line 139
    :goto_3
    return-void

    .line 140
    :pswitch_5
    check-cast v1, Lcom/google/android/material/datepicker/MaterialDatePicker;

    .line 141
    .line 142
    invoke-virtual {v1}, Lcom/google/android/material/datepicker/MaterialDatePicker;->b()V

    .line 143
    .line 144
    .line 145
    throw v0

    .line 146
    :pswitch_6
    check-cast v1, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/SquadsActivity;

    .line 147
    .line 148
    sget p1, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/SquadsActivity;->v:I

    .line 149
    .line 150
    invoke-virtual {v1}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/SquadsActivity;->onBackPressed()V

    .line 151
    .line 152
    .line 153
    return-void

    .line 154
    nop

    .line 155
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
