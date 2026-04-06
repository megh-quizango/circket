.class public final Lcom/google/firebase/database/DatabaseKt$values$$inlined$map$1$2;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Lha/k;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/google/firebase/database/DatabaseKt$values$$inlined$map$1;->collect(Lha/k;Li9/e;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Lha/k;"
    }
.end annotation


# instance fields
.field final synthetic $this_unsafeFlow:Lha/k;


# direct methods
.method public constructor <init>(Lha/k;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/google/firebase/database/DatabaseKt$values$$inlined$map$1$2;->$this_unsafeFlow:Lha/k;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final emit(Ljava/lang/Object;Li9/e;)Ljava/lang/Object;
    .locals 4

    .line 1
    instance-of v0, p2, Lcom/google/firebase/database/DatabaseKt$values$$inlined$map$1$2$1;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Lcom/google/firebase/database/DatabaseKt$values$$inlined$map$1$2$1;

    .line 7
    .line 8
    iget v1, v0, Lcom/google/firebase/database/DatabaseKt$values$$inlined$map$1$2$1;->label:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lcom/google/firebase/database/DatabaseKt$values$$inlined$map$1$2$1;->label:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/google/firebase/database/DatabaseKt$values$$inlined$map$1$2$1;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, Lcom/google/firebase/database/DatabaseKt$values$$inlined$map$1$2$1;-><init>(Lcom/google/firebase/database/DatabaseKt$values$$inlined$map$1$2;Li9/e;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, Lcom/google/firebase/database/DatabaseKt$values$$inlined$map$1$2$1;->result:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lj9/a;->j:Lj9/a;

    .line 28
    .line 29
    iget v0, v0, Lcom/google/firebase/database/DatabaseKt$values$$inlined$map$1$2$1;->label:I

    .line 30
    .line 31
    if-eqz v0, :cond_2

    .line 32
    .line 33
    const/4 p1, 0x1

    .line 34
    if-ne v0, p1, :cond_1

    .line 35
    .line 36
    invoke-static {p2}, Lcom/bumptech/glide/d;->p0(Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    sget-object p1, Ld9/r0;->a:Ld9/r0;

    .line 40
    .line 41
    return-object p1

    .line 42
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 43
    .line 44
    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    .line 45
    .line 46
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    throw p1

    .line 50
    :cond_2
    invoke-static {p2}, Lcom/bumptech/glide/d;->p0(Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    check-cast p1, Lcom/google/firebase/database/DataSnapshot;

    .line 54
    .line 55
    invoke-static {}, Lkotlin/jvm/internal/s;->n()V

    .line 56
    .line 57
    .line 58
    const/4 p1, 0x0

    .line 59
    throw p1
.end method

.method public final emit$$forInline(Ljava/lang/Object;Li9/e;)Ljava/lang/Object;
    .locals 1

    .line 1
    new-instance v0, Lcom/google/firebase/database/DatabaseKt$values$$inlined$map$1$2$1;

    .line 2
    .line 3
    invoke-direct {v0, p0, p2}, Lcom/google/firebase/database/DatabaseKt$values$$inlined$map$1$2$1;-><init>(Lcom/google/firebase/database/DatabaseKt$values$$inlined$map$1$2;Li9/e;)V

    .line 4
    .line 5
    .line 6
    check-cast p1, Lcom/google/firebase/database/DataSnapshot;

    .line 7
    .line 8
    invoke-static {}, Lkotlin/jvm/internal/s;->n()V

    .line 9
    .line 10
    .line 11
    const/4 p1, 0x0

    .line 12
    throw p1
.end method
