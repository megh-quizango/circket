.class public final synthetic Lcom/google/firebase/sessions/Time$$serializer;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Lta/z;


# annotations
.annotation runtime Ld9/e;
.end annotation

.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/google/firebase/sessions/Time;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1001
    name = "serializer"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lta/z;"
    }
.end annotation


# static fields
.field public static final INSTANCE:Lcom/google/firebase/sessions/Time$$serializer;

.field private static final descriptor:Lra/p;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, Lcom/google/firebase/sessions/Time$$serializer;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/google/firebase/sessions/Time$$serializer;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/google/firebase/sessions/Time$$serializer;->INSTANCE:Lcom/google/firebase/sessions/Time$$serializer;

    .line 7
    .line 8
    new-instance v1, Lta/w0;

    .line 9
    .line 10
    const-string v2, "com.google.firebase.sessions.Time"

    .line 11
    .line 12
    const/4 v3, 0x3

    .line 13
    invoke-direct {v1, v2, v0, v3}, Lta/w0;-><init>(Ljava/lang/String;Lta/z;I)V

    .line 14
    .line 15
    .line 16
    const-string v0, "ms"

    .line 17
    .line 18
    const/4 v2, 0x0

    .line 19
    invoke-virtual {v1, v0, v2}, Lta/w0;->j(Ljava/lang/String;Z)V

    .line 20
    .line 21
    .line 22
    const-string v0, "us"

    .line 23
    .line 24
    const/4 v2, 0x1

    .line 25
    invoke-virtual {v1, v0, v2}, Lta/w0;->j(Ljava/lang/String;Z)V

    .line 26
    .line 27
    .line 28
    const-string v0, "seconds"

    .line 29
    .line 30
    invoke-virtual {v1, v0, v2}, Lta/w0;->j(Ljava/lang/String;Z)V

    .line 31
    .line 32
    .line 33
    sput-object v1, Lcom/google/firebase/sessions/Time$$serializer;->descriptor:Lra/p;

    .line 34
    .line 35
    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final childSerializers()[Lpa/b;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()[",
            "Lpa/b;"
        }
    .end annotation

    .line 1
    const/4 v0, 0x3

    .line 2
    new-array v0, v0, [Lpa/b;

    .line 3
    .line 4
    sget-object v1, Lta/k0;->a:Lta/k0;

    .line 5
    .line 6
    const/4 v2, 0x0

    .line 7
    aput-object v1, v0, v2

    .line 8
    .line 9
    const/4 v2, 0x1

    .line 10
    aput-object v1, v0, v2

    .line 11
    .line 12
    const/4 v2, 0x2

    .line 13
    aput-object v1, v0, v2

    .line 14
    .line 15
    return-object v0
.end method

.method public final deserialize(Lsa/e;)Lcom/google/firebase/sessions/Time;
    .locals 22

    move-object/from16 v0, p1

    const-string v1, "decoder"

    invoke-static {v0, v1}, Lkotlin/jvm/internal/s;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    sget-object v1, Lcom/google/firebase/sessions/Time$$serializer;->descriptor:Lra/p;

    invoke-interface {v0, v1}, Lsa/e;->beginStructure(Lra/p;)Lsa/c;

    move-result-object v0

    invoke-interface {v0}, Lsa/c;->decodeSequentially()Z

    move-result v2

    const/4 v3, 0x2

    const/4 v4, 0x1

    const/4 v5, 0x0

    if-eqz v2, :cond_0

    invoke-interface {v0, v1, v5}, Lsa/c;->decodeLongElement(Lra/p;I)J

    move-result-wide v5

    invoke-interface {v0, v1, v4}, Lsa/c;->decodeLongElement(Lra/p;I)J

    move-result-wide v7

    invoke-interface {v0, v1, v3}, Lsa/c;->decodeLongElement(Lra/p;I)J

    move-result-wide v2

    const/4 v4, 0x7

    move-wide/from16 v19, v2

    move v14, v4

    move-wide v15, v5

    move-wide/from16 v17, v7

    goto :goto_1

    :cond_0
    const-wide/16 v6, 0x0

    move v12, v4

    move v2, v5

    move-wide v8, v6

    move-wide v10, v8

    :goto_0
    if-eqz v12, :cond_5

    invoke-interface {v0, v1}, Lsa/c;->decodeElementIndex(Lra/p;)I

    move-result v13

    const/4 v14, -0x1

    if-eq v13, v14, :cond_4

    if-eqz v13, :cond_3

    if-eq v13, v4, :cond_2

    if-ne v13, v3, :cond_1

    invoke-interface {v0, v1, v3}, Lsa/c;->decodeLongElement(Lra/p;I)J

    move-result-wide v6

    or-int/lit8 v2, v2, 0x4

    goto :goto_0

    :cond_1
    new-instance v0, Lpa/j;

    invoke-direct {v0, v13}, Lpa/j;-><init>(I)V

    throw v0

    :cond_2
    invoke-interface {v0, v1, v4}, Lsa/c;->decodeLongElement(Lra/p;I)J

    move-result-wide v10

    or-int/lit8 v2, v2, 0x2

    goto :goto_0

    :cond_3
    invoke-interface {v0, v1, v5}, Lsa/c;->decodeLongElement(Lra/p;I)J

    move-result-wide v8

    or-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_4
    move v12, v5

    goto :goto_0

    :cond_5
    move v14, v2

    move-wide/from16 v19, v6

    move-wide v15, v8

    move-wide/from16 v17, v10

    :goto_1
    invoke-interface {v0, v1}, Lsa/c;->endStructure(Lra/p;)V

    new-instance v13, Lcom/google/firebase/sessions/Time;

    const/16 v21, 0x0

    invoke-direct/range {v13 .. v21}, Lcom/google/firebase/sessions/Time;-><init>(IJJJLta/e1;)V

    return-object v13
.end method

.method public bridge synthetic deserialize(Lsa/e;)Ljava/lang/Object;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, Lcom/google/firebase/sessions/Time$$serializer;->deserialize(Lsa/e;)Lcom/google/firebase/sessions/Time;

    move-result-object p1

    return-object p1
.end method

.method public final getDescriptor()Lra/p;
    .locals 1

    .line 1
    sget-object v0, Lcom/google/firebase/sessions/Time$$serializer;->descriptor:Lra/p;

    .line 2
    .line 3
    return-object v0
.end method

.method public final serialize(Lsa/f;Lcom/google/firebase/sessions/Time;)V
    .locals 1

    const-string v0, "encoder"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/s;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "value"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/s;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    sget-object v0, Lcom/google/firebase/sessions/Time$$serializer;->descriptor:Lra/p;

    invoke-interface {p1, v0}, Lsa/f;->beginStructure(Lra/p;)Lsa/d;

    move-result-object p1

    invoke-static {p2, p1, v0}, Lcom/google/firebase/sessions/Time;->write$Self$com_google_firebase_firebase_sessions(Lcom/google/firebase/sessions/Time;Lsa/d;Lra/p;)V

    invoke-interface {p1, v0}, Lsa/d;->endStructure(Lra/p;)V

    return-void
.end method

.method public bridge synthetic serialize(Lsa/f;Ljava/lang/Object;)V
    .locals 0

    .line 2
    check-cast p2, Lcom/google/firebase/sessions/Time;

    invoke-virtual {p0, p1, p2}, Lcom/google/firebase/sessions/Time$$serializer;->serialize(Lsa/f;Lcom/google/firebase/sessions/Time;)V

    return-void
.end method

.method public typeParametersSerializers()[Lpa/b;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()[",
            "Lpa/b;"
        }
    .end annotation

    .line 1
    sget-object v0, Lta/u0;->b:[Lpa/b;

    .line 2
    .line 3
    return-object v0
.end method
