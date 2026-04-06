.class public final synthetic Landroidx/compose/ui/text/d;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Ls9/a;


# instance fields
.field public final synthetic j:I

.field public final synthetic k:Landroidx/compose/ui/text/MultiParagraphIntrinsics;


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/ui/text/MultiParagraphIntrinsics;I)V
    .locals 0

    .line 1
    iput p2, p0, Landroidx/compose/ui/text/d;->j:I

    .line 2
    .line 3
    iput-object p1, p0, Landroidx/compose/ui/text/d;->k:Landroidx/compose/ui/text/MultiParagraphIntrinsics;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    iget v0, p0, Landroidx/compose/ui/text/d;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Landroidx/compose/ui/text/d;->k:Landroidx/compose/ui/text/MultiParagraphIntrinsics;

    .line 7
    .line 8
    invoke-static {v0}, Landroidx/compose/ui/text/MultiParagraphIntrinsics;->a(Landroidx/compose/ui/text/MultiParagraphIntrinsics;)F

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    :goto_0
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    return-object v0

    .line 17
    :pswitch_0
    iget-object v0, p0, Landroidx/compose/ui/text/d;->k:Landroidx/compose/ui/text/MultiParagraphIntrinsics;

    .line 18
    .line 19
    invoke-static {v0}, Landroidx/compose/ui/text/MultiParagraphIntrinsics;->b(Landroidx/compose/ui/text/MultiParagraphIntrinsics;)F

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    goto :goto_0

    .line 24
    nop

    .line 25
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
