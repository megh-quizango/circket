.class public final synthetic Lcom/google/gson/internal/a;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Lcom/google/gson/internal/ObjectConstructor;


# instance fields
.field public final synthetic j:I

.field public final synthetic k:Lcom/google/gson/InstanceCreator;

.field public final synthetic l:Ljava/lang/reflect/Type;


# direct methods
.method public synthetic constructor <init>(Lcom/google/gson/InstanceCreator;Ljava/lang/reflect/Type;I)V
    .locals 0

    .line 1
    iput p3, p0, Lcom/google/gson/internal/a;->j:I

    .line 2
    .line 3
    iput-object p1, p0, Lcom/google/gson/internal/a;->k:Lcom/google/gson/InstanceCreator;

    .line 4
    .line 5
    iput-object p2, p0, Lcom/google/gson/internal/a;->l:Ljava/lang/reflect/Type;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final construct()Ljava/lang/Object;
    .locals 2

    .line 1
    iget v0, p0, Lcom/google/gson/internal/a;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/google/gson/internal/a;->k:Lcom/google/gson/InstanceCreator;

    .line 7
    .line 8
    iget-object v1, p0, Lcom/google/gson/internal/a;->l:Ljava/lang/reflect/Type;

    .line 9
    .line 10
    invoke-static {v0, v1}, Lcom/google/gson/internal/ConstructorConstructor;->i(Lcom/google/gson/InstanceCreator;Ljava/lang/reflect/Type;)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    return-object v0

    .line 15
    :pswitch_0
    iget-object v0, p0, Lcom/google/gson/internal/a;->k:Lcom/google/gson/InstanceCreator;

    .line 16
    .line 17
    iget-object v1, p0, Lcom/google/gson/internal/a;->l:Ljava/lang/reflect/Type;

    .line 18
    .line 19
    invoke-static {v0, v1}, Lcom/google/gson/internal/ConstructorConstructor;->g(Lcom/google/gson/InstanceCreator;Ljava/lang/reflect/Type;)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    return-object v0

    .line 24
    nop

    .line 25
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
