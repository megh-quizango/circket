.class public final synthetic Landroidx/activity/compose/k;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Ls9/e;


# instance fields
.field public final synthetic j:I

.field public final synthetic k:Ld9/h;

.field public final synthetic l:I


# direct methods
.method public synthetic constructor <init>(Ld9/h;II)V
    .locals 0

    .line 1
    iput p3, p0, Landroidx/activity/compose/k;->j:I

    .line 2
    .line 3
    iput-object p1, p0, Landroidx/activity/compose/k;->k:Ld9/h;

    .line 4
    .line 5
    iput p2, p0, Landroidx/activity/compose/k;->l:I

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
    iget v0, p0, Landroidx/activity/compose/k;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Landroidx/activity/compose/k;->k:Ld9/h;

    .line 7
    .line 8
    check-cast v0, Ls9/e;

    .line 9
    .line 10
    check-cast p1, Landroidx/compose/runtime/Composer;

    .line 11
    .line 12
    check-cast p2, Ljava/lang/Integer;

    .line 13
    .line 14
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 15
    .line 16
    .line 17
    move-result p2

    .line 18
    iget v1, p0, Landroidx/activity/compose/k;->l:I

    .line 19
    .line 20
    invoke-static {v0, v1, p1, p2}, Landroidx/compose/runtime/EffectsKt;->a(Ls9/e;ILandroidx/compose/runtime/Composer;I)Ld9/r0;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    return-object p1

    .line 25
    :pswitch_0
    iget-object v0, p0, Landroidx/activity/compose/k;->k:Ld9/h;

    .line 26
    .line 27
    check-cast v0, Ls9/a;

    .line 28
    .line 29
    check-cast p1, Landroidx/compose/runtime/Composer;

    .line 30
    .line 31
    check-cast p2, Ljava/lang/Integer;

    .line 32
    .line 33
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 34
    .line 35
    .line 36
    move-result p2

    .line 37
    iget v1, p0, Landroidx/activity/compose/k;->l:I

    .line 38
    .line 39
    invoke-static {v0, v1, p1, p2}, Landroidx/activity/compose/ReportDrawnKt;->a(Ls9/a;ILandroidx/compose/runtime/Composer;I)Ld9/r0;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    return-object p1

    .line 44
    :pswitch_1
    iget-object v0, p0, Landroidx/activity/compose/k;->k:Ld9/h;

    .line 45
    .line 46
    check-cast v0, Ls9/a;

    .line 47
    .line 48
    check-cast p1, Landroidx/compose/runtime/Composer;

    .line 49
    .line 50
    check-cast p2, Ljava/lang/Integer;

    .line 51
    .line 52
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 53
    .line 54
    .line 55
    move-result p2

    .line 56
    iget v1, p0, Landroidx/activity/compose/k;->l:I

    .line 57
    .line 58
    invoke-static {v0, v1, p1, p2}, Landroidx/activity/compose/ReportDrawnKt;->f(Ls9/a;ILandroidx/compose/runtime/Composer;I)Ld9/r0;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    return-object p1

    .line 63
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
