.class public final Lb4/e$a;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lb4/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "a"
.end annotation


# instance fields
.field public volatile f:Ljava/util/concurrent/atomic/AtomicInteger;

.field public final g:Lx3/e;

.field public final synthetic h:Lb4/e;


# direct methods
.method public constructor <init>(Lb4/e;Lx3/e;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lx3/e;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lb4/e$a;->h:Lb4/e;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, Lb4/e$a;->g:Lx3/e;

    new-instance p1, Ljava/util/concurrent/atomic/AtomicInteger;

    const/4 p2, 0x0

    invoke-direct {p1, p2}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>(I)V

    iput-object p1, p0, Lb4/e$a;->f:Ljava/util/concurrent/atomic/AtomicInteger;

    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lb4/e$a;->h:Lb4/e;

    .line 1
    iget-object v0, v0, Lb4/e;->v:Lx3/x;

    .line 2
    iget-object v0, v0, Lx3/x;->b:Lx3/s;

    .line 3
    iget-object v0, v0, Lx3/s;->e:Ljava/lang/String;

    return-object v0
.end method

.method public run()V
    .locals 6

    const-string v0, "OkHttp "

    invoke-static {v0}, Landroidx/activity/result/a;->l(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    iget-object v1, p0, Lb4/e$a;->h:Lb4/e;

    .line 1
    iget-object v1, v1, Lb4/e;->v:Lx3/x;

    .line 2
    iget-object v1, v1, Lx3/x;->b:Lx3/s;

    .line 3
    invoke-virtual {v1}, Lx3/s;->f()Ljava/lang/String;

    move-result-object v1

    .line 4
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    move-result-object v1

    const-string v2, "currentThread"

    invoke-static {v1, v2}, Ls/d;->y(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v1}, Ljava/lang/Thread;->getName()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v0}, Ljava/lang/Thread;->setName(Ljava/lang/String;)V

    :try_start_0
    iget-object v0, p0, Lb4/e$a;->h:Lb4/e;

    .line 5
    iget-object v0, v0, Lb4/e;->h:Lb4/e$c;

    .line 6
    invoke-virtual {v0}, Lj4/b;->h()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_3

    const/4 v0, 0x0

    :try_start_1
    iget-object v3, p0, Lb4/e$a;->h:Lb4/e;

    invoke-virtual {v3}, Lb4/e;->f()Lx3/y;

    move-result-object v0
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    :try_start_2
    iget-object v3, p0, Lb4/e$a;->g:Lx3/e;

    iget-object v4, p0, Lb4/e$a;->h:Lb4/e;

    check-cast v3, Lcom/magicalstory/game2048/b$b;

    .line 7
    iget-object v3, v3, Lcom/magicalstory/game2048/b$b;->a:Lcom/magicalstory/game2048/b$c;

    invoke-interface {v3, v4, v0}, Lcom/magicalstory/game2048/b$c;->b(Lx3/d;Lx3/y;)V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 8
    :try_start_3
    iget-object v0, p0, Lb4/e$a;->h:Lb4/e;

    .line 9
    :goto_0
    iget-object v0, v0, Lb4/e;->u:Lx3/v;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_3

    goto :goto_4

    :catchall_0
    move-exception v0

    const/4 v3, 0x1

    move-object v3, v0

    const/4 v0, 0x1

    goto :goto_1

    :catch_0
    move-exception v0

    const/4 v3, 0x1

    move-object v3, v0

    const/4 v0, 0x1

    goto :goto_2

    :catchall_1
    move-exception v3

    .line 10
    :goto_1
    :try_start_4
    iget-object v4, p0, Lb4/e$a;->h:Lb4/e;

    invoke-virtual {v4}, Lb4/e;->d()V

    if-nez v0, :cond_0

    new-instance v0, Ljava/io/IOException;

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    const-string v5, "canceled due to "

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-direct {v0, v4}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    invoke-static {v0, v3}, Lv2/e;->d(Ljava/lang/Throwable;Ljava/lang/Throwable;)V

    iget-object v4, p0, Lb4/e$a;->g:Lx3/e;

    iget-object v5, p0, Lb4/e$a;->h:Lb4/e;

    check-cast v4, Lcom/magicalstory/game2048/b$b;

    .line 11
    iget-object v4, v4, Lcom/magicalstory/game2048/b$b;->a:Lcom/magicalstory/game2048/b$c;

    invoke-interface {v4, v5, v0}, Lcom/magicalstory/game2048/b$c;->a(Lx3/d;Ljava/io/IOException;)V

    .line 12
    :cond_0
    throw v3

    :catchall_2
    move-exception v0

    goto :goto_5

    :catch_1
    move-exception v3

    :goto_2
    if-eqz v0, :cond_1

    sget-object v0, Lf4/h;->c:Lf4/h$a;

    .line 13
    sget-object v0, Lf4/h;->a:Lf4/h;

    .line 14
    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    const-string v5, "Callback failure for "

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v5, p0, Lb4/e$a;->h:Lb4/e;

    invoke-static {v5}, Lb4/e;->a(Lb4/e;)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    const/4 v5, 0x4

    invoke-virtual {v0, v4, v5, v3}, Lf4/h;->i(Ljava/lang/String;ILjava/lang/Throwable;)V

    goto :goto_3

    :cond_1
    iget-object v0, p0, Lb4/e$a;->g:Lx3/e;

    iget-object v4, p0, Lb4/e$a;->h:Lb4/e;

    check-cast v0, Lcom/magicalstory/game2048/b$b;

    .line 15
    iget-object v0, v0, Lcom/magicalstory/game2048/b$b;->a:Lcom/magicalstory/game2048/b$c;

    invoke-interface {v0, v4, v3}, Lcom/magicalstory/game2048/b$c;->a(Lx3/d;Ljava/io/IOException;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 16
    :goto_3
    :try_start_5
    iget-object v0, p0, Lb4/e$a;->h:Lb4/e;

    goto :goto_0

    .line 17
    :goto_4
    iget-object v0, v0, Lx3/v;->f:Lx3/m;

    .line 18
    invoke-virtual {v0, p0}, Lx3/m;->a(Lb4/e$a;)V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_3

    invoke-virtual {v1, v2}, Ljava/lang/Thread;->setName(Ljava/lang/String;)V

    return-void

    :goto_5
    :try_start_6
    iget-object v3, p0, Lb4/e$a;->h:Lb4/e;

    .line 19
    iget-object v3, v3, Lb4/e;->u:Lx3/v;

    .line 20
    iget-object v3, v3, Lx3/v;->f:Lx3/m;

    .line 21
    invoke-virtual {v3, p0}, Lx3/m;->a(Lb4/e$a;)V

    throw v0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_3

    :catchall_3
    move-exception v0

    invoke-virtual {v1, v2}, Ljava/lang/Thread;->setName(Ljava/lang/String;)V

    throw v0
.end method
