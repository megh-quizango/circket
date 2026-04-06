.class public final synthetic Ln4/b;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic j:I

.field public final synthetic k:Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/InApp_Purchase_Activity;


# direct methods
.method public synthetic constructor <init>(Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/InApp_Purchase_Activity;I)V
    .locals 0

    .line 1
    iput p2, p0, Ln4/b;->j:I

    .line 2
    .line 3
    iput-object p1, p0, Ln4/b;->k:Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/InApp_Purchase_Activity;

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
    .locals 4

    .line 1
    iget p1, p0, Ln4/b;->j:I

    .line 2
    .line 3
    packed-switch p1, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Ln4/b;->k:Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/InApp_Purchase_Activity;

    .line 7
    .line 8
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/InApp_Purchase_Activity;->m:I

    .line 9
    .line 10
    new-instance v0, Lg0/c;

    .line 11
    .line 12
    invoke-direct {v0, p1}, Lg0/c;-><init>(Landroid/content/Context;)V

    .line 13
    .line 14
    .line 15
    iput-object p1, v0, Lg0/c;->c:Lg0/m;

    .line 16
    .line 17
    new-instance v1, Lb4/c;

    .line 18
    .line 19
    const/4 v2, 0x7

    .line 20
    invoke-direct {v1, v2}, Lb4/c;-><init>(I)V

    .line 21
    .line 22
    .line 23
    iput-object v1, v0, Lg0/c;->a:Lb4/c;

    .line 24
    .line 25
    iget-object v1, v0, Lg0/c;->c:Lg0/m;

    .line 26
    .line 27
    if-eqz v1, :cond_4

    .line 28
    .line 29
    iget-object v1, v0, Lg0/c;->a:Lb4/c;

    .line 30
    .line 31
    if-eqz v1, :cond_3

    .line 32
    .line 33
    iget-object v1, v0, Lg0/c;->a:Lb4/c;

    .line 34
    .line 35
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 36
    .line 37
    .line 38
    iget-object v1, v0, Lg0/c;->c:Lg0/m;

    .line 39
    .line 40
    if-eqz v1, :cond_1

    .line 41
    .line 42
    iget-object v1, v0, Lg0/c;->a:Lb4/c;

    .line 43
    .line 44
    iget-object v2, v0, Lg0/c;->c:Lg0/m;

    .line 45
    .line 46
    invoke-virtual {v0}, Lg0/c;->a()Z

    .line 47
    .line 48
    .line 49
    move-result v3

    .line 50
    if-eqz v3, :cond_0

    .line 51
    .line 52
    new-instance v3, Lg0/p0;

    .line 53
    .line 54
    invoke-direct {v3, v1, p1, v2, v0}, Lg0/p0;-><init>(Lb4/c;Landroid/content/Context;Lg0/m;Lg0/c;)V

    .line 55
    .line 56
    .line 57
    goto :goto_0

    .line 58
    :cond_0
    new-instance v3, Lg0/e;

    .line 59
    .line 60
    invoke-direct {v3, v1, p1, v2, v0}, Lg0/e;-><init>(Lb4/c;Landroid/content/Context;Lg0/m;Lg0/c;)V

    .line 61
    .line 62
    .line 63
    goto :goto_0

    .line 64
    :cond_1
    iget-object v1, v0, Lg0/c;->a:Lb4/c;

    .line 65
    .line 66
    invoke-virtual {v0}, Lg0/c;->a()Z

    .line 67
    .line 68
    .line 69
    move-result v2

    .line 70
    if-eqz v2, :cond_2

    .line 71
    .line 72
    new-instance v3, Lg0/p0;

    .line 73
    .line 74
    invoke-direct {v3, v1, p1, v0}, Lg0/p0;-><init>(Lb4/c;Landroid/content/Context;Lg0/c;)V

    .line 75
    .line 76
    .line 77
    goto :goto_0

    .line 78
    :cond_2
    new-instance v3, Lg0/e;

    .line 79
    .line 80
    invoke-direct {v3, v1, p1, v0}, Lg0/e;-><init>(Lb4/c;Landroid/content/Context;Lg0/c;)V

    .line 81
    .line 82
    .line 83
    :goto_0
    iput-object v3, p1, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/InApp_Purchase_Activity;->j:Lg0/e;

    .line 84
    .line 85
    new-instance v0, La4/g;

    .line 86
    .line 87
    const/16 v1, 0x14

    .line 88
    .line 89
    invoke-direct {v0, p1, v1}, La4/g;-><init>(Ljava/lang/Object;I)V

    .line 90
    .line 91
    .line 92
    invoke-virtual {v3, v0}, Lg0/e;->d(La4/g;)V

    .line 93
    .line 94
    .line 95
    return-void

    .line 96
    :cond_3
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 97
    .line 98
    const-string v0, "Pending purchases for one-time products must be supported."

    .line 99
    .line 100
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 101
    .line 102
    .line 103
    throw p1

    .line 104
    :cond_4
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 105
    .line 106
    const-string v0, "Please provide a valid listener for purchases updates."

    .line 107
    .line 108
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 109
    .line 110
    .line 111
    throw p1

    .line 112
    :pswitch_0
    iget-object p1, p0, Ln4/b;->k:Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/InApp_Purchase_Activity;

    .line 113
    .line 114
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/InApp_Purchase_Activity;->m:I

    .line 115
    .line 116
    invoke-virtual {p1}, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/InApp_Purchase_Activity;->r()V

    .line 117
    .line 118
    .line 119
    return-void

    .line 120
    nop

    .line 121
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
