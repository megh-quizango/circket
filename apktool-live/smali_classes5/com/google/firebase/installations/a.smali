.class public final synthetic Lcom/google/firebase/installations/a;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic j:I

.field public final synthetic k:Lcom/google/firebase/installations/FirebaseInstallations;

.field public final synthetic l:Z


# direct methods
.method public synthetic constructor <init>(Lcom/google/firebase/installations/FirebaseInstallations;ZI)V
    .locals 0

    .line 1
    iput p3, p0, Lcom/google/firebase/installations/a;->j:I

    .line 2
    .line 3
    iput-object p1, p0, Lcom/google/firebase/installations/a;->k:Lcom/google/firebase/installations/FirebaseInstallations;

    .line 4
    .line 5
    iput-boolean p2, p0, Lcom/google/firebase/installations/a;->l:Z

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
    iget v0, p0, Lcom/google/firebase/installations/a;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/google/firebase/installations/a;->k:Lcom/google/firebase/installations/FirebaseInstallations;

    .line 7
    .line 8
    iget-boolean v1, p0, Lcom/google/firebase/installations/a;->l:Z

    .line 9
    .line 10
    invoke-static {v0, v1}, Lcom/google/firebase/installations/FirebaseInstallations;->b(Lcom/google/firebase/installations/FirebaseInstallations;Z)V

    .line 11
    .line 12
    .line 13
    return-void

    .line 14
    :pswitch_0
    iget-object v0, p0, Lcom/google/firebase/installations/a;->k:Lcom/google/firebase/installations/FirebaseInstallations;

    .line 15
    .line 16
    iget-boolean v1, p0, Lcom/google/firebase/installations/a;->l:Z

    .line 17
    .line 18
    invoke-static {v0, v1}, Lcom/google/firebase/installations/FirebaseInstallations;->c(Lcom/google/firebase/installations/FirebaseInstallations;Z)V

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
