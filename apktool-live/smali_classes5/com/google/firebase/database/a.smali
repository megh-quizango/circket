.class public final synthetic Lcom/google/firebase/database/a;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Ls9/a;


# instance fields
.field public final synthetic j:I

.field public final synthetic k:Lcom/google/firebase/database/Query;

.field public final synthetic l:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Lcom/google/firebase/database/Query;Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p3, p0, Lcom/google/firebase/database/a;->j:I

    .line 2
    .line 3
    iput-object p1, p0, Lcom/google/firebase/database/a;->k:Lcom/google/firebase/database/Query;

    .line 4
    .line 5
    iput-object p2, p0, Lcom/google/firebase/database/a;->l:Ljava/lang/Object;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 2

    .line 1
    iget v0, p0, Lcom/google/firebase/database/a;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/google/firebase/database/a;->l:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Lcom/google/firebase/database/ValueEventListener;

    .line 9
    .line 10
    iget-object v1, p0, Lcom/google/firebase/database/a;->k:Lcom/google/firebase/database/Query;

    .line 11
    .line 12
    invoke-static {v1, v0}, Lcom/google/firebase/database/DatabaseKt$snapshots$1;->b(Lcom/google/firebase/database/Query;Lcom/google/firebase/database/ValueEventListener;)Ld9/r0;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    return-object v0

    .line 17
    :pswitch_0
    iget-object v0, p0, Lcom/google/firebase/database/a;->l:Ljava/lang/Object;

    .line 18
    .line 19
    check-cast v0, Lcom/google/firebase/database/ChildEventListener;

    .line 20
    .line 21
    iget-object v1, p0, Lcom/google/firebase/database/a;->k:Lcom/google/firebase/database/Query;

    .line 22
    .line 23
    invoke-static {v1, v0}, Lcom/google/firebase/database/DatabaseKt$childEvents$1;->b(Lcom/google/firebase/database/Query;Lcom/google/firebase/database/ChildEventListener;)Ld9/r0;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    return-object v0

    .line 28
    nop

    .line 29
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
