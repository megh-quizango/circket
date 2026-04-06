.class public final synthetic Lr/t;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Lr/u;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lr/w;


# direct methods
.method public synthetic constructor <init>(Lr/w;I)V
    .locals 0

    .line 1
    iput p2, p0, Lr/t;->a:I

    .line 2
    .line 3
    iput-object p1, p0, Lr/t;->b:Lr/w;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget v0, p0, Lr/t;->a:I

    .line 2
    .line 3
    iget-object v1, p0, Lr/t;->b:Lr/w;

    .line 4
    .line 5
    packed-switch v0, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    sget-boolean v0, Lr/w;->d0:Z

    .line 9
    .line 10
    invoke-virtual {v1}, Lr/w;->l()V

    .line 11
    .line 12
    .line 13
    return-void

    .line 14
    :pswitch_0
    sget-boolean v0, Lr/w;->d0:Z

    .line 15
    .line 16
    invoke-virtual {v1}, Lr/w;->n()V

    .line 17
    .line 18
    .line 19
    return-void

    .line 20
    nop

    .line 21
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
