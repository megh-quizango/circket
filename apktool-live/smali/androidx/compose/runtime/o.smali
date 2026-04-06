.class public final synthetic Landroidx/compose/runtime/o;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Ls9/e;


# instance fields
.field public final synthetic j:I

.field public final synthetic k:Ls9/c;


# direct methods
.method public synthetic constructor <init>(Ls9/c;I)V
    .locals 0

    .line 1
    iput p2, p0, Landroidx/compose/runtime/o;->j:I

    .line 2
    .line 3
    iput-object p1, p0, Landroidx/compose/runtime/o;->k:Ls9/c;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    iget v0, p0, Landroidx/compose/runtime/o;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Landroidx/compose/runtime/o;->k:Ls9/c;

    .line 7
    .line 8
    check-cast p2, Ld9/r0;

    .line 9
    .line 10
    invoke-static {v0, p1, p2}, Landroidx/compose/runtime/Updater;->b(Ls9/c;Ljava/lang/Object;Ld9/r0;)Ld9/r0;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    return-object p1

    .line 15
    :pswitch_0
    iget-object v0, p0, Landroidx/compose/runtime/o;->k:Ls9/c;

    .line 16
    .line 17
    check-cast p2, Ld9/r0;

    .line 18
    .line 19
    invoke-static {v0, p1, p2}, Landroidx/compose/runtime/Updater;->a(Ls9/c;Ljava/lang/Object;Ld9/r0;)Ld9/r0;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    return-object p1

    .line 24
    nop

    .line 25
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
