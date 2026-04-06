.class public final synthetic Landroidx/navigationevent/compose/f;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Ls9/e;


# instance fields
.field public final synthetic j:I

.field public final synthetic k:Landroidx/navigationevent/compose/NavigationEventState;

.field public final synthetic l:Z

.field public final synthetic m:Ls9/a;

.field public final synthetic n:Ls9/a;

.field public final synthetic o:I

.field public final synthetic p:I


# direct methods
.method public synthetic constructor <init>(Landroidx/navigationevent/compose/NavigationEventState;ZLs9/a;Ls9/a;III)V
    .locals 0

    .line 1
    iput p7, p0, Landroidx/navigationevent/compose/f;->j:I

    .line 2
    .line 3
    iput-object p1, p0, Landroidx/navigationevent/compose/f;->k:Landroidx/navigationevent/compose/NavigationEventState;

    .line 4
    .line 5
    iput-boolean p2, p0, Landroidx/navigationevent/compose/f;->l:Z

    .line 6
    .line 7
    iput-object p3, p0, Landroidx/navigationevent/compose/f;->m:Ls9/a;

    .line 8
    .line 9
    iput-object p4, p0, Landroidx/navigationevent/compose/f;->n:Ls9/a;

    .line 10
    .line 11
    iput p5, p0, Landroidx/navigationevent/compose/f;->o:I

    .line 12
    .line 13
    iput p6, p0, Landroidx/navigationevent/compose/f;->p:I

    .line 14
    .line 15
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 16
    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    .line 1
    iget v0, p0, Landroidx/navigationevent/compose/f;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    move-object v7, p1

    .line 7
    check-cast v7, Landroidx/compose/runtime/Composer;

    .line 8
    .line 9
    check-cast p2, Ljava/lang/Integer;

    .line 10
    .line 11
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 12
    .line 13
    .line 14
    move-result v8

    .line 15
    iget-object v1, p0, Landroidx/navigationevent/compose/f;->k:Landroidx/navigationevent/compose/NavigationEventState;

    .line 16
    .line 17
    iget-boolean v2, p0, Landroidx/navigationevent/compose/f;->l:Z

    .line 18
    .line 19
    iget-object v3, p0, Landroidx/navigationevent/compose/f;->m:Ls9/a;

    .line 20
    .line 21
    iget-object v4, p0, Landroidx/navigationevent/compose/f;->n:Ls9/a;

    .line 22
    .line 23
    iget v5, p0, Landroidx/navigationevent/compose/f;->o:I

    .line 24
    .line 25
    iget v6, p0, Landroidx/navigationevent/compose/f;->p:I

    .line 26
    .line 27
    invoke-static/range {v1 .. v8}, Landroidx/navigationevent/compose/NavigationEventHandlerKt;->g(Landroidx/navigationevent/compose/NavigationEventState;ZLs9/a;Ls9/a;IILandroidx/compose/runtime/Composer;I)Ld9/r0;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    return-object p1

    .line 32
    :pswitch_0
    move-object v6, p1

    .line 33
    check-cast v6, Landroidx/compose/runtime/Composer;

    .line 34
    .line 35
    check-cast p2, Ljava/lang/Integer;

    .line 36
    .line 37
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 38
    .line 39
    .line 40
    move-result v7

    .line 41
    iget-object v0, p0, Landroidx/navigationevent/compose/f;->k:Landroidx/navigationevent/compose/NavigationEventState;

    .line 42
    .line 43
    iget-boolean v1, p0, Landroidx/navigationevent/compose/f;->l:Z

    .line 44
    .line 45
    iget-object v2, p0, Landroidx/navigationevent/compose/f;->m:Ls9/a;

    .line 46
    .line 47
    iget-object v3, p0, Landroidx/navigationevent/compose/f;->n:Ls9/a;

    .line 48
    .line 49
    iget v4, p0, Landroidx/navigationevent/compose/f;->o:I

    .line 50
    .line 51
    iget v5, p0, Landroidx/navigationevent/compose/f;->p:I

    .line 52
    .line 53
    invoke-static/range {v0 .. v7}, Landroidx/navigationevent/compose/NavigationEventHandlerKt;->b(Landroidx/navigationevent/compose/NavigationEventState;ZLs9/a;Ls9/a;IILandroidx/compose/runtime/Composer;I)Ld9/r0;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    return-object p1

    .line 58
    nop

    .line 59
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
