.class public final Lcom/bumptech/glide/e;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/bumptech/glide/e$a;,
        Lcom/bumptech/glide/e$b;,
        Lcom/bumptech/glide/e$c;
    }
.end annotation


# instance fields
.field public final a:Landroidx/collection/ArrayMap;

.field public final b:Lcom/bumptech/glide/g;

.field public c:Ll0/u;

.field public d:Lm0/d;

.field public e:Lm0/k;

.field public f:Ln0/k;

.field public g:Lo0/e;

.field public h:Lo0/e;

.field public i:Ln0/j;

.field public j:Ln0/n;

.field public k:Ly0/d;

.field public final l:I

.field public final m:Lb4/c;

.field public n:Lo0/e;

.field public o:Ljava/util/List;


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Landroidx/collection/ArrayMap;

    .line 5
    .line 6
    invoke-direct {v0}, Landroidx/collection/ArrayMap;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/bumptech/glide/e;->a:Landroidx/collection/ArrayMap;

    .line 10
    .line 11
    new-instance v0, Lcom/bumptech/glide/g;

    .line 12
    .line 13
    const/4 v1, 0x0

    .line 14
    invoke-direct {v0, v1}, Lcom/bumptech/glide/g;-><init>(I)V

    .line 15
    .line 16
    .line 17
    iput-object v0, p0, Lcom/bumptech/glide/e;->b:Lcom/bumptech/glide/g;

    .line 18
    .line 19
    const/4 v0, 0x4

    .line 20
    iput v0, p0, Lcom/bumptech/glide/e;->l:I

    .line 21
    .line 22
    new-instance v0, Lb4/c;

    .line 23
    .line 24
    const/4 v1, 0x3

    .line 25
    invoke-direct {v0, v1}, Lb4/c;-><init>(I)V

    .line 26
    .line 27
    .line 28
    iput-object v0, p0, Lcom/bumptech/glide/e;->m:Lb4/c;

    .line 29
    .line 30
    return-void
.end method
