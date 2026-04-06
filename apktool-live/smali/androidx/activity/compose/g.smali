.class public final synthetic Landroidx/activity/compose/g;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Ls9/e;


# instance fields
.field public final synthetic j:I

.field public final synthetic k:Z

.field public final synthetic l:I

.field public final synthetic m:I

.field public final synthetic n:Ld9/h;


# direct methods
.method public synthetic constructor <init>(ZLd9/h;III)V
    .locals 0

    .line 1
    iput p5, p0, Landroidx/activity/compose/g;->j:I

    .line 2
    .line 3
    iput-boolean p1, p0, Landroidx/activity/compose/g;->k:Z

    .line 4
    .line 5
    iput-object p2, p0, Landroidx/activity/compose/g;->n:Ld9/h;

    .line 6
    .line 7
    iput p3, p0, Landroidx/activity/compose/g;->l:I

    .line 8
    .line 9
    iput p4, p0, Landroidx/activity/compose/g;->m:I

    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    iget v0, p0, Landroidx/activity/compose/g;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Landroidx/activity/compose/g;->n:Ld9/h;

    .line 7
    .line 8
    move-object v2, v0

    .line 9
    check-cast v2, Ls9/e;

    .line 10
    .line 11
    move-object v5, p1

    .line 12
    check-cast v5, Landroidx/compose/runtime/Composer;

    .line 13
    .line 14
    check-cast p2, Ljava/lang/Integer;

    .line 15
    .line 16
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 17
    .line 18
    .line 19
    move-result v6

    .line 20
    iget-boolean v1, p0, Landroidx/activity/compose/g;->k:Z

    .line 21
    .line 22
    iget v3, p0, Landroidx/activity/compose/g;->l:I

    .line 23
    .line 24
    iget v4, p0, Landroidx/activity/compose/g;->m:I

    .line 25
    .line 26
    invoke-static/range {v1 .. v6}, Landroidx/activity/compose/PredictiveBackHandlerKt;->d(ZLs9/e;IILandroidx/compose/runtime/Composer;I)Ld9/r0;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    return-object p1

    .line 31
    :pswitch_0
    iget-object v0, p0, Landroidx/activity/compose/g;->n:Ld9/h;

    .line 32
    .line 33
    move-object v2, v0

    .line 34
    check-cast v2, Ls9/a;

    .line 35
    .line 36
    move-object v5, p1

    .line 37
    check-cast v5, Landroidx/compose/runtime/Composer;

    .line 38
    .line 39
    check-cast p2, Ljava/lang/Integer;

    .line 40
    .line 41
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 42
    .line 43
    .line 44
    move-result v6

    .line 45
    iget-boolean v1, p0, Landroidx/activity/compose/g;->k:Z

    .line 46
    .line 47
    iget v3, p0, Landroidx/activity/compose/g;->l:I

    .line 48
    .line 49
    iget v4, p0, Landroidx/activity/compose/g;->m:I

    .line 50
    .line 51
    invoke-static/range {v1 .. v6}, Landroidx/activity/compose/BackHandlerKt;->c(ZLs9/a;IILandroidx/compose/runtime/Composer;I)Ld9/r0;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    return-object p1

    .line 56
    nop

    .line 57
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
