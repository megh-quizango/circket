.class public Lz/f;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Lz/c;


# instance fields
.field public final a:Ljava/lang/String;

.field public final b:Lz/g;

.field public final c:Ly/c;

.field public final d:Ly/d;

.field public final e:Ly/f;

.field public final f:Ly/f;

.field public final g:Ly/b;

.field public final h:Lz/v;

.field public final i:Lz/w;

.field public final j:F

.field public final k:Ljava/util/List;

.field public final l:Ly/b;

.field public final m:Z


# direct methods
.method public constructor <init>(Ljava/lang/String;Lz/g;Ly/c;Ly/d;Ly/f;Ly/f;Ly/b;Lz/v;Lz/w;FLjava/util/List;Ly/b;Z)V
    .locals 0
    .param p12    # Ly/b;
        .annotation build Landroidx/annotation/Nullable;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lz/g;",
            "Ly/c;",
            "Ly/d;",
            "Ly/f;",
            "Ly/f;",
            "Ly/b;",
            "Lz/v;",
            "Lz/w;",
            "F",
            "Ljava/util/List<",
            "Ly/b;",
            ">;",
            "Ly/b;",
            "Z)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lz/f;->a:Ljava/lang/String;

    .line 5
    .line 6
    iput-object p2, p0, Lz/f;->b:Lz/g;

    .line 7
    .line 8
    iput-object p3, p0, Lz/f;->c:Ly/c;

    .line 9
    .line 10
    iput-object p4, p0, Lz/f;->d:Ly/d;

    .line 11
    .line 12
    iput-object p5, p0, Lz/f;->e:Ly/f;

    .line 13
    .line 14
    iput-object p6, p0, Lz/f;->f:Ly/f;

    .line 15
    .line 16
    iput-object p7, p0, Lz/f;->g:Ly/b;

    .line 17
    .line 18
    iput-object p8, p0, Lz/f;->h:Lz/v;

    .line 19
    .line 20
    iput-object p9, p0, Lz/f;->i:Lz/w;

    .line 21
    .line 22
    iput p10, p0, Lz/f;->j:F

    .line 23
    .line 24
    iput-object p11, p0, Lz/f;->k:Ljava/util/List;

    .line 25
    .line 26
    iput-object p12, p0, Lz/f;->l:Ly/b;

    .line 27
    .line 28
    iput-boolean p13, p0, Lz/f;->m:Z

    .line 29
    .line 30
    return-void
.end method


# virtual methods
.method public final a(Lr/w;Lr/i;La0/a;)Lt/d;
    .locals 0

    .line 1
    new-instance p2, Lt/j;

    .line 2
    .line 3
    invoke-direct {p2, p1, p3, p0}, Lt/j;-><init>(Lr/w;La0/a;Lz/f;)V

    .line 4
    .line 5
    .line 6
    return-object p2
.end method
