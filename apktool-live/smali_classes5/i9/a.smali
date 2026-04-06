.class public abstract Li9/a;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Li9/h;


# instance fields
.field private final key:Li9/i;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Li9/i;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Li9/i;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Li9/i;",
            ")V"
        }
    .end annotation

    .line 1
    const-string v0, "key"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/s;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Li9/a;->key:Li9/i;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public bridge fold(Ljava/lang/Object;Ls9/e;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(TR;",
            "Ls9/e;",
            ")TR;"
        }
    .end annotation

    .line 1
    invoke-static {p0, p1, p2}, Lcom/bumptech/glide/d;->G(Li9/h;Ljava/lang/Object;Ls9/e;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge get(Li9/i;)Li9/h;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<E::",
            "Li9/h;",
            ">(",
            "Li9/i;",
            ")TE;"
        }
    .end annotation

    .line 1
    invoke-static {p0, p1}, Lcom/bumptech/glide/d;->I(Li9/h;Li9/i;)Li9/h;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public getKey()Li9/i;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Li9/i;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Li9/a;->key:Li9/i;

    .line 2
    .line 3
    return-object v0
.end method

.method public bridge minusKey(Li9/i;)Li9/j;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Li9/i;",
            ")",
            "Li9/j;"
        }
    .end annotation

    .line 1
    invoke-static {p0, p1}, Lcom/bumptech/glide/d;->c0(Li9/h;Li9/i;)Li9/j;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge plus(Li9/j;)Li9/j;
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
