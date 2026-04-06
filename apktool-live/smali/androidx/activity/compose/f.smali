.class public final synthetic Landroidx/activity/compose/f;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Ls9/a;


# instance fields
.field public final synthetic j:I

.field public final synthetic k:Z

.field public final synthetic l:Landroidx/activity/compose/internal/BackHandlerCompat;

.field public final synthetic m:Ld9/h;


# direct methods
.method public synthetic constructor <init>(Landroidx/activity/compose/internal/BackHandlerCompat;ZLd9/h;I)V
    .locals 0

    .line 1
    iput p4, p0, Landroidx/activity/compose/f;->j:I

    .line 2
    .line 3
    iput-object p1, p0, Landroidx/activity/compose/f;->l:Landroidx/activity/compose/internal/BackHandlerCompat;

    .line 4
    .line 5
    iput-boolean p2, p0, Landroidx/activity/compose/f;->k:Z

    .line 6
    .line 7
    iput-object p3, p0, Landroidx/activity/compose/f;->m:Ld9/h;

    .line 8
    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 3

    .line 1
    iget v0, p0, Landroidx/activity/compose/f;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Landroidx/activity/compose/f;->l:Landroidx/activity/compose/internal/BackHandlerCompat;

    .line 7
    .line 8
    check-cast v0, Landroidx/activity/compose/ComposePredictiveBackHandler;

    .line 9
    .line 10
    iget-object v1, p0, Landroidx/activity/compose/f;->m:Ld9/h;

    .line 11
    .line 12
    check-cast v1, Ls9/e;

    .line 13
    .line 14
    iget-boolean v2, p0, Landroidx/activity/compose/f;->k:Z

    .line 15
    .line 16
    invoke-static {v0, v2, v1}, Landroidx/activity/compose/PredictiveBackHandlerKt;->c(Landroidx/activity/compose/ComposePredictiveBackHandler;ZLs9/e;)Ld9/r0;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    return-object v0

    .line 21
    :pswitch_0
    iget-object v0, p0, Landroidx/activity/compose/f;->l:Landroidx/activity/compose/internal/BackHandlerCompat;

    .line 22
    .line 23
    check-cast v0, Landroidx/activity/compose/ComposeBackHandler;

    .line 24
    .line 25
    iget-object v1, p0, Landroidx/activity/compose/f;->m:Ld9/h;

    .line 26
    .line 27
    check-cast v1, Ls9/a;

    .line 28
    .line 29
    iget-boolean v2, p0, Landroidx/activity/compose/f;->k:Z

    .line 30
    .line 31
    invoke-static {v0, v2, v1}, Landroidx/activity/compose/BackHandlerKt;->a(Landroidx/activity/compose/ComposeBackHandler;ZLs9/a;)Ld9/r0;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    return-object v0

    .line 36
    nop

    .line 37
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
