.class public final Le4/f$d$c;
.super La4/a;
.source ""


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Le4/f$d;->n(ZLe4/s;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic e:Le4/f$d;

.field public final synthetic f:Z

.field public final synthetic g:Le4/s;


# direct methods
.method public constructor <init>(Ljava/lang/String;ZLjava/lang/String;ZLe4/f$d;ZLe4/s;)V
    .locals 0

    iput-object p5, p0, Le4/f$d$c;->e:Le4/f$d;

    iput-boolean p6, p0, Le4/f$d$c;->f:Z

    iput-object p7, p0, Le4/f$d$c;->g:Le4/s;

    invoke-direct {p0, p3, p4}, La4/a;-><init>(Ljava/lang/String;Z)V

    return-void
.end method


# virtual methods
.method public a()J
    .locals 21

    move-object/from16 v1, p0

    iget-object v13, v1, Le4/f$d$c;->e:Le4/f$d;

    iget-boolean v9, v1, Le4/f$d$c;->f:Z

    iget-object v10, v1, Le4/f$d$c;->g:Le4/s;

    invoke-static {v13}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    const-string v0, "settings"

    .line 1
    invoke-static {v10, v0}, Ls/d;->z(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v14, Ls3/d;

    invoke-direct {v14}, Ls3/d;-><init>()V

    new-instance v15, Ls3/e;

    invoke-direct {v15}, Ls3/e;-><init>()V

    new-instance v0, Ls3/e;

    invoke-direct {v0}, Ls3/e;-><init>()V

    iget-object v2, v13, Le4/f$d;->g:Le4/f;

    .line 2
    iget-object v12, v2, Le4/f;->E:Le4/p;

    .line 3
    monitor-enter v12

    :try_start_0
    iget-object v11, v13, Le4/f$d;->g:Le4/f;

    monitor-enter v11
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_4

    :try_start_1
    iget-object v2, v13, Le4/f$d;->g:Le4/f;

    .line 4
    iget-object v2, v2, Le4/f;->y:Le4/s;

    if-eqz v9, :cond_0

    move-object v3, v10

    goto :goto_0

    .line 5
    :cond_0
    new-instance v3, Le4/s;

    invoke-direct {v3}, Le4/s;-><init>()V

    invoke-virtual {v3, v2}, Le4/s;->b(Le4/s;)V

    invoke-virtual {v3, v10}, Le4/s;->b(Le4/s;)V

    :goto_0
    iput-object v3, v0, Ls3/e;->f:Ljava/lang/Object;

    invoke-virtual {v3}, Le4/s;->a()I

    move-result v3

    int-to-long v3, v3

    invoke-virtual {v2}, Le4/s;->a()I

    move-result v2

    int-to-long v5, v2

    sub-long/2addr v3, v5

    iput-wide v3, v14, Ls3/d;->f:J

    const-wide/16 v7, 0x0

    const/4 v6, 0x0

    cmp-long v2, v3, v7

    if-eqz v2, :cond_3

    iget-object v2, v13, Le4/f$d;->g:Le4/f;

    .line 6
    iget-object v2, v2, Le4/f;->h:Ljava/util/Map;

    .line 7
    invoke-interface {v2}, Ljava/util/Map;->isEmpty()Z

    move-result v2

    if-eqz v2, :cond_1

    goto :goto_1

    :cond_1
    iget-object v2, v13, Le4/f$d;->g:Le4/f;

    .line 8
    iget-object v2, v2, Le4/f;->h:Ljava/util/Map;

    .line 9
    invoke-interface {v2}, Ljava/util/Map;->values()Ljava/util/Collection;

    move-result-object v2

    new-array v3, v6, [Le4/o;

    invoke-interface {v2, v3}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object v2

    if-eqz v2, :cond_2

    check-cast v2, [Le4/o;

    goto :goto_2

    :cond_2
    new-instance v0, Ljava/lang/NullPointerException;

    const-string v2, "null cannot be cast to non-null type kotlin.Array<T>"

    invoke-direct {v0, v2}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_3
    :goto_1
    const/4 v2, 0x0

    :goto_2
    iput-object v2, v15, Ls3/e;->f:Ljava/lang/Object;

    iget-object v2, v13, Le4/f$d;->g:Le4/f;

    iget-object v3, v0, Ls3/e;->f:Ljava/lang/Object;

    check-cast v3, Le4/s;

    invoke-static {v2}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    const-string v4, "<set-?>"

    .line 10
    invoke-static {v3, v4}, Ls/d;->z(Ljava/lang/Object;Ljava/lang/String;)V

    iput-object v3, v2, Le4/f;->y:Le4/s;

    .line 11
    iget-object v2, v13, Le4/f$d;->g:Le4/f;

    .line 12
    iget-object v5, v2, Le4/f;->p:La4/c;

    .line 13
    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v3, v13, Le4/f$d;->g:Le4/f;

    .line 14
    iget-object v3, v3, Le4/f;->i:Ljava/lang/String;

    .line 15
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v3, " onSettings"

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v16

    const/16 v17, 0x1

    new-instance v4, Le4/g;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_2

    move-object v2, v4

    move-object/from16 v3, v16

    move-object/from16 v18, v4

    move/from16 v4, v17

    move-object/from16 v19, v5

    move-object/from16 v5, v16

    const/16 v16, 0x0

    move/from16 v6, v17

    move-object v7, v13

    move-object v8, v0

    move-object/from16 v17, v11

    move-object v11, v14

    move-object/from16 v20, v12

    move-object v12, v15

    :try_start_2
    invoke-direct/range {v2 .. v12}, Le4/g;-><init>(Ljava/lang/String;ZLjava/lang/String;ZLe4/f$d;Ls3/e;ZLe4/s;Ls3/d;Ls3/e;)V

    move-object/from16 v3, v18

    move-object/from16 v2, v19

    const-wide/16 v4, 0x0

    invoke-virtual {v2, v3, v4, v5}, La4/c;->c(La4/a;J)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    :try_start_3
    monitor-exit v17
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_3

    :try_start_4
    iget-object v2, v13, Le4/f$d;->g:Le4/f;

    .line 16
    iget-object v2, v2, Le4/f;->E:Le4/p;

    .line 17
    iget-object v0, v0, Ls3/e;->f:Ljava/lang/Object;

    check-cast v0, Le4/s;

    invoke-virtual {v2, v0}, Le4/p;->y(Le4/s;)V
    :try_end_4
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_0
    .catchall {:try_start_4 .. :try_end_4} :catchall_3

    goto :goto_3

    :catch_0
    move-exception v0

    :try_start_5
    iget-object v2, v13, Le4/f$d;->g:Le4/f;

    .line 18
    sget-object v3, Le4/b;->h:Le4/b;

    invoke-virtual {v2, v3, v3, v0}, Le4/f;->y(Le4/b;Le4/b;Ljava/io/IOException;)V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_3

    .line 19
    :goto_3
    monitor-exit v20

    iget-object v0, v15, Ls3/e;->f:Ljava/lang/Object;

    check-cast v0, [Le4/o;

    if-eqz v0, :cond_5

    invoke-static {v0}, Ls/d;->x(Ljava/lang/Object;)V

    array-length v2, v0

    const/4 v6, 0x0

    :goto_4
    if-ge v6, v2, :cond_5

    aget-object v3, v0, v6

    monitor-enter v3

    :try_start_6
    iget-wide v7, v14, Ls3/d;->f:J

    .line 20
    iget-wide v9, v3, Le4/o;->d:J

    add-long/2addr v9, v7

    iput-wide v9, v3, Le4/o;->d:J

    cmp-long v9, v7, v4

    if-lez v9, :cond_4

    invoke-virtual {v3}, Ljava/lang/Object;->notifyAll()V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    .line 21
    :cond_4
    monitor-exit v3

    add-int/lit8 v6, v6, 0x1

    goto :goto_4

    :catchall_0
    move-exception v0

    monitor-exit v3

    throw v0

    :cond_5
    const-wide/16 v2, -0x1

    return-wide v2

    :catchall_1
    move-exception v0

    goto :goto_5

    :catchall_2
    move-exception v0

    move-object/from16 v17, v11

    move-object/from16 v20, v12

    :goto_5
    :try_start_7
    monitor-exit v17

    throw v0
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_3

    :catchall_3
    move-exception v0

    goto :goto_6

    :catchall_4
    move-exception v0

    move-object/from16 v20, v12

    :goto_6
    monitor-exit v20

    throw v0
.end method
