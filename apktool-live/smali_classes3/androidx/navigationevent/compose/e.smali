.class public final synthetic Landroidx/navigationevent/compose/e;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Ls9/e;


# instance fields
.field public final synthetic j:Landroidx/navigationevent/compose/NavigationEventState;

.field public final synthetic k:Z

.field public final synthetic l:Ls9/a;

.field public final synthetic m:Ls9/a;

.field public final synthetic n:Z

.field public final synthetic o:Ls9/a;

.field public final synthetic p:Ls9/a;

.field public final synthetic q:I

.field public final synthetic r:I


# direct methods
.method public synthetic constructor <init>(Landroidx/navigationevent/compose/NavigationEventState;ZLs9/a;Ls9/a;ZLs9/a;Ls9/a;II)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Landroidx/navigationevent/compose/e;->j:Landroidx/navigationevent/compose/NavigationEventState;

    .line 5
    .line 6
    iput-boolean p2, p0, Landroidx/navigationevent/compose/e;->k:Z

    .line 7
    .line 8
    iput-object p3, p0, Landroidx/navigationevent/compose/e;->l:Ls9/a;

    .line 9
    .line 10
    iput-object p4, p0, Landroidx/navigationevent/compose/e;->m:Ls9/a;

    .line 11
    .line 12
    iput-boolean p5, p0, Landroidx/navigationevent/compose/e;->n:Z

    .line 13
    .line 14
    iput-object p6, p0, Landroidx/navigationevent/compose/e;->o:Ls9/a;

    .line 15
    .line 16
    iput-object p7, p0, Landroidx/navigationevent/compose/e;->p:Ls9/a;

    .line 17
    .line 18
    iput p8, p0, Landroidx/navigationevent/compose/e;->q:I

    .line 19
    .line 20
    iput p9, p0, Landroidx/navigationevent/compose/e;->r:I

    .line 21
    .line 22
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    .line 1
    move-object v9, p1

    .line 2
    check-cast v9, Landroidx/compose/runtime/Composer;

    .line 3
    .line 4
    check-cast p2, Ljava/lang/Integer;

    .line 5
    .line 6
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 7
    .line 8
    .line 9
    move-result v10

    .line 10
    iget-object v0, p0, Landroidx/navigationevent/compose/e;->j:Landroidx/navigationevent/compose/NavigationEventState;

    .line 11
    .line 12
    iget-boolean v1, p0, Landroidx/navigationevent/compose/e;->k:Z

    .line 13
    .line 14
    iget-object v2, p0, Landroidx/navigationevent/compose/e;->l:Ls9/a;

    .line 15
    .line 16
    iget-object v3, p0, Landroidx/navigationevent/compose/e;->m:Ls9/a;

    .line 17
    .line 18
    iget-boolean v4, p0, Landroidx/navigationevent/compose/e;->n:Z

    .line 19
    .line 20
    iget-object v5, p0, Landroidx/navigationevent/compose/e;->o:Ls9/a;

    .line 21
    .line 22
    iget-object v6, p0, Landroidx/navigationevent/compose/e;->p:Ls9/a;

    .line 23
    .line 24
    iget v7, p0, Landroidx/navigationevent/compose/e;->q:I

    .line 25
    .line 26
    iget v8, p0, Landroidx/navigationevent/compose/e;->r:I

    .line 27
    .line 28
    invoke-static/range {v0 .. v10}, Landroidx/navigationevent/compose/NavigationEventHandlerKt;->p(Landroidx/navigationevent/compose/NavigationEventState;ZLs9/a;Ls9/a;ZLs9/a;Ls9/a;IILandroidx/compose/runtime/Composer;I)Ld9/r0;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    return-object p1
.end method
