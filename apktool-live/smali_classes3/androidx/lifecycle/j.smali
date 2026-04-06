.class public final synthetic Landroidx/lifecycle/j;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Ls9/c;


# instance fields
.field public final synthetic j:I

.field public final synthetic k:Landroidx/lifecycle/MediatorLiveData;

.field public final synthetic l:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Landroidx/lifecycle/MediatorLiveData;Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p3, p0, Landroidx/lifecycle/j;->j:I

    .line 2
    .line 3
    iput-object p1, p0, Landroidx/lifecycle/j;->k:Landroidx/lifecycle/MediatorLiveData;

    .line 4
    .line 5
    iput-object p2, p0, Landroidx/lifecycle/j;->l:Ljava/lang/Object;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    iget v0, p0, Landroidx/lifecycle/j;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Landroidx/lifecycle/j;->l:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Landroidx/arch/core/util/Function;

    .line 9
    .line 10
    iget-object v1, p0, Landroidx/lifecycle/j;->k:Landroidx/lifecycle/MediatorLiveData;

    .line 11
    .line 12
    invoke-static {v1, v0, p1}, Landroidx/lifecycle/Transformations;->c(Landroidx/lifecycle/MediatorLiveData;Landroidx/arch/core/util/Function;Ljava/lang/Object;)Ld9/r0;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    return-object p1

    .line 17
    :pswitch_0
    iget-object v0, p0, Landroidx/lifecycle/j;->l:Ljava/lang/Object;

    .line 18
    .line 19
    check-cast v0, Lkotlin/jvm/internal/h0;

    .line 20
    .line 21
    iget-object v1, p0, Landroidx/lifecycle/j;->k:Landroidx/lifecycle/MediatorLiveData;

    .line 22
    .line 23
    invoke-static {v1, v0, p1}, Landroidx/lifecycle/Transformations;->d(Landroidx/lifecycle/MediatorLiveData;Lkotlin/jvm/internal/h0;Ljava/lang/Object;)Ld9/r0;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    return-object p1

    .line 28
    :pswitch_1
    iget-object v0, p0, Landroidx/lifecycle/j;->l:Ljava/lang/Object;

    .line 29
    .line 30
    check-cast v0, Ls9/c;

    .line 31
    .line 32
    iget-object v1, p0, Landroidx/lifecycle/j;->k:Landroidx/lifecycle/MediatorLiveData;

    .line 33
    .line 34
    invoke-static {v1, v0, p1}, Landroidx/lifecycle/Transformations;->b(Landroidx/lifecycle/MediatorLiveData;Ls9/c;Ljava/lang/Object;)Ld9/r0;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    return-object p1

    .line 39
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
