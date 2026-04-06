.class public final Lba/e;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Laa/h;


# instance fields
.field public final a:Ljava/lang/CharSequence;

.field public final b:I

.field public final c:I

.field public final d:Ls9/e;


# direct methods
.method public constructor <init>(Ljava/lang/CharSequence;IILs9/e;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/CharSequence;",
            "II",
            "Ls9/e;",
            ")V"
        }
    .end annotation

    .line 1
    const-string v0, "input"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/s;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "getNextMatch"

    .line 7
    .line 8
    invoke-static {p4, v0}, Lkotlin/jvm/internal/s;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, Lba/e;->a:Ljava/lang/CharSequence;

    .line 15
    .line 16
    iput p2, p0, Lba/e;->b:I

    .line 17
    .line 18
    iput p3, p0, Lba/e;->c:I

    .line 19
    .line 20
    iput-object p4, p0, Lba/e;->d:Ls9/e;

    .line 21
    .line 22
    return-void
.end method


# virtual methods
.method public final iterator()Ljava/util/Iterator;
    .locals 1

    .line 1
    new-instance v0, Lba/d;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lba/d;-><init>(Lba/e;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method
