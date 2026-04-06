.class public final synthetic Lcom/google/firebase/remoteconfig/internal/rollouts/a;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic j:I

.field public final synthetic k:Lcom/google/firebase/remoteconfig/interop/rollouts/RolloutsStateSubscriber;

.field public final synthetic l:Lcom/google/firebase/remoteconfig/interop/rollouts/RolloutsState;


# direct methods
.method public synthetic constructor <init>(Lcom/google/firebase/remoteconfig/interop/rollouts/RolloutsStateSubscriber;Lcom/google/firebase/remoteconfig/interop/rollouts/RolloutsState;I)V
    .locals 0

    .line 1
    iput p3, p0, Lcom/google/firebase/remoteconfig/internal/rollouts/a;->j:I

    .line 2
    .line 3
    iput-object p1, p0, Lcom/google/firebase/remoteconfig/internal/rollouts/a;->k:Lcom/google/firebase/remoteconfig/interop/rollouts/RolloutsStateSubscriber;

    .line 4
    .line 5
    iput-object p2, p0, Lcom/google/firebase/remoteconfig/internal/rollouts/a;->l:Lcom/google/firebase/remoteconfig/interop/rollouts/RolloutsState;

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
    .locals 2

    .line 1
    iget v0, p0, Lcom/google/firebase/remoteconfig/internal/rollouts/a;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/google/firebase/remoteconfig/internal/rollouts/a;->k:Lcom/google/firebase/remoteconfig/interop/rollouts/RolloutsStateSubscriber;

    .line 7
    .line 8
    iget-object v1, p0, Lcom/google/firebase/remoteconfig/internal/rollouts/a;->l:Lcom/google/firebase/remoteconfig/interop/rollouts/RolloutsState;

    .line 9
    .line 10
    invoke-static {v0, v1}, Lcom/google/firebase/remoteconfig/internal/rollouts/RolloutsStateSubscriptionsHandler;->c(Lcom/google/firebase/remoteconfig/interop/rollouts/RolloutsStateSubscriber;Lcom/google/firebase/remoteconfig/interop/rollouts/RolloutsState;)V

    .line 11
    .line 12
    .line 13
    return-void

    .line 14
    :pswitch_0
    iget-object v0, p0, Lcom/google/firebase/remoteconfig/internal/rollouts/a;->k:Lcom/google/firebase/remoteconfig/interop/rollouts/RolloutsStateSubscriber;

    .line 15
    .line 16
    iget-object v1, p0, Lcom/google/firebase/remoteconfig/internal/rollouts/a;->l:Lcom/google/firebase/remoteconfig/interop/rollouts/RolloutsState;

    .line 17
    .line 18
    invoke-static {v0, v1}, Lcom/google/firebase/remoteconfig/internal/rollouts/RolloutsStateSubscriptionsHandler;->b(Lcom/google/firebase/remoteconfig/interop/rollouts/RolloutsStateSubscriber;Lcom/google/firebase/remoteconfig/interop/rollouts/RolloutsState;)V

    .line 19
    .line 20
    .line 21
    return-void

    .line 22
    nop

    .line 23
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
