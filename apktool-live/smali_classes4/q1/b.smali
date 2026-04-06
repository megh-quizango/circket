.class public final Lq1/b;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# static fields
.field public static final synthetic e:I


# instance fields
.field public final a:Lq1/h;

.field public final b:Ljava/util/List;

.field public final c:Lq1/c;

.field public final d:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-static {v0}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(Lq1/h;Ljava/util/List;Lq1/c;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lq1/b;->a:Lq1/h;

    .line 5
    .line 6
    iput-object p2, p0, Lq1/b;->b:Ljava/util/List;

    .line 7
    .line 8
    iput-object p3, p0, Lq1/b;->c:Lq1/c;

    .line 9
    .line 10
    iput-object p4, p0, Lq1/b;->d:Ljava/lang/String;

    .line 11
    .line 12
    return-void
.end method
