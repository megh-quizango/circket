.class public abstract Lb9/f;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# static fields
.field public static final a:Lg8/v;

.field public static final b:Lg8/v;

.field public static final c:Lv8/w;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lb9/b;

    .line 2
    .line 3
    const/4 v1, 0x3

    .line 4
    invoke-direct {v0, v1}, Lb9/b;-><init>(I)V

    .line 5
    .line 6
    .line 7
    invoke-static {v0}, Lcom/bumptech/glide/d;->j(Ljava/util/concurrent/Callable;)Lg8/v;

    .line 8
    .line 9
    .line 10
    new-instance v0, Lb9/b;

    .line 11
    .line 12
    const/4 v1, 0x0

    .line 13
    invoke-direct {v0, v1}, Lb9/b;-><init>(I)V

    .line 14
    .line 15
    .line 16
    invoke-static {v0}, Lcom/bumptech/glide/d;->j(Ljava/util/concurrent/Callable;)Lg8/v;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    sput-object v0, Lb9/f;->a:Lg8/v;

    .line 21
    .line 22
    new-instance v0, Lb9/b;

    .line 23
    .line 24
    const/4 v1, 0x1

    .line 25
    invoke-direct {v0, v1}, Lb9/b;-><init>(I)V

    .line 26
    .line 27
    .line 28
    invoke-static {v0}, Lcom/bumptech/glide/d;->j(Ljava/util/concurrent/Callable;)Lg8/v;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    sput-object v0, Lb9/f;->b:Lg8/v;

    .line 33
    .line 34
    sget-object v0, Lv8/w;->c:Lv8/w;

    .line 35
    .line 36
    sput-object v0, Lb9/f;->c:Lv8/w;

    .line 37
    .line 38
    new-instance v0, Lb9/b;

    .line 39
    .line 40
    const/4 v1, 0x2

    .line 41
    invoke-direct {v0, v1}, Lb9/b;-><init>(I)V

    .line 42
    .line 43
    .line 44
    invoke-static {v0}, Lcom/bumptech/glide/d;->j(Ljava/util/concurrent/Callable;)Lg8/v;

    .line 45
    .line 46
    .line 47
    return-void
.end method
