.class public final Lb4/j$a;
.super La4/a;
.source ""


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lb4/j;-><init>(La4/d;IJLjava/util/concurrent/TimeUnit;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic e:Lb4/j;


# direct methods
.method public constructor <init>(Lb4/j;Ljava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lb4/j$a;->e:Lb4/j;

    const/4 p1, 0x1

    .line 1
    invoke-direct {p0, p2, p1}, La4/a;-><init>(Ljava/lang/String;Z)V

    return-void
.end method


# virtual methods
.method public a()J
    .locals 13

    iget-object v0, p0, Lb4/j$a;->e:Lb4/j;

    invoke-static {}, Ljava/lang/System;->nanoTime()J

    move-result-wide v1

    .line 1
    iget-object v3, v0, Lb4/j;->d:Ljava/util/concurrent/ConcurrentLinkedQueue;

    invoke-virtual {v3}, Ljava/util/concurrent/ConcurrentLinkedQueue;->iterator()Ljava/util/Iterator;

    move-result-object v3

    const/4 v4, 0x0

    const-wide/high16 v5, -0x8000000000000000L

    const/4 v7, 0x0

    const/4 v8, 0x0

    :goto_0
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v9

    if-eqz v9, :cond_2

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Lb4/i;

    const-string v10, "connection"

    invoke-static {v9, v10}, Ls/d;->y(Ljava/lang/Object;Ljava/lang/String;)V

    monitor-enter v9

    :try_start_0
    invoke-virtual {v0, v9, v1, v2}, Lb4/j;->b(Lb4/i;J)I

    move-result v10

    if-lez v10, :cond_0

    add-int/lit8 v8, v8, 0x1

    goto :goto_1

    :cond_0
    add-int/lit8 v7, v7, 0x1

    .line 2
    iget-wide v10, v9, Lb4/i;->p:J
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    sub-long v10, v1, v10

    cmp-long v12, v10, v5

    if-lez v12, :cond_1

    move-object v4, v9

    move-wide v5, v10

    .line 3
    :cond_1
    :goto_1
    monitor-exit v9

    goto :goto_0

    :catchall_0
    move-exception v0

    monitor-exit v9

    throw v0

    :cond_2
    iget-wide v9, v0, Lb4/j;->a:J

    cmp-long v3, v5, v9

    if-gez v3, :cond_6

    iget v3, v0, Lb4/j;->e:I

    if-le v7, v3, :cond_3

    goto :goto_2

    :cond_3
    if-lez v7, :cond_4

    sub-long/2addr v9, v5

    goto :goto_4

    :cond_4
    if-lez v8, :cond_5

    goto :goto_4

    :cond_5
    const-wide/16 v9, -0x1

    goto :goto_4

    :cond_6
    :goto_2
    invoke-static {v4}, Ls/d;->x(Ljava/lang/Object;)V

    monitor-enter v4

    .line 4
    :try_start_1
    iget-object v3, v4, Lb4/i;->o:Ljava/util/List;

    .line 5
    invoke-interface {v3}, Ljava/util/Collection;->isEmpty()Z

    move-result v3
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    const/4 v7, 0x1

    xor-int/2addr v3, v7

    const-wide/16 v9, 0x0

    if-eqz v3, :cond_7

    :goto_3
    monitor-exit v4

    goto :goto_4

    .line 6
    :cond_7
    :try_start_2
    iget-wide v11, v4, Lb4/i;->p:J

    add-long/2addr v11, v5

    cmp-long v3, v11, v1

    if-eqz v3, :cond_8

    goto :goto_3

    .line 7
    :cond_8
    iput-boolean v7, v4, Lb4/i;->i:Z

    .line 8
    iget-object v1, v0, Lb4/j;->d:Ljava/util/concurrent/ConcurrentLinkedQueue;

    invoke-virtual {v1, v4}, Ljava/util/concurrent/ConcurrentLinkedQueue;->remove(Ljava/lang/Object;)Z
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    monitor-exit v4

    .line 9
    iget-object v1, v4, Lb4/i;->c:Ljava/net/Socket;

    invoke-static {v1}, Ls/d;->x(Ljava/lang/Object;)V

    .line 10
    invoke-static {v1}, Ly3/c;->e(Ljava/net/Socket;)V

    iget-object v1, v0, Lb4/j;->d:Ljava/util/concurrent/ConcurrentLinkedQueue;

    invoke-virtual {v1}, Ljava/util/concurrent/ConcurrentLinkedQueue;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_9

    iget-object v0, v0, Lb4/j;->b:La4/c;

    invoke-virtual {v0}, La4/c;->a()V

    :cond_9
    :goto_4
    return-wide v9

    :catchall_1
    move-exception v0

    monitor-exit v4

    throw v0
.end method
