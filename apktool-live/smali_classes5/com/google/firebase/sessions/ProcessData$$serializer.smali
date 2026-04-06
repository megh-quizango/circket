.class public final synthetic Lcom/google/firebase/sessions/ProcessData$$serializer;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Lta/z;


# annotations
.annotation runtime Ld9/e;
.end annotation

.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/google/firebase/sessions/ProcessData;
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
.field public static final INSTANCE:Lcom/google/firebase/sessions/ProcessData$$serializer;

.field private static final descriptor:Lra/p;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, Lcom/google/firebase/sessions/ProcessData$$serializer;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/google/firebase/sessions/ProcessData$$serializer;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/google/firebase/sessions/ProcessData$$serializer;->INSTANCE:Lcom/google/firebase/sessions/ProcessData$$serializer;

    .line 7
    .line 8
    new-instance v1, Lta/w0;

    .line 9
    .line 10
    const-string v2, "com.google.firebase.sessions.ProcessData"

    .line 11
    .line 12
    const/4 v3, 0x2

    .line 13
    invoke-direct {v1, v2, v0, v3}, Lta/w0;-><init>(Ljava/lang/String;Lta/z;I)V

    .line 14
    .line 15
    .line 16
    const-string v0, "pid"

    .line 17
    .line 18
    const/4 v2, 0x0

    .line 19
    invoke-virtual {v1, v0, v2}, Lta/w0;->j(Ljava/lang/String;Z)V

    .line 20
    .line 21
    .line 22
    const-string v0, "uuid"

    .line 23
    .line 24
    invoke-virtual {v1, v0, v2}, Lta/w0;->j(Ljava/lang/String;Z)V

    .line 25
    .line 26
    .line 27
    sput-object v1, Lcom/google/firebase/sessions/ProcessData$$serializer;->descriptor:Lra/p;

    .line 28
    .line 29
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
    const/4 v0, 0x2

    .line 2
    new-array v0, v0, [Lpa/b;

    .line 3
    .line 4
    sget-object v1, Lta/e0;->a:Lta/e0;

    .line 5
    .line 6
    const/4 v2, 0x0

    .line 7
    aput-object v1, v0, v2

    .line 8
    .line 9
    sget-object v1, Lta/i1;->a:Lta/i1;

    .line 10
    .line 11
    const/4 v2, 0x1

    .line 12
    aput-object v1, v0, v2

    .line 13
    .line 14
    return-object v0
.end method

.method public final deserialize(Lsa/e;)Lcom/google/firebase/sessions/ProcessData;
    .locals 10

    const-string v0, "decoder"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/s;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    sget-object v0, Lcom/google/firebase/sessions/ProcessData$$serializer;->descriptor:Lra/p;

    invoke-interface {p1, v0}, Lsa/e;->beginStructure(Lra/p;)Lsa/c;

    move-result-object p1

    invoke-interface {p1}, Lsa/c;->decodeSequentially()Z

    move-result v1

    const/4 v2, 0x1

    const/4 v3, 0x0

    const/4 v4, 0x0

    if-eqz v1, :cond_0

    invoke-interface {p1, v0, v3}, Lsa/c;->decodeIntElement(Lra/p;I)I

    move-result v1

    invoke-interface {p1, v0, v2}, Lsa/c;->decodeStringElement(Lra/p;I)Ljava/lang/String;

    move-result-object v2

    const/4 v3, 0x3

    goto :goto_1

    :cond_0
    move v7, v2

    move v1, v3

    move v6, v1

    move-object v5, v4

    :goto_0
    if-eqz v7, :cond_4

    invoke-interface {p1, v0}, Lsa/c;->decodeElementIndex(Lra/p;)I

    move-result v8

    const/4 v9, -0x1

    if-eq v8, v9, :cond_3

    if-eqz v8, :cond_2

    if-ne v8, v2, :cond_1

    invoke-interface {p1, v0, v2}, Lsa/c;->decodeStringElement(Lra/p;I)Ljava/lang/String;

    move-result-object v5

    or-int/lit8 v6, v6, 0x2

    goto :goto_0

    :cond_1
    new-instance p1, Lpa/j;

    invoke-direct {p1, v8}, Lpa/j;-><init>(I)V

    throw p1

    :cond_2
    invoke-interface {p1, v0, v3}, Lsa/c;->decodeIntElement(Lra/p;I)I

    move-result v1

    or-int/lit8 v6, v6, 0x1

    goto :goto_0

    :cond_3
    move v7, v3

    goto :goto_0

    :cond_4
    move-object v2, v5

    move v3, v6

    :goto_1
    invoke-interface {p1, v0}, Lsa/c;->endStructure(Lra/p;)V

    new-instance p1, Lcom/google/firebase/sessions/ProcessData;

    invoke-direct {p1, v3, v1, v2, v4}, Lcom/google/firebase/sessions/ProcessData;-><init>(IILjava/lang/String;Lta/e1;)V

    return-object p1
.end method

.method public bridge synthetic deserialize(Lsa/e;)Ljava/lang/Object;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, Lcom/google/firebase/sessions/ProcessData$$serializer;->deserialize(Lsa/e;)Lcom/google/firebase/sessions/ProcessData;

    move-result-object p1

    return-object p1
.end method

.method public final getDescriptor()Lra/p;
    .locals 1

    .line 1
    sget-object v0, Lcom/google/firebase/sessions/ProcessData$$serializer;->descriptor:Lra/p;

    .line 2
    .line 3
    return-object v0
.end method

.method public final serialize(Lsa/f;Lcom/google/firebase/sessions/ProcessData;)V
    .locals 1

    const-string v0, "encoder"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/s;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "value"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/s;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    sget-object v0, Lcom/google/firebase/sessions/ProcessData$$serializer;->descriptor:Lra/p;

    invoke-interface {p1, v0}, Lsa/f;->beginStructure(Lra/p;)Lsa/d;

    move-result-object p1

    invoke-static {p2, p1, v0}, Lcom/google/firebase/sessions/ProcessData;->write$Self$com_google_firebase_firebase_sessions(Lcom/google/firebase/sessions/ProcessData;Lsa/d;Lra/p;)V

    invoke-interface {p1, v0}, Lsa/d;->endStructure(Lra/p;)V

    return-void
.end method

.method public bridge synthetic serialize(Lsa/f;Ljava/lang/Object;)V
    .locals 0

    .line 2
    check-cast p2, Lcom/google/firebase/sessions/ProcessData;

    invoke-virtual {p0, p1, p2}, Lcom/google/firebase/sessions/ProcessData$$serializer;->serialize(Lsa/f;Lcom/google/firebase/sessions/ProcessData;)V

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
