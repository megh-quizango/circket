.class public final Lea/k2;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Li9/h;
.implements Li9/i;


# static fields
.field public static final j:Lea/k2;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lea/k2;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lea/k2;->j:Lea/k2;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final fold(Ljava/lang/Object;Ls9/e;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/bumptech/glide/d;->G(Li9/h;Ljava/lang/Object;Ls9/e;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public final get(Li9/i;)Li9/h;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/bumptech/glide/d;->I(Li9/h;Li9/i;)Li9/h;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public final getKey()Li9/i;
    .locals 0

    .line 1
    return-object p0
.end method

.method public final minusKey(Li9/i;)Li9/j;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/bumptech/glide/d;->c0(Li9/h;Li9/i;)Li9/j;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public final plus(Li9/j;)Li9/j;
    .locals 0

    .line 1
    invoke-static {p1, p0}, Lcom/bumptech/glide/d;->e0(Li9/j;Li9/h;)Li9/j;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method
