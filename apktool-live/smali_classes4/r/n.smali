.class public final synthetic Lr/n;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Lr/u;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lr/w;

.field public final synthetic c:Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>(Lr/w;Ljava/lang/String;I)V
    .locals 0

    .line 1
    iput p3, p0, Lr/n;->a:I

    .line 2
    .line 3
    iput-object p1, p0, Lr/n;->b:Lr/w;

    .line 4
    .line 5
    iput-object p2, p0, Lr/n;->c:Ljava/lang/String;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    .line 1
    iget v0, p0, Lr/n;->a:I

    .line 2
    .line 3
    iget-object v1, p0, Lr/n;->c:Ljava/lang/String;

    .line 4
    .line 5
    iget-object v2, p0, Lr/n;->b:Lr/w;

    .line 6
    .line 7
    packed-switch v0, :pswitch_data_0

    .line 8
    .line 9
    .line 10
    sget-boolean v0, Lr/w;->d0:Z

    .line 11
    .line 12
    invoke-virtual {v2, v1}, Lr/w;->t(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    return-void

    .line 16
    :pswitch_0
    sget-boolean v0, Lr/w;->d0:Z

    .line 17
    .line 18
    invoke-virtual {v2, v1}, Lr/w;->q(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    return-void

    .line 22
    :pswitch_1
    sget-boolean v0, Lr/w;->d0:Z

    .line 23
    .line 24
    invoke-virtual {v2, v1}, Lr/w;->r(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    return-void

    .line 28
    nop

    .line 29
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
