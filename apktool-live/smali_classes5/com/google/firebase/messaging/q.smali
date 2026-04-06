.class public final synthetic Lcom/google/firebase/messaging/q;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Ljava/util/concurrent/Callable;


# instance fields
.field public final synthetic j:Landroid/content/Context;

.field public final synthetic k:Ljava/util/concurrent/ScheduledExecutorService;

.field public final synthetic l:Lcom/google/firebase/messaging/FirebaseMessaging;

.field public final synthetic m:Lcom/google/firebase/messaging/Metadata;

.field public final synthetic n:Lcom/google/firebase/messaging/GmsRpc;


# direct methods
.method public synthetic constructor <init>(Landroid/content/Context;Ljava/util/concurrent/ScheduledExecutorService;Lcom/google/firebase/messaging/FirebaseMessaging;Lcom/google/firebase/messaging/Metadata;Lcom/google/firebase/messaging/GmsRpc;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/google/firebase/messaging/q;->j:Landroid/content/Context;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/google/firebase/messaging/q;->k:Ljava/util/concurrent/ScheduledExecutorService;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/google/firebase/messaging/q;->l:Lcom/google/firebase/messaging/FirebaseMessaging;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/google/firebase/messaging/q;->m:Lcom/google/firebase/messaging/Metadata;

    .line 11
    .line 12
    iput-object p5, p0, Lcom/google/firebase/messaging/q;->n:Lcom/google/firebase/messaging/GmsRpc;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final call()Ljava/lang/Object;
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/google/firebase/messaging/q;->m:Lcom/google/firebase/messaging/Metadata;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/google/firebase/messaging/q;->n:Lcom/google/firebase/messaging/GmsRpc;

    .line 4
    .line 5
    iget-object v2, p0, Lcom/google/firebase/messaging/q;->j:Landroid/content/Context;

    .line 6
    .line 7
    iget-object v3, p0, Lcom/google/firebase/messaging/q;->k:Ljava/util/concurrent/ScheduledExecutorService;

    .line 8
    .line 9
    iget-object v4, p0, Lcom/google/firebase/messaging/q;->l:Lcom/google/firebase/messaging/FirebaseMessaging;

    .line 10
    .line 11
    invoke-static {v2, v3, v4, v0, v1}, Lcom/google/firebase/messaging/TopicsSubscriber;->a(Landroid/content/Context;Ljava/util/concurrent/ScheduledExecutorService;Lcom/google/firebase/messaging/FirebaseMessaging;Lcom/google/firebase/messaging/Metadata;Lcom/google/firebase/messaging/GmsRpc;)Lcom/google/firebase/messaging/TopicsSubscriber;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    return-object v0
.end method
