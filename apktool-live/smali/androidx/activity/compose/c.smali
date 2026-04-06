.class public final synthetic Landroidx/activity/compose/c;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Ls9/a;


# instance fields
.field public final synthetic j:I

.field public final synthetic k:Ljava/lang/Object;

.field public final synthetic l:Ld9/h;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;Ld9/h;I)V
    .locals 0

    .line 1
    iput p3, p0, Landroidx/activity/compose/c;->j:I

    .line 2
    .line 3
    iput-object p1, p0, Landroidx/activity/compose/c;->k:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p2, p0, Landroidx/activity/compose/c;->l:Ld9/h;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 2

    .line 1
    iget v0, p0, Landroidx/activity/compose/c;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Landroidx/activity/compose/c;->k:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Lkotlin/jvm/internal/h0;

    .line 9
    .line 10
    iget-object v1, p0, Landroidx/activity/compose/c;->l:Ld9/h;

    .line 11
    .line 12
    check-cast v1, Ls9/a;

    .line 13
    .line 14
    invoke-static {v0, v1}, Landroidx/activity/compose/ReportDrawnComposition;->b(Lkotlin/jvm/internal/h0;Ls9/a;)Ld9/r0;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    return-object v0

    .line 19
    :pswitch_0
    iget-object v0, p0, Landroidx/activity/compose/c;->k:Ljava/lang/Object;

    .line 20
    .line 21
    check-cast v0, Landroidx/activity/compose/ComposePredictiveBackHandler;

    .line 22
    .line 23
    iget-object v1, p0, Landroidx/activity/compose/c;->l:Ld9/h;

    .line 24
    .line 25
    check-cast v1, Ls9/e;

    .line 26
    .line 27
    invoke-static {v0, v1}, Landroidx/activity/compose/PredictiveBackHandlerKt;->e(Landroidx/activity/compose/ComposePredictiveBackHandler;Ls9/e;)Ld9/r0;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    return-object v0

    .line 32
    :pswitch_1
    iget-object v0, p0, Landroidx/activity/compose/c;->k:Ljava/lang/Object;

    .line 33
    .line 34
    check-cast v0, Landroidx/activity/compose/ComposeBackHandler;

    .line 35
    .line 36
    iget-object v1, p0, Landroidx/activity/compose/c;->l:Ld9/h;

    .line 37
    .line 38
    check-cast v1, Ls9/a;

    .line 39
    .line 40
    invoke-static {v0, v1}, Landroidx/activity/compose/BackHandlerKt;->f(Landroidx/activity/compose/ComposeBackHandler;Ls9/a;)Ld9/r0;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    return-object v0

    .line 45
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
