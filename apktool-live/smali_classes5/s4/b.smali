.class public final Ls4/b;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Landroid/content/DialogInterface$OnClickListener;


# instance fields
.field public final synthetic j:I

.field public final synthetic k:Lcom/nabinbhandari/android/permissions/PermissionsActivity;


# direct methods
.method public synthetic constructor <init>(Lcom/nabinbhandari/android/permissions/PermissionsActivity;I)V
    .locals 0

    .line 1
    iput p2, p0, Ls4/b;->j:I

    .line 2
    .line 3
    iput-object p1, p0, Ls4/b;->k:Lcom/nabinbhandari/android/permissions/PermissionsActivity;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/content/DialogInterface;I)V
    .locals 3

    .line 1
    iget p1, p0, Ls4/b;->j:I

    .line 2
    .line 3
    iget-object v0, p0, Ls4/b;->k:Lcom/nabinbhandari/android/permissions/PermissionsActivity;

    .line 4
    .line 5
    packed-switch p1, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    new-instance p1, Landroid/content/Intent;

    .line 9
    .line 10
    invoke-virtual {v0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object p2

    .line 14
    const/4 v1, 0x0

    .line 15
    const-string v2, "package"

    .line 16
    .line 17
    invoke-static {v2, p2, v1}, Landroid/net/Uri;->fromParts(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri;

    .line 18
    .line 19
    .line 20
    move-result-object p2

    .line 21
    const-string v1, "android.settings.APPLICATION_DETAILS_SETTINGS"

    .line 22
    .line 23
    invoke-direct {p1, v1, p2}, Landroid/content/Intent;-><init>(Ljava/lang/String;Landroid/net/Uri;)V

    .line 24
    .line 25
    .line 26
    const/16 p2, 0x1a53

    .line 27
    .line 28
    invoke-virtual {v0, p1, p2}, Landroid/app/Activity;->startActivityForResult(Landroid/content/Intent;I)V

    .line 29
    .line 30
    .line 31
    return-void

    .line 32
    :pswitch_0
    sget-object p1, Lcom/nabinbhandari/android/permissions/PermissionsActivity;->n:Ls4/a;

    .line 33
    .line 34
    invoke-virtual {v0}, Lcom/nabinbhandari/android/permissions/PermissionsActivity;->a()V

    .line 35
    .line 36
    .line 37
    return-void

    .line 38
    :pswitch_1
    const/4 p1, -0x1

    .line 39
    if-ne p2, p1, :cond_0

    .line 40
    .line 41
    iget-object p1, v0, Lcom/nabinbhandari/android/permissions/PermissionsActivity;->k:Ljava/util/ArrayList;

    .line 42
    .line 43
    invoke-static {p1}, Lcom/nabinbhandari/android/permissions/PermissionsActivity;->b(Ljava/util/ArrayList;)[Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    const/16 p2, 0x1b19

    .line 48
    .line 49
    invoke-virtual {v0, p1, p2}, Landroid/app/Activity;->requestPermissions([Ljava/lang/String;I)V

    .line 50
    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_0
    sget-object p1, Lcom/nabinbhandari/android/permissions/PermissionsActivity;->n:Ls4/a;

    .line 54
    .line 55
    invoke-virtual {v0}, Lcom/nabinbhandari/android/permissions/PermissionsActivity;->a()V

    .line 56
    .line 57
    .line 58
    :goto_0
    return-void

    .line 59
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
