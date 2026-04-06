.class public final synthetic Landroidx/room/e;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic j:I

.field public final synthetic k:Landroidx/room/QueryInterceptorDatabase;

.field public final synthetic l:Landroidx/sqlite/db/SupportSQLiteQuery;

.field public final synthetic m:Landroidx/room/QueryInterceptorProgram;


# direct methods
.method public synthetic constructor <init>(Landroidx/room/QueryInterceptorDatabase;Landroidx/sqlite/db/SupportSQLiteQuery;Landroidx/room/QueryInterceptorProgram;I)V
    .locals 0

    .line 1
    iput p4, p0, Landroidx/room/e;->j:I

    .line 2
    .line 3
    iput-object p1, p0, Landroidx/room/e;->k:Landroidx/room/QueryInterceptorDatabase;

    .line 4
    .line 5
    iput-object p2, p0, Landroidx/room/e;->l:Landroidx/sqlite/db/SupportSQLiteQuery;

    .line 6
    .line 7
    iput-object p3, p0, Landroidx/room/e;->m:Landroidx/room/QueryInterceptorProgram;

    .line 8
    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    .line 1
    iget v0, p0, Landroidx/room/e;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Landroidx/room/e;->l:Landroidx/sqlite/db/SupportSQLiteQuery;

    .line 7
    .line 8
    iget-object v1, p0, Landroidx/room/e;->m:Landroidx/room/QueryInterceptorProgram;

    .line 9
    .line 10
    iget-object v2, p0, Landroidx/room/e;->k:Landroidx/room/QueryInterceptorDatabase;

    .line 11
    .line 12
    invoke-static {v2, v0, v1}, Landroidx/room/QueryInterceptorDatabase;->l(Landroidx/room/QueryInterceptorDatabase;Landroidx/sqlite/db/SupportSQLiteQuery;Landroidx/room/QueryInterceptorProgram;)V

    .line 13
    .line 14
    .line 15
    return-void

    .line 16
    :pswitch_0
    iget-object v0, p0, Landroidx/room/e;->l:Landroidx/sqlite/db/SupportSQLiteQuery;

    .line 17
    .line 18
    iget-object v1, p0, Landroidx/room/e;->m:Landroidx/room/QueryInterceptorProgram;

    .line 19
    .line 20
    iget-object v2, p0, Landroidx/room/e;->k:Landroidx/room/QueryInterceptorDatabase;

    .line 21
    .line 22
    invoke-static {v2, v0, v1}, Landroidx/room/QueryInterceptorDatabase;->k(Landroidx/room/QueryInterceptorDatabase;Landroidx/sqlite/db/SupportSQLiteQuery;Landroidx/room/QueryInterceptorProgram;)V

    .line 23
    .line 24
    .line 25
    return-void

    .line 26
    nop

    .line 27
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
