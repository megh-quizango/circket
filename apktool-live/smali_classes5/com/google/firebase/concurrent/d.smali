.class public final synthetic Lcom/google/firebase/concurrent/d;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic j:I

.field public final synthetic k:Lcom/google/firebase/concurrent/DelegatingScheduledExecutorService;

.field public final synthetic l:Ljava/lang/Runnable;

.field public final synthetic m:Lcom/google/firebase/concurrent/DelegatingScheduledFuture$Completer;


# direct methods
.method public synthetic constructor <init>(Lcom/google/firebase/concurrent/DelegatingScheduledExecutorService;Ljava/lang/Runnable;Lcom/google/firebase/concurrent/DelegatingScheduledFuture$Completer;I)V
    .locals 0

    .line 1
    iput p4, p0, Lcom/google/firebase/concurrent/d;->j:I

    .line 2
    .line 3
    iput-object p1, p0, Lcom/google/firebase/concurrent/d;->k:Lcom/google/firebase/concurrent/DelegatingScheduledExecutorService;

    .line 4
    .line 5
    iput-object p2, p0, Lcom/google/firebase/concurrent/d;->l:Ljava/lang/Runnable;

    .line 6
    .line 7
    iput-object p3, p0, Lcom/google/firebase/concurrent/d;->m:Lcom/google/firebase/concurrent/DelegatingScheduledFuture$Completer;

    .line 8
    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    .line 1
    iget v0, p0, Lcom/google/firebase/concurrent/d;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/google/firebase/concurrent/d;->l:Ljava/lang/Runnable;

    .line 7
    .line 8
    iget-object v1, p0, Lcom/google/firebase/concurrent/d;->m:Lcom/google/firebase/concurrent/DelegatingScheduledFuture$Completer;

    .line 9
    .line 10
    iget-object v2, p0, Lcom/google/firebase/concurrent/d;->k:Lcom/google/firebase/concurrent/DelegatingScheduledExecutorService;

    .line 11
    .line 12
    invoke-static {v2, v0, v1}, Lcom/google/firebase/concurrent/DelegatingScheduledExecutorService;->i(Lcom/google/firebase/concurrent/DelegatingScheduledExecutorService;Ljava/lang/Runnable;Lcom/google/firebase/concurrent/DelegatingScheduledFuture$Completer;)V

    .line 13
    .line 14
    .line 15
    return-void

    .line 16
    :pswitch_0
    iget-object v0, p0, Lcom/google/firebase/concurrent/d;->l:Ljava/lang/Runnable;

    .line 17
    .line 18
    iget-object v1, p0, Lcom/google/firebase/concurrent/d;->m:Lcom/google/firebase/concurrent/DelegatingScheduledFuture$Completer;

    .line 19
    .line 20
    iget-object v2, p0, Lcom/google/firebase/concurrent/d;->k:Lcom/google/firebase/concurrent/DelegatingScheduledExecutorService;

    .line 21
    .line 22
    invoke-static {v2, v0, v1}, Lcom/google/firebase/concurrent/DelegatingScheduledExecutorService;->f(Lcom/google/firebase/concurrent/DelegatingScheduledExecutorService;Ljava/lang/Runnable;Lcom/google/firebase/concurrent/DelegatingScheduledFuture$Completer;)V

    .line 23
    .line 24
    .line 25
    return-void

    .line 26
    :pswitch_1
    iget-object v0, p0, Lcom/google/firebase/concurrent/d;->l:Ljava/lang/Runnable;

    .line 27
    .line 28
    iget-object v1, p0, Lcom/google/firebase/concurrent/d;->m:Lcom/google/firebase/concurrent/DelegatingScheduledFuture$Completer;

    .line 29
    .line 30
    iget-object v2, p0, Lcom/google/firebase/concurrent/d;->k:Lcom/google/firebase/concurrent/DelegatingScheduledExecutorService;

    .line 31
    .line 32
    invoke-static {v2, v0, v1}, Lcom/google/firebase/concurrent/DelegatingScheduledExecutorService;->k(Lcom/google/firebase/concurrent/DelegatingScheduledExecutorService;Ljava/lang/Runnable;Lcom/google/firebase/concurrent/DelegatingScheduledFuture$Completer;)V

    .line 33
    .line 34
    .line 35
    return-void

    .line 36
    nop

    .line 37
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
