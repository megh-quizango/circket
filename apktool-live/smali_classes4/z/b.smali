.class public Lz/b;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Lz/c;


# instance fields
.field public final a:Ljava/lang/String;

.field public final b:Ly/o;

.field public final c:Ly/f;

.field public final d:Z

.field public final e:Z


# direct methods
.method public constructor <init>(Ljava/lang/String;Ly/o;Ly/f;ZZ)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ly/o;",
            "Ly/f;",
            "ZZ)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lz/b;->a:Ljava/lang/String;

    .line 5
    .line 6
    iput-object p2, p0, Lz/b;->b:Ly/o;

    .line 7
    .line 8
    iput-object p3, p0, Lz/b;->c:Ly/f;

    .line 9
    .line 10
    iput-boolean p4, p0, Lz/b;->d:Z

    .line 11
    .line 12
    iput-boolean p5, p0, Lz/b;->e:Z

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final a(Lr/w;Lr/i;La0/a;)Lt/d;
    .locals 0

    .line 1
    new-instance p2, Lt/g;

    .line 2
    .line 3
    invoke-direct {p2, p1, p3, p0}, Lt/g;-><init>(Lr/w;La0/a;Lz/b;)V

    .line 4
    .line 5
    .line 6
    return-object p2
.end method
