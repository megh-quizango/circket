.class public final synthetic Lpa/f;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Ls9/c;


# instance fields
.field public final synthetic j:I

.field public final synthetic k:Lpa/g;


# direct methods
.method public synthetic constructor <init>(Lpa/g;I)V
    .locals 0

    .line 1
    iput p2, p0, Lpa/f;->j:I

    .line 2
    .line 3
    iput-object p1, p0, Lpa/f;->k:Lpa/g;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    iget v0, p0, Lpa/f;->j:I

    .line 2
    .line 3
    check-cast p1, Lra/a;

    .line 4
    .line 5
    packed-switch v0, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    const-string v0, "$this$buildSerialDescriptor"

    .line 9
    .line 10
    invoke-static {p1, v0}, Lkotlin/jvm/internal/s;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    iget-object v0, p0, Lpa/f;->k:Lpa/g;

    .line 14
    .line 15
    iget-object v0, v0, Lpa/g;->e:Ljava/util/LinkedHashMap;

    .line 16
    .line 17
    invoke-virtual {v0}, Ljava/util/LinkedHashMap;->entrySet()Ljava/util/Set;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    if-eqz v1, :cond_0

    .line 30
    .line 31
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    check-cast v1, Ljava/util/Map$Entry;

    .line 36
    .line 37
    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v2

    .line 41
    check-cast v2, Ljava/lang/String;

    .line 42
    .line 43
    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    check-cast v1, Lpa/b;

    .line 48
    .line 49
    invoke-interface {v1}, Lpa/i;->getDescriptor()Lra/p;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    invoke-static {p1, v2, v1}, Lra/a;->a(Lra/a;Ljava/lang/String;Lra/p;)V

    .line 54
    .line 55
    .line 56
    goto :goto_0

    .line 57
    :cond_0
    sget-object p1, Ld9/r0;->a:Ld9/r0;

    .line 58
    .line 59
    return-object p1

    .line 60
    :pswitch_0
    const-string v0, "$this$buildSerialDescriptor"

    .line 61
    .line 62
    invoke-static {p1, v0}, Lkotlin/jvm/internal/s;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    const-string v0, "type"

    .line 66
    .line 67
    sget-object v1, Lta/i1;->b:Lta/a1;

    .line 68
    .line 69
    invoke-static {p1, v0, v1}, Lra/a;->a(Lra/a;Ljava/lang/String;Lra/p;)V

    .line 70
    .line 71
    .line 72
    new-instance v0, Ljava/lang/StringBuilder;

    .line 73
    .line 74
    const-string v1, "kotlinx.serialization.Sealed<"

    .line 75
    .line 76
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 77
    .line 78
    .line 79
    iget-object v1, p0, Lpa/f;->k:Lpa/g;

    .line 80
    .line 81
    iget-object v2, v1, Lpa/g;->a:Lz9/c;

    .line 82
    .line 83
    check-cast v2, Lkotlin/jvm/internal/j;

    .line 84
    .line 85
    invoke-virtual {v2}, Lkotlin/jvm/internal/j;->c()Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object v2

    .line 89
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 90
    .line 91
    .line 92
    const/16 v2, 0x3e

    .line 93
    .line 94
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 95
    .line 96
    .line 97
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 98
    .line 99
    .line 100
    move-result-object v0

    .line 101
    sget-object v2, Lra/s;->a:Lra/s;

    .line 102
    .line 103
    const/4 v3, 0x0

    .line 104
    new-array v3, v3, [Lra/p;

    .line 105
    .line 106
    new-instance v4, Lpa/f;

    .line 107
    .line 108
    const/4 v5, 0x1

    .line 109
    invoke-direct {v4, v1, v5}, Lpa/f;-><init>(Lpa/g;I)V

    .line 110
    .line 111
    .line 112
    invoke-static {v0, v2, v3, v4}, Lpa/e;->e(Ljava/lang/String;Lra/u;[Lra/p;Ls9/c;)Lra/q;

    .line 113
    .line 114
    .line 115
    move-result-object v0

    .line 116
    const-string v2, "value"

    .line 117
    .line 118
    invoke-static {p1, v2, v0}, Lra/a;->a(Lra/a;Ljava/lang/String;Lra/p;)V

    .line 119
    .line 120
    .line 121
    iget-object v0, v1, Lpa/g;->b:Ljava/util/List;

    .line 122
    .line 123
    const-string v1, "<set-?>"

    .line 124
    .line 125
    invoke-static {v0, v1}, Lkotlin/jvm/internal/s;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 126
    .line 127
    .line 128
    iput-object v0, p1, Lra/a;->b:Ljava/util/List;

    .line 129
    .line 130
    sget-object p1, Ld9/r0;->a:Ld9/r0;

    .line 131
    .line 132
    return-object p1

    .line 133
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
