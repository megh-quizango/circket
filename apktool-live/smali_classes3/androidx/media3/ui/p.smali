.class public final synthetic Landroidx/media3/ui/p;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Landroid/content/DialogInterface$OnClickListener;


# instance fields
.field public final synthetic j:I

.field public final synthetic k:Ljava/lang/Object;

.field public final synthetic l:Landroid/view/KeyEvent$Callback;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;Landroid/view/KeyEvent$Callback;I)V
    .locals 0

    .line 1
    iput p3, p0, Landroidx/media3/ui/p;->j:I

    .line 2
    .line 3
    iput-object p1, p0, Landroidx/media3/ui/p;->k:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p2, p0, Landroidx/media3/ui/p;->l:Landroid/view/KeyEvent$Callback;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/content/DialogInterface;I)V
    .locals 2

    .line 1
    iget v0, p0, Landroidx/media3/ui/p;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Landroidx/media3/ui/p;->k:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Lcom/onesignal/notifications/internal/registration/impl/a;

    .line 9
    .line 10
    iget-object v1, p0, Landroidx/media3/ui/p;->l:Landroid/view/KeyEvent$Callback;

    .line 11
    .line 12
    check-cast v1, Landroid/app/Activity;

    .line 13
    .line 14
    invoke-static {v0, v1, p1, p2}, Lcom/onesignal/notifications/internal/registration/impl/a$b;->d(Lcom/onesignal/notifications/internal/registration/impl/a;Landroid/app/Activity;Landroid/content/DialogInterface;I)V

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :pswitch_0
    iget-object v0, p0, Landroidx/media3/ui/p;->k:Ljava/lang/Object;

    .line 19
    .line 20
    check-cast v0, Landroidx/media3/ui/TrackSelectionDialogBuilder;

    .line 21
    .line 22
    iget-object v1, p0, Landroidx/media3/ui/p;->l:Landroid/view/KeyEvent$Callback;

    .line 23
    .line 24
    check-cast v1, Landroidx/media3/ui/TrackSelectionView;

    .line 25
    .line 26
    invoke-static {v0, v1, p1, p2}, Landroidx/media3/ui/TrackSelectionDialogBuilder;->b(Landroidx/media3/ui/TrackSelectionDialogBuilder;Landroidx/media3/ui/TrackSelectionView;Landroid/content/DialogInterface;I)V

    .line 27
    .line 28
    .line 29
    return-void

    .line 30
    nop

    .line 31
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
