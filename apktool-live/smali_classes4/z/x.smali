.class public Lz/x;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Lz/c;


# instance fields
.field public final a:Ljava/lang/String;

.field public final b:Ly/b;

.field public final c:Ljava/util/List;

.field public final d:Ly/a;

.field public final e:Ly/d;

.field public final f:Ly/b;

.field public final g:Lz/v;

.field public final h:Lz/w;

.field public final i:F

.field public final j:Z


# direct methods
.method public constructor <init>(Ljava/lang/String;Ly/b;Ljava/util/List;Ly/a;Ly/d;Ly/b;Lz/v;Lz/w;FZ)V
    .locals 0
    .param p2    # Ly/b;
        .annotation build Landroidx/annotation/Nullable;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ly/b;",
            "Ljava/util/List<",
            "Ly/b;",
            ">;",
            "Ly/a;",
            "Ly/d;",
            "Ly/b;",
            "Lz/v;",
            "Lz/w;",
            "FZ)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lz/x;->a:Ljava/lang/String;

    .line 5
    .line 6
    iput-object p2, p0, Lz/x;->b:Ly/b;

    .line 7
    .line 8
    iput-object p3, p0, Lz/x;->c:Ljava/util/List;

    .line 9
    .line 10
    iput-object p4, p0, Lz/x;->d:Ly/a;

    .line 11
    .line 12
    iput-object p5, p0, Lz/x;->e:Ly/d;

    .line 13
    .line 14
    iput-object p6, p0, Lz/x;->f:Ly/b;

    .line 15
    .line 16
    iput-object p7, p0, Lz/x;->g:Lz/v;

    .line 17
    .line 18
    iput-object p8, p0, Lz/x;->h:Lz/w;

    .line 19
    .line 20
    iput p9, p0, Lz/x;->i:F

    .line 21
    .line 22
    iput-boolean p10, p0, Lz/x;->j:Z

    .line 23
    .line 24
    return-void
.end method


# virtual methods
.method public final a(Lr/w;Lr/i;La0/a;)Lt/d;
    .locals 0

    .line 1
    new-instance p2, Lt/t;

    .line 2
    .line 3
    invoke-direct {p2, p1, p3, p0}, Lt/t;-><init>(Lr/w;La0/a;Lz/x;)V

    .line 4
    .line 5
    .line 6
    return-object p2
.end method
