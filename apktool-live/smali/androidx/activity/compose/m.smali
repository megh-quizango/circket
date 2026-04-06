.class public final synthetic Landroidx/activity/compose/m;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Ls9/e;


# instance fields
.field public final synthetic j:I

.field public final synthetic k:Ls9/c;

.field public final synthetic l:I


# direct methods
.method public synthetic constructor <init>(IILs9/c;)V
    .locals 0

    .line 1
    iput p2, p0, Landroidx/activity/compose/m;->j:I

    .line 2
    .line 3
    iput-object p3, p0, Landroidx/activity/compose/m;->k:Ls9/c;

    .line 4
    .line 5
    iput p1, p0, Landroidx/activity/compose/m;->l:I

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    iget v0, p0, Landroidx/activity/compose/m;->j:I

    .line 2
    .line 3
    check-cast p1, Landroidx/compose/runtime/Composer;

    .line 4
    .line 5
    check-cast p2, Ljava/lang/Integer;

    .line 6
    .line 7
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 8
    .line 9
    .line 10
    move-result p2

    .line 11
    packed-switch v0, :pswitch_data_0

    .line 12
    .line 13
    .line 14
    iget-object v0, p0, Landroidx/activity/compose/m;->k:Ls9/c;

    .line 15
    .line 16
    iget v1, p0, Landroidx/activity/compose/m;->l:I

    .line 17
    .line 18
    invoke-static {v0, v1, p1, p2}, Landroidx/activity/compose/ReportDrawnKt;->g(Ls9/c;ILandroidx/compose/runtime/Composer;I)Ld9/r0;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    return-object p1

    .line 23
    :pswitch_0
    iget-object v0, p0, Landroidx/activity/compose/m;->k:Ls9/c;

    .line 24
    .line 25
    iget v1, p0, Landroidx/activity/compose/m;->l:I

    .line 26
    .line 27
    invoke-static {v0, v1, p1, p2}, Landroidx/activity/compose/ReportDrawnKt;->c(Ls9/c;ILandroidx/compose/runtime/Composer;I)Ld9/r0;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    return-object p1

    .line 32
    nop

    .line 33
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
