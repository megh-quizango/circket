.class public abstract Lma/c;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# static fields
.field public static final a:Lja/x;

.field public static final b:Lja/x;

.field public static final c:Lja/x;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lja/x;

    .line 2
    .line 3
    const-string v1, "STATE_REG"

    .line 4
    .line 5
    invoke-direct {v0, v1}, Lja/x;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    sput-object v0, Lma/c;->a:Lja/x;

    .line 9
    .line 10
    new-instance v0, Lja/x;

    .line 11
    .line 12
    const-string v1, "STATE_COMPLETED"

    .line 13
    .line 14
    invoke-direct {v0, v1}, Lja/x;-><init>(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    sput-object v0, Lma/c;->b:Lja/x;

    .line 18
    .line 19
    new-instance v0, Lja/x;

    .line 20
    .line 21
    const-string v1, "STATE_CANCELLED"

    .line 22
    .line 23
    invoke-direct {v0, v1}, Lja/x;-><init>(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    sput-object v0, Lma/c;->c:Lja/x;

    .line 27
    .line 28
    new-instance v0, Lja/x;

    .line 29
    .line 30
    const-string v1, "NO_RESULT"

    .line 31
    .line 32
    invoke-direct {v0, v1}, Lja/x;-><init>(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    new-instance v0, Lja/x;

    .line 36
    .line 37
    const-string v1, "PARAM_CLAUSE_0"

    .line 38
    .line 39
    invoke-direct {v0, v1}, Lja/x;-><init>(Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    return-void
.end method
