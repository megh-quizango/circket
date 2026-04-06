.class public abstract Ls0/q;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# static fields
.field public static final a:Ls0/p;

.field public static final b:Ls0/p;

.field public static final c:Ls0/p;

.field public static final d:Ls0/p;

.field public static final e:Ls0/p;

.field public static final f:Lj0/i;

.field public static final g:Z


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Ls0/p;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Ls0/p;-><init>(I)V

    .line 5
    .line 6
    .line 7
    new-instance v0, Ls0/p;

    .line 8
    .line 9
    const/4 v1, 0x1

    .line 10
    invoke-direct {v0, v1}, Ls0/p;-><init>(I)V

    .line 11
    .line 12
    .line 13
    new-instance v0, Ls0/p;

    .line 14
    .line 15
    const/4 v1, 0x4

    .line 16
    invoke-direct {v0, v1}, Ls0/p;-><init>(I)V

    .line 17
    .line 18
    .line 19
    sput-object v0, Ls0/q;->a:Ls0/p;

    .line 20
    .line 21
    new-instance v0, Ls0/p;

    .line 22
    .line 23
    const/4 v1, 0x2

    .line 24
    invoke-direct {v0, v1}, Ls0/p;-><init>(I)V

    .line 25
    .line 26
    .line 27
    sput-object v0, Ls0/q;->b:Ls0/p;

    .line 28
    .line 29
    new-instance v0, Ls0/p;

    .line 30
    .line 31
    const/4 v1, 0x3

    .line 32
    invoke-direct {v0, v1}, Ls0/p;-><init>(I)V

    .line 33
    .line 34
    .line 35
    sput-object v0, Ls0/q;->c:Ls0/p;

    .line 36
    .line 37
    new-instance v1, Ls0/p;

    .line 38
    .line 39
    const/4 v2, 0x5

    .line 40
    invoke-direct {v1, v2}, Ls0/p;-><init>(I)V

    .line 41
    .line 42
    .line 43
    sput-object v1, Ls0/q;->d:Ls0/p;

    .line 44
    .line 45
    sput-object v0, Ls0/q;->e:Ls0/p;

    .line 46
    .line 47
    const-string v1, "com.bumptech.glide.load.resource.bitmap.Downsampler.DownsampleStrategy"

    .line 48
    .line 49
    invoke-static {v0, v1}, Lj0/i;->a(Ljava/lang/Object;Ljava/lang/String;)Lj0/i;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    sput-object v0, Ls0/q;->f:Lj0/i;

    .line 54
    .line 55
    const/4 v0, 0x1

    .line 56
    sput-boolean v0, Ls0/q;->g:Z

    .line 57
    .line 58
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public abstract a(IIII)I
.end method

.method public abstract b(IIII)F
.end method
