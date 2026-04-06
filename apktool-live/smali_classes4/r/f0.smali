.class public final enum Lr/f0;
.super Ljava/lang/Enum;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# static fields
.field public static final enum j:Lr/f0;

.field public static final enum k:Lr/f0;

.field public static final enum l:Lr/f0;

.field public static final synthetic m:[Lr/f0;


# direct methods
.method static constructor <clinit>()V
    .locals 5

    .line 1
    new-instance v0, Lr/f0;

    .line 2
    .line 3
    const-string v1, "AUTOMATIC"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Lr/f0;->j:Lr/f0;

    .line 10
    .line 11
    new-instance v1, Lr/f0;

    .line 12
    .line 13
    const-string v2, "HARDWARE"

    .line 14
    .line 15
    const/4 v3, 0x1

    .line 16
    invoke-direct {v1, v2, v3}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 17
    .line 18
    .line 19
    sput-object v1, Lr/f0;->k:Lr/f0;

    .line 20
    .line 21
    new-instance v2, Lr/f0;

    .line 22
    .line 23
    const-string v3, "SOFTWARE"

    .line 24
    .line 25
    const/4 v4, 0x2

    .line 26
    invoke-direct {v2, v3, v4}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 27
    .line 28
    .line 29
    sput-object v2, Lr/f0;->l:Lr/f0;

    .line 30
    .line 31
    filled-new-array {v0, v1, v2}, [Lr/f0;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    sput-object v0, Lr/f0;->m:[Lr/f0;

    .line 36
    .line 37
    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Lr/f0;
    .locals 1

    .line 1
    const-class v0, Lr/f0;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lr/f0;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lr/f0;
    .locals 1

    .line 1
    sget-object v0, Lr/f0;->m:[Lr/f0;

    .line 2
    .line 3
    invoke-virtual {v0}, [Lr/f0;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lr/f0;

    .line 8
    .line 9
    return-object v0
.end method
