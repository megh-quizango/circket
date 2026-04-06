.class public final Lcom/onesignal/session/SessionModule;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Ly4/a;


# direct methods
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
.method public register(Lz4/c;)V
    .locals 3

    .line 1
    const-string v0, "builder"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/s;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-class v0, Lcom/onesignal/session/internal/outcomes/impl/j;

    .line 7
    .line 8
    invoke-virtual {p1, v0}, Lz4/c;->register(Ljava/lang/Class;)Lz4/e;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    const-class v1, Lcom/onesignal/session/internal/outcomes/impl/c;

    .line 13
    .line 14
    invoke-virtual {v0, v1}, Lz4/e;->provides(Ljava/lang/Class;)Lz4/e;

    .line 15
    .line 16
    .line 17
    const-class v0, Lcom/onesignal/session/internal/outcomes/impl/l;

    .line 18
    .line 19
    invoke-virtual {p1, v0}, Lz4/c;->register(Ljava/lang/Class;)Lz4/e;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    const-class v1, Lcom/onesignal/session/internal/outcomes/impl/d;

    .line 24
    .line 25
    invoke-virtual {v0, v1}, Lz4/e;->provides(Ljava/lang/Class;)Lz4/e;

    .line 26
    .line 27
    .line 28
    const-class v0, Lcom/onesignal/session/internal/outcomes/impl/g;

    .line 29
    .line 30
    invoke-virtual {p1, v0}, Lz4/c;->register(Ljava/lang/Class;)Lz4/e;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    const-class v1, Lcom/onesignal/session/internal/outcomes/impl/b;

    .line 35
    .line 36
    invoke-virtual {v0, v1}, Lz4/e;->provides(Ljava/lang/Class;)Lz4/e;

    .line 37
    .line 38
    .line 39
    const-class v0, Lcom/onesignal/session/internal/outcomes/impl/i;

    .line 40
    .line 41
    invoke-virtual {p1, v0}, Lz4/c;->register(Ljava/lang/Class;)Lz4/e;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    const-class v1, Lo7/b;

    .line 46
    .line 47
    invoke-virtual {v0, v1}, Lz4/e;->provides(Ljava/lang/Class;)Lz4/e;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    const-class v1, Lp5/b;

    .line 52
    .line 53
    invoke-virtual {v0, v1}, Lz4/e;->provides(Ljava/lang/Class;)Lz4/e;

    .line 54
    .line 55
    .line 56
    const-class v0, Ln7/g;

    .line 57
    .line 58
    invoke-virtual {p1, v0}, Lz4/c;->register(Ljava/lang/Class;)Lz4/e;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    const-class v2, Lm7/a;

    .line 63
    .line 64
    invoke-virtual {v0, v2}, Lz4/e;->provides(Ljava/lang/Class;)Lz4/e;

    .line 65
    .line 66
    .line 67
    const-class v0, Lq7/d;

    .line 68
    .line 69
    invoke-virtual {p1, v0}, Lz4/c;->register(Ljava/lang/Class;)Lz4/e;

    .line 70
    .line 71
    .line 72
    move-result-object v2

    .line 73
    invoke-virtual {v2, v0}, Lz4/e;->provides(Ljava/lang/Class;)Lz4/e;

    .line 74
    .line 75
    .line 76
    const-class v0, Lcom/onesignal/session/internal/session/impl/b;

    .line 77
    .line 78
    invoke-virtual {p1, v0}, Lz4/c;->register(Ljava/lang/Class;)Lz4/e;

    .line 79
    .line 80
    .line 81
    move-result-object v0

    .line 82
    const-class v2, Lq7/b;

    .line 83
    .line 84
    invoke-virtual {v0, v2}, Lz4/e;->provides(Ljava/lang/Class;)Lz4/e;

    .line 85
    .line 86
    .line 87
    move-result-object v0

    .line 88
    invoke-virtual {v0, v1}, Lz4/e;->provides(Ljava/lang/Class;)Lz4/e;

    .line 89
    .line 90
    .line 91
    move-result-object v0

    .line 92
    const-class v2, Le5/b;

    .line 93
    .line 94
    invoke-virtual {v0, v2}, Lz4/e;->provides(Ljava/lang/Class;)Lz4/e;

    .line 95
    .line 96
    .line 97
    move-result-object v0

    .line 98
    const-class v2, Lp5/a;

    .line 99
    .line 100
    invoke-virtual {v0, v2}, Lz4/e;->provides(Ljava/lang/Class;)Lz4/e;

    .line 101
    .line 102
    .line 103
    const-class v0, Lcom/onesignal/session/internal/session/impl/a;

    .line 104
    .line 105
    invoke-virtual {p1, v0}, Lz4/c;->register(Ljava/lang/Class;)Lz4/e;

    .line 106
    .line 107
    .line 108
    move-result-object v0

    .line 109
    invoke-virtual {v0, v1}, Lz4/e;->provides(Ljava/lang/Class;)Lz4/e;

    .line 110
    .line 111
    .line 112
    const-class v0, Lcom/onesignal/session/internal/a;

    .line 113
    .line 114
    invoke-virtual {p1, v0}, Lz4/c;->register(Ljava/lang/Class;)Lz4/e;

    .line 115
    .line 116
    .line 117
    move-result-object p1

    .line 118
    const-class v0, Ll7/a;

    .line 119
    .line 120
    invoke-virtual {p1, v0}, Lz4/e;->provides(Ljava/lang/Class;)Lz4/e;

    .line 121
    .line 122
    .line 123
    return-void
.end method
