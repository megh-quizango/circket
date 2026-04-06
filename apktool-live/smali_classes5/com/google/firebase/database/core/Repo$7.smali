.class Lcom/google/firebase/database/core/Repo$7;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/google/firebase/database/core/Repo;->callOnComplete(Lcom/google/firebase/database/DatabaseReference$CompletionListener;Lcom/google/firebase/database/DatabaseError;Lcom/google/firebase/database/core/Path;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/google/firebase/database/core/Repo;

.field final synthetic val$error:Lcom/google/firebase/database/DatabaseError;

.field final synthetic val$onComplete:Lcom/google/firebase/database/DatabaseReference$CompletionListener;

.field final synthetic val$ref:Lcom/google/firebase/database/DatabaseReference;


# direct methods
.method public constructor <init>(Lcom/google/firebase/database/core/Repo;Lcom/google/firebase/database/DatabaseReference$CompletionListener;Lcom/google/firebase/database/DatabaseError;Lcom/google/firebase/database/DatabaseReference;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/google/firebase/database/core/Repo$7;->this$0:Lcom/google/firebase/database/core/Repo;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/google/firebase/database/core/Repo$7;->val$onComplete:Lcom/google/firebase/database/DatabaseReference$CompletionListener;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/google/firebase/database/core/Repo$7;->val$error:Lcom/google/firebase/database/DatabaseError;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/google/firebase/database/core/Repo$7;->val$ref:Lcom/google/firebase/database/DatabaseReference;

    .line 8
    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public run()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/google/firebase/database/core/Repo$7;->val$onComplete:Lcom/google/firebase/database/DatabaseReference$CompletionListener;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/google/firebase/database/core/Repo$7;->val$error:Lcom/google/firebase/database/DatabaseError;

    .line 4
    .line 5
    iget-object v2, p0, Lcom/google/firebase/database/core/Repo$7;->val$ref:Lcom/google/firebase/database/DatabaseReference;

    .line 6
    .line 7
    invoke-interface {v0, v1, v2}, Lcom/google/firebase/database/DatabaseReference$CompletionListener;->onComplete(Lcom/google/firebase/database/DatabaseError;Lcom/google/firebase/database/DatabaseReference;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
