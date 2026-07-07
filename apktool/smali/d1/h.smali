.class public Ld1/h;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ld1/f$a;
.implements Ljava/lang/Runnable;
.implements Ljava/lang/Comparable;
.implements Ly1/a$d;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Ld1/h$d;,
        Ld1/h$a;,
        Ld1/h$c;,
        Ld1/h$e;,
        Ld1/h$b;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<R:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Ld1/f$a;",
        "Ljava/lang/Runnable;",
        "Ljava/lang/Comparable<",
        "Ld1/h<",
        "*>;>;",
        "Ly1/a$d;"
    }
.end annotation


# instance fields
.field public A:Ljava/lang/Thread;

.field public B:La1/h;

.field public C:La1/h;

.field public D:Ljava/lang/Object;

.field public E:La1/a;

.field public F:Lb1/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lb1/c<",
            "*>;"
        }
    .end annotation
.end field

.field public volatile G:Ld1/f;

.field public volatile H:Z

.field public volatile I:Z

.field public final f:Ld1/g;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ld1/g<",
            "TR;>;"
        }
    .end annotation
.end field

.field public final g:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/Throwable;",
            ">;"
        }
    .end annotation
.end field

.field public final h:Ly1/d;

.field public final i:Ld1/h$d;

.field public final j:Lf0/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lf0/c<",
            "Ld1/h<",
            "*>;>;"
        }
    .end annotation
.end field

.field public final k:Ld1/h$c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ld1/h$c<",
            "*>;"
        }
    .end annotation
.end field

.field public final l:Ld1/h$e;

.field public m:Lx0/e;

.field public n:La1/h;

.field public o:Lx0/f;

.field public p:Ld1/n;

.field public q:I

.field public r:I

.field public s:Ld1/j;

.field public t:La1/j;

.field public u:Ld1/h$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ld1/h$a<",
            "TR;>;"
        }
    .end annotation
.end field

.field public v:I

.field public w:I

.field public x:I

.field public y:J

.field public z:Z


# direct methods
.method public constructor <init>(Ld1/h$d;Lf0/c;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ld1/h$d;",
            "Lf0/c<",
            "Ld1/h<",
            "*>;>;)V"
        }
    .end annotation

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ld1/g;

    invoke-direct {v0}, Ld1/g;-><init>()V

    iput-object v0, p0, Ld1/h;->f:Ld1/g;

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Ld1/h;->g:Ljava/util/List;

    .line 1
    new-instance v0, Ly1/d$b;

    invoke-direct {v0}, Ly1/d$b;-><init>()V

    .line 2
    iput-object v0, p0, Ld1/h;->h:Ly1/d;

    new-instance v0, Ld1/h$c;

    invoke-direct {v0}, Ld1/h$c;-><init>()V

    iput-object v0, p0, Ld1/h;->k:Ld1/h$c;

    new-instance v0, Ld1/h$e;

    invoke-direct {v0}, Ld1/h$e;-><init>()V

    iput-object v0, p0, Ld1/h;->l:Ld1/h$e;

    iput-object p1, p0, Ld1/h;->i:Ld1/h$d;

    iput-object p2, p0, Ld1/h;->j:Lf0/c;

    return-void
.end method


# virtual methods
.method public final a(Lb1/c;Ljava/lang/Object;La1/a;)Ld1/t;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<Data:",
            "Ljava/lang/Object;",
            ">(",
            "Lb1/c<",
            "*>;TData;",
            "La1/a;",
            ")",
            "Ld1/t<",
            "TR;>;"
        }
    .end annotation

    const/4 v0, 0x0

    if-nez p2, :cond_0

    invoke-interface {p1}, Lb1/c;->b()V

    return-object v0

    :cond_0
    :try_start_0
    sget v1, Lx1/d;->b:I

    .line 1
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtimeNanos()J

    move-result-wide v1

    .line 2
    invoke-virtual {p0, p2, p3}, Ld1/h;->e(Ljava/lang/Object;La1/a;)Ld1/t;

    move-result-object p2

    const-string p3, "DecodeJob"

    const/4 v3, 0x2

    invoke-static {p3, v3}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    move-result p3

    if-eqz p3, :cond_1

    new-instance p3, Ljava/lang/StringBuilder;

    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "Decoded result "

    invoke-virtual {p3, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p3

    .line 3
    invoke-virtual {p0, p3, v1, v2, v0}, Ld1/h;->j(Ljava/lang/String;JLjava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 4
    :cond_1
    invoke-interface {p1}, Lb1/c;->b()V

    return-object p2

    :catchall_0
    move-exception p2

    invoke-interface {p1}, Lb1/c;->b()V

    throw p2
.end method

.method public b()V
    .locals 1

    const/4 v0, 0x2

    iput v0, p0, Ld1/h;->x:I

    iget-object v0, p0, Ld1/h;->u:Ld1/h$a;

    check-cast v0, Ld1/l;

    invoke-virtual {v0, p0}, Ld1/l;->c(Ld1/h;)V

    return-void
.end method

.method public c(La1/h;Ljava/lang/Exception;Lb1/c;La1/a;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "La1/h;",
            "Ljava/lang/Exception;",
            "Lb1/c<",
            "*>;",
            "La1/a;",
            ")V"
        }
    .end annotation

    invoke-interface {p3}, Lb1/c;->b()V

    new-instance v0, Ld1/p;

    const-string v1, "Fetching data failed"

    invoke-direct {v0, v1, p2}, Ld1/p;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    invoke-interface {p3}, Lb1/c;->a()Ljava/lang/Class;

    move-result-object p2

    .line 1
    iput-object p1, v0, Ld1/p;->g:La1/h;

    iput-object p4, v0, Ld1/p;->h:La1/a;

    iput-object p2, v0, Ld1/p;->i:Ljava/lang/Class;

    .line 2
    iget-object p1, p0, Ld1/h;->g:Ljava/util/List;

    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    move-result-object p1

    iget-object p2, p0, Ld1/h;->A:Ljava/lang/Thread;

    if-eq p1, p2, :cond_0

    const/4 p1, 0x2

    iput p1, p0, Ld1/h;->x:I

    iget-object p1, p0, Ld1/h;->u:Ld1/h$a;

    check-cast p1, Ld1/l;

    invoke-virtual {p1, p0}, Ld1/l;->c(Ld1/h;)V

    goto :goto_0

    :cond_0
    invoke-virtual {p0}, Ld1/h;->m()V

    :goto_0
    return-void
.end method

.method public compareTo(Ljava/lang/Object;)I
    .locals 2

    check-cast p1, Ld1/h;

    .line 1
    iget-object v0, p0, Ld1/h;->o:Lx0/f;

    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    iget-object v1, p1, Ld1/h;->o:Lx0/f;

    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    move-result v1

    sub-int/2addr v0, v1

    if-nez v0, :cond_0

    .line 2
    iget v0, p0, Ld1/h;->v:I

    iget p1, p1, Ld1/h;->v:I

    sub-int/2addr v0, p1

    :cond_0
    return v0
.end method

.method public d(La1/h;Ljava/lang/Object;Lb1/c;La1/a;La1/h;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "La1/h;",
            "Ljava/lang/Object;",
            "Lb1/c<",
            "*>;",
            "La1/a;",
            "La1/h;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Ld1/h;->B:La1/h;

    iput-object p2, p0, Ld1/h;->D:Ljava/lang/Object;

    iput-object p3, p0, Ld1/h;->F:Lb1/c;

    iput-object p4, p0, Ld1/h;->E:La1/a;

    iput-object p5, p0, Ld1/h;->C:La1/h;

    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    move-result-object p1

    iget-object p2, p0, Ld1/h;->A:Ljava/lang/Thread;

    if-eq p1, p2, :cond_0

    const/4 p1, 0x3

    iput p1, p0, Ld1/h;->x:I

    iget-object p1, p0, Ld1/h;->u:Ld1/h$a;

    check-cast p1, Ld1/l;

    invoke-virtual {p1, p0}, Ld1/l;->c(Ld1/h;)V

    goto :goto_0

    :cond_0
    sget p1, Lc0/b;->a:I

    const-string p1, "DecodeJob.decodeFromRetrievedData"

    .line 1
    invoke-static {p1}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V

    .line 2
    :try_start_0
    invoke-virtual {p0}, Ld1/h;->f()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 3
    invoke-static {}, Landroid/os/Trace;->endSection()V

    :goto_0
    return-void

    :catchall_0
    move-exception p1

    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 4
    throw p1
.end method

.method public final e(Ljava/lang/Object;La1/a;)Ld1/t;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<Data:",
            "Ljava/lang/Object;",
            ">(TData;",
            "La1/a;",
            ")",
            "Ld1/t<",
            "TR;>;"
        }
    .end annotation

    iget-object v0, p0, Ld1/h;->f:Ld1/g;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v1

    invoke-virtual {v0, v1}, Ld1/g;->d(Ljava/lang/Class;)Ld1/r;

    move-result-object v2

    .line 1
    iget-object v0, p0, Ld1/h;->t:La1/j;

    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v3, 0x1a

    if-ge v1, v3, :cond_0

    goto :goto_0

    :cond_0
    sget-object v1, Lk1/j;->i:La1/i;

    invoke-virtual {v0, v1}, La1/j;->c(La1/i;)Ljava/lang/Object;

    move-result-object v3

    if-eqz v3, :cond_1

    goto :goto_0

    :cond_1
    sget-object v3, La1/a;->i:La1/a;

    if-eq p2, v3, :cond_3

    iget-object v3, p0, Ld1/h;->f:Ld1/g;

    .line 2
    iget-boolean v3, v3, Ld1/g;->r:Z

    if-eqz v3, :cond_2

    goto :goto_1

    :cond_2
    :goto_0
    move-object v4, v0

    goto :goto_2

    .line 3
    :cond_3
    :goto_1
    new-instance v0, La1/j;

    invoke-direct {v0}, La1/j;-><init>()V

    iget-object v3, p0, Ld1/h;->t:La1/j;

    invoke-virtual {v0, v3}, La1/j;->d(La1/j;)V

    sget-object v3, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 4
    iget-object v4, v0, La1/j;->b:Ln/a;

    invoke-virtual {v4, v1, v3}, Ln/g;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_0

    .line 5
    :goto_2
    iget-object v0, p0, Ld1/h;->m:Lx0/e;

    .line 6
    iget-object v0, v0, Lx0/e;->b:Lx0/g;

    .line 7
    iget-object v0, v0, Lx0/g;->e:Lb1/e;

    .line 8
    monitor-enter v0

    :try_start_0
    iget-object v1, v0, Lb1/e;->a:Ljava/util/Map;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v3

    invoke-interface {v1, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lb1/d$a;

    if-nez v1, :cond_5

    iget-object v3, v0, Lb1/e;->a:Ljava/util/Map;

    invoke-interface {v3}, Ljava/util/Map;->values()Ljava/util/Collection;

    move-result-object v3

    invoke-interface {v3}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :cond_4
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_5

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lb1/d$a;

    invoke-interface {v5}, Lb1/d$a;->a()Ljava/lang/Class;

    move-result-object v6

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v7

    invoke-virtual {v6, v7}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    move-result v6

    if-eqz v6, :cond_4

    move-object v1, v5

    :cond_5
    if-nez v1, :cond_6

    sget-object v1, Lb1/e;->b:Lb1/d$a;

    :cond_6
    invoke-interface {v1, p1}, Lb1/d$a;->b(Ljava/lang/Object;)Lb1/d;

    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    monitor-exit v0

    .line 9
    :try_start_1
    iget v5, p0, Ld1/h;->q:I

    iget v6, p0, Ld1/h;->r:I

    new-instance v7, Ld1/h$b;

    invoke-direct {v7, p0, p2}, Ld1/h$b;-><init>(Ld1/h;La1/a;)V

    move-object v3, p1

    invoke-virtual/range {v2 .. v7}, Ld1/r;->a(Lb1/d;La1/j;IILd1/i$a;)Ld1/t;

    move-result-object p2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    invoke-interface {p1}, Lb1/d;->b()V

    return-object p2

    :catchall_0
    move-exception p2

    invoke-interface {p1}, Lb1/d;->b()V

    throw p2

    :catchall_1
    move-exception p1

    .line 10
    monitor-exit v0

    throw p1
.end method

.method public final f()V
    .locals 6

    const-string v0, "DecodeJob"

    const/4 v1, 0x2

    invoke-static {v0, v1}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    move-result v0

    if-eqz v0, :cond_0

    const-string v0, "Retrieved data"

    iget-wide v1, p0, Ld1/h;->y:J

    const-string v3, "data: "

    invoke-static {v3}, Landroidx/activity/result/a;->l(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    iget-object v4, p0, Ld1/h;->D:Ljava/lang/Object;

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v4, ", cache key: "

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v4, p0, Ld1/h;->B:La1/h;

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v4, ", fetcher: "

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v4, p0, Ld1/h;->F:Lb1/c;

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {p0, v0, v1, v2, v3}, Ld1/h;->j(Ljava/lang/String;JLjava/lang/String;)V

    :cond_0
    const/4 v0, 0x0

    :try_start_0
    iget-object v1, p0, Ld1/h;->F:Lb1/c;

    iget-object v2, p0, Ld1/h;->D:Ljava/lang/Object;

    iget-object v3, p0, Ld1/h;->E:La1/a;

    invoke-virtual {p0, v1, v2, v3}, Ld1/h;->a(Lb1/c;Ljava/lang/Object;La1/a;)Ld1/t;

    move-result-object v1
    :try_end_0
    .catch Ld1/p; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v1

    iget-object v2, p0, Ld1/h;->C:La1/h;

    iget-object v3, p0, Ld1/h;->E:La1/a;

    .line 1
    iput-object v2, v1, Ld1/p;->g:La1/h;

    iput-object v3, v1, Ld1/p;->h:La1/a;

    iput-object v0, v1, Ld1/p;->i:Ljava/lang/Class;

    .line 2
    iget-object v2, p0, Ld1/h;->g:Ljava/util/List;

    invoke-interface {v2, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    move-object v1, v0

    :goto_0
    if-eqz v1, :cond_8

    iget-object v2, p0, Ld1/h;->E:La1/a;

    .line 3
    instance-of v3, v1, Ld1/q;

    if-eqz v3, :cond_1

    move-object v3, v1

    check-cast v3, Ld1/q;

    invoke-interface {v3}, Ld1/q;->b()V

    :cond_1
    iget-object v3, p0, Ld1/h;->k:Ld1/h$c;

    .line 4
    iget-object v3, v3, Ld1/h$c;->c:Ld1/s;

    const/4 v4, 0x0

    const/4 v5, 0x1

    if-eqz v3, :cond_2

    const/4 v3, 0x1

    goto :goto_1

    :cond_2
    const/4 v3, 0x0

    :goto_1
    if-eqz v3, :cond_3

    .line 5
    invoke-static {v1}, Ld1/s;->b(Ld1/t;)Ld1/s;

    move-result-object v0

    move-object v1, v0

    .line 6
    :cond_3
    invoke-virtual {p0}, Ld1/h;->o()V

    iget-object v3, p0, Ld1/h;->u:Ld1/h$a;

    check-cast v3, Ld1/l;

    .line 7
    iput-object v1, v3, Ld1/l;->t:Ld1/t;

    iput-object v2, v3, Ld1/l;->u:La1/a;

    sget-object v1, Ld1/l;->D:Landroid/os/Handler;

    invoke-virtual {v1, v5, v3}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    move-result-object v1

    invoke-virtual {v1}, Landroid/os/Message;->sendToTarget()V

    const/4 v1, 0x5

    .line 8
    iput v1, p0, Ld1/h;->w:I

    :try_start_1
    iget-object v1, p0, Ld1/h;->k:Ld1/h$c;

    .line 9
    iget-object v2, v1, Ld1/h$c;->c:Ld1/s;

    if-eqz v2, :cond_4

    const/4 v2, 0x1

    goto :goto_2

    :cond_4
    const/4 v2, 0x0

    :goto_2
    if-eqz v2, :cond_5

    .line 10
    iget-object v2, p0, Ld1/h;->i:Ld1/h$d;

    iget-object v3, p0, Ld1/h;->t:La1/j;

    invoke-virtual {v1, v2, v3}, Ld1/h$c;->a(Ld1/h$d;La1/j;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    :cond_5
    if-eqz v0, :cond_6

    invoke-virtual {v0}, Ld1/s;->f()V

    .line 11
    :cond_6
    iget-object v0, p0, Ld1/h;->l:Ld1/h$e;

    .line 12
    monitor-enter v0

    :try_start_2
    iput-boolean v5, v0, Ld1/h$e;->b:Z

    invoke-virtual {v0, v4}, Ld1/h$e;->a(Z)Z

    move-result v1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    monitor-exit v0

    if-eqz v1, :cond_9

    .line 13
    invoke-virtual {p0}, Ld1/h;->l()V

    goto :goto_3

    :catchall_0
    move-exception v1

    .line 14
    monitor-exit v0

    throw v1

    :catchall_1
    move-exception v1

    if-eqz v0, :cond_7

    .line 15
    invoke-virtual {v0}, Ld1/s;->f()V

    :cond_7
    throw v1

    .line 16
    :cond_8
    invoke-virtual {p0}, Ld1/h;->m()V

    :cond_9
    :goto_3
    return-void
.end method

.method public g()Ly1/d;
    .locals 1

    iget-object v0, p0, Ld1/h;->h:Ly1/d;

    return-object v0
.end method

.method public final h()Ld1/f;
    .locals 3

    iget v0, p0, Ld1/h;->w:I

    invoke-static {v0}, Lp/g;->b(I)I

    move-result v0

    const/4 v1, 0x1

    if-eq v0, v1, :cond_3

    const/4 v1, 0x2

    if-eq v0, v1, :cond_2

    const/4 v1, 0x3

    if-eq v0, v1, :cond_1

    const/4 v1, 0x5

    if-ne v0, v1, :cond_0

    const/4 v0, 0x0

    return-object v0

    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "Unrecognized stage: "

    invoke-static {v1}, Landroidx/activity/result/a;->l(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    iget v2, p0, Ld1/h;->w:I

    invoke-static {v2}, Landroidx/activity/result/a;->p(I)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_1
    new-instance v0, Ld1/x;

    iget-object v1, p0, Ld1/h;->f:Ld1/g;

    invoke-direct {v0, v1, p0}, Ld1/x;-><init>(Ld1/g;Ld1/f$a;)V

    return-object v0

    :cond_2
    new-instance v0, Ld1/c;

    iget-object v1, p0, Ld1/h;->f:Ld1/g;

    invoke-direct {v0, v1, p0}, Ld1/c;-><init>(Ld1/g;Ld1/f$a;)V

    return-object v0

    :cond_3
    new-instance v0, Ld1/u;

    iget-object v1, p0, Ld1/h;->f:Ld1/g;

    invoke-direct {v0, v1, p0}, Ld1/u;-><init>(Ld1/g;Ld1/f$a;)V

    return-object v0
.end method

.method public final i(I)I
    .locals 4

    if-eqz p1, :cond_8

    add-int/lit8 v0, p1, -0x1

    const/4 v1, 0x2

    if-eqz v0, :cond_6

    const/4 v2, 0x1

    const/4 v3, 0x3

    if-eq v0, v2, :cond_4

    const/4 v2, 0x6

    if-eq v0, v1, :cond_2

    if-eq v0, v3, :cond_1

    const/4 v1, 0x5

    if-ne v0, v1, :cond_0

    goto :goto_0

    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "Unrecognized stage: "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {p1}, Landroidx/activity/result/a;->p(I)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_1
    :goto_0
    return v2

    :cond_2
    iget-boolean p1, p0, Ld1/h;->z:Z

    if-eqz p1, :cond_3

    goto :goto_1

    :cond_3
    const/4 v2, 0x4

    :goto_1
    return v2

    :cond_4
    iget-object p1, p0, Ld1/h;->s:Ld1/j;

    invoke-virtual {p1}, Ld1/j;->a()Z

    move-result p1

    if-eqz p1, :cond_5

    goto :goto_2

    :cond_5
    invoke-virtual {p0, v3}, Ld1/h;->i(I)I

    move-result v3

    :goto_2
    return v3

    :cond_6
    iget-object p1, p0, Ld1/h;->s:Ld1/j;

    invoke-virtual {p1}, Ld1/j;->b()Z

    move-result p1

    if-eqz p1, :cond_7

    goto :goto_3

    :cond_7
    invoke-virtual {p0, v1}, Ld1/h;->i(I)I

    move-result v1

    :goto_3
    return v1

    :cond_8
    const/4 p1, 0x0

    throw p1
.end method

.method public final j(Ljava/lang/String;JLjava/lang/String;)V
    .locals 1

    const-string v0, " in "

    invoke-static {p1, v0}, Lp/g;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p1

    invoke-static {p2, p3}, Lx1/d;->a(J)D

    move-result-wide p2

    invoke-virtual {p1, p2, p3}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    const-string p2, ", load key: "

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object p2, p0, Ld1/h;->p:Ld1/n;

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    if-eqz p4, :cond_0

    const-string p2, ", "

    invoke-static {p2, p4}, Landroidx/activity/result/a;->i(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    goto :goto_0

    :cond_0
    const-string p2, ""

    :goto_0
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p2, ", thread: "

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    move-result-object p2

    invoke-virtual {p2}, Ljava/lang/Thread;->getName()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    const-string p2, "DecodeJob"

    invoke-static {p2, p1}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    return-void
.end method

.method public final k()V
    .locals 4

    invoke-virtual {p0}, Ld1/h;->o()V

    new-instance v0, Ld1/p;

    const-string v1, "Failed to load resource"

    new-instance v2, Ljava/util/ArrayList;

    iget-object v3, p0, Ld1/h;->g:Ljava/util/List;

    invoke-direct {v2, v3}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    invoke-direct {v0, v1, v2}, Ld1/p;-><init>(Ljava/lang/String;Ljava/util/List;)V

    iget-object v1, p0, Ld1/h;->u:Ld1/h$a;

    check-cast v1, Ld1/l;

    .line 1
    iput-object v0, v1, Ld1/l;->w:Ld1/p;

    sget-object v0, Ld1/l;->D:Landroid/os/Handler;

    const/4 v2, 0x2

    invoke-virtual {v0, v2, v1}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    move-result-object v0

    invoke-virtual {v0}, Landroid/os/Message;->sendToTarget()V

    .line 2
    iget-object v0, p0, Ld1/h;->l:Ld1/h$e;

    .line 3
    monitor-enter v0

    const/4 v1, 0x1

    :try_start_0
    iput-boolean v1, v0, Ld1/h$e;->c:Z

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Ld1/h$e;->a(Z)Z

    move-result v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v0

    if-eqz v1, :cond_0

    .line 4
    invoke-virtual {p0}, Ld1/h;->l()V

    :cond_0
    return-void

    :catchall_0
    move-exception v1

    .line 5
    monitor-exit v0

    throw v1
.end method

.method public final l()V
    .locals 4

    iget-object v0, p0, Ld1/h;->l:Ld1/h$e;

    .line 1
    monitor-enter v0

    const/4 v1, 0x0

    :try_start_0
    iput-boolean v1, v0, Ld1/h$e;->b:Z

    iput-boolean v1, v0, Ld1/h$e;->a:Z

    iput-boolean v1, v0, Ld1/h$e;->c:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v0

    .line 2
    iget-object v0, p0, Ld1/h;->k:Ld1/h$c;

    const/4 v2, 0x0

    .line 3
    iput-object v2, v0, Ld1/h$c;->a:La1/h;

    iput-object v2, v0, Ld1/h$c;->b:La1/l;

    iput-object v2, v0, Ld1/h$c;->c:Ld1/s;

    .line 4
    iget-object v0, p0, Ld1/h;->f:Ld1/g;

    .line 5
    iput-object v2, v0, Ld1/g;->c:Lx0/e;

    iput-object v2, v0, Ld1/g;->d:Ljava/lang/Object;

    iput-object v2, v0, Ld1/g;->n:La1/h;

    iput-object v2, v0, Ld1/g;->g:Ljava/lang/Class;

    iput-object v2, v0, Ld1/g;->k:Ljava/lang/Class;

    iput-object v2, v0, Ld1/g;->i:La1/j;

    iput-object v2, v0, Ld1/g;->o:Lx0/f;

    iput-object v2, v0, Ld1/g;->j:Ljava/util/Map;

    iput-object v2, v0, Ld1/g;->p:Ld1/j;

    iget-object v3, v0, Ld1/g;->a:Ljava/util/List;

    invoke-interface {v3}, Ljava/util/List;->clear()V

    iput-boolean v1, v0, Ld1/g;->l:Z

    iget-object v3, v0, Ld1/g;->b:Ljava/util/List;

    invoke-interface {v3}, Ljava/util/List;->clear()V

    iput-boolean v1, v0, Ld1/g;->m:Z

    .line 6
    iput-boolean v1, p0, Ld1/h;->H:Z

    iput-object v2, p0, Ld1/h;->m:Lx0/e;

    iput-object v2, p0, Ld1/h;->n:La1/h;

    iput-object v2, p0, Ld1/h;->t:La1/j;

    iput-object v2, p0, Ld1/h;->o:Lx0/f;

    iput-object v2, p0, Ld1/h;->p:Ld1/n;

    iput-object v2, p0, Ld1/h;->u:Ld1/h$a;

    iput v1, p0, Ld1/h;->w:I

    iput-object v2, p0, Ld1/h;->G:Ld1/f;

    iput-object v2, p0, Ld1/h;->A:Ljava/lang/Thread;

    iput-object v2, p0, Ld1/h;->B:La1/h;

    iput-object v2, p0, Ld1/h;->D:Ljava/lang/Object;

    iput-object v2, p0, Ld1/h;->E:La1/a;

    iput-object v2, p0, Ld1/h;->F:Lb1/c;

    const-wide/16 v2, 0x0

    iput-wide v2, p0, Ld1/h;->y:J

    iput-boolean v1, p0, Ld1/h;->I:Z

    iget-object v0, p0, Ld1/h;->g:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->clear()V

    iget-object v0, p0, Ld1/h;->j:Lf0/c;

    invoke-interface {v0, p0}, Lf0/c;->a(Ljava/lang/Object;)Z

    return-void

    :catchall_0
    move-exception v1

    .line 7
    monitor-exit v0

    throw v1
.end method

.method public final m()V
    .locals 3

    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    move-result-object v0

    iput-object v0, p0, Ld1/h;->A:Ljava/lang/Thread;

    sget v0, Lx1/d;->b:I

    .line 1
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtimeNanos()J

    move-result-wide v0

    .line 2
    iput-wide v0, p0, Ld1/h;->y:J

    const/4 v0, 0x0

    :cond_0
    iget-boolean v1, p0, Ld1/h;->I:Z

    if-nez v1, :cond_1

    iget-object v1, p0, Ld1/h;->G:Ld1/f;

    if-eqz v1, :cond_1

    iget-object v0, p0, Ld1/h;->G:Ld1/f;

    invoke-interface {v0}, Ld1/f;->a()Z

    move-result v0

    if-nez v0, :cond_1

    iget v1, p0, Ld1/h;->w:I

    invoke-virtual {p0, v1}, Ld1/h;->i(I)I

    move-result v1

    iput v1, p0, Ld1/h;->w:I

    invoke-virtual {p0}, Ld1/h;->h()Ld1/f;

    move-result-object v1

    iput-object v1, p0, Ld1/h;->G:Ld1/f;

    iget v1, p0, Ld1/h;->w:I

    const/4 v2, 0x4

    if-ne v1, v2, :cond_0

    const/4 v0, 0x2

    .line 3
    iput v0, p0, Ld1/h;->x:I

    iget-object v0, p0, Ld1/h;->u:Ld1/h$a;

    check-cast v0, Ld1/l;

    invoke-virtual {v0, p0}, Ld1/l;->c(Ld1/h;)V

    return-void

    .line 4
    :cond_1
    iget v1, p0, Ld1/h;->w:I

    const/4 v2, 0x6

    if-eq v1, v2, :cond_2

    iget-boolean v1, p0, Ld1/h;->I:Z

    if-eqz v1, :cond_3

    :cond_2
    if-nez v0, :cond_3

    invoke-virtual {p0}, Ld1/h;->k()V

    :cond_3
    return-void
.end method

.method public final n()V
    .locals 3

    iget v0, p0, Ld1/h;->x:I

    invoke-static {v0}, Lp/g;->b(I)I

    move-result v0

    const/4 v1, 0x1

    if-eqz v0, :cond_1

    if-eq v0, v1, :cond_2

    const/4 v1, 0x2

    if-ne v0, v1, :cond_0

    invoke-virtual {p0}, Ld1/h;->f()V

    goto :goto_0

    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "Unrecognized run reason: "

    invoke-static {v1}, Landroidx/activity/result/a;->l(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    iget v2, p0, Ld1/h;->x:I

    invoke-static {v2}, Landroidx/activity/result/a;->o(I)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_1
    invoke-virtual {p0, v1}, Ld1/h;->i(I)I

    move-result v0

    iput v0, p0, Ld1/h;->w:I

    invoke-virtual {p0}, Ld1/h;->h()Ld1/f;

    move-result-object v0

    iput-object v0, p0, Ld1/h;->G:Ld1/f;

    :cond_2
    invoke-virtual {p0}, Ld1/h;->m()V

    :goto_0
    return-void
.end method

.method public final o()V
    .locals 2

    iget-object v0, p0, Ld1/h;->h:Ly1/d;

    invoke-virtual {v0}, Ly1/d;->a()V

    iget-boolean v0, p0, Ld1/h;->H:Z

    if-nez v0, :cond_0

    const/4 v0, 0x1

    iput-boolean v0, p0, Ld1/h;->H:Z

    return-void

    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "Already notified"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public run()V
    .locals 5

    const-string v0, "DecodeJob"

    sget v1, Lc0/b;->a:I

    const-string v1, "DecodeJob#run"

    .line 1
    invoke-static {v1}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V

    .line 2
    iget-object v1, p0, Ld1/h;->F:Lb1/c;

    :try_start_0
    iget-boolean v2, p0, Ld1/h;->I:Z

    if-eqz v2, :cond_1

    invoke-virtual {p0}, Ld1/h;->k()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-eqz v1, :cond_0

    invoke-interface {v1}, Lb1/c;->b()V

    .line 3
    :cond_0
    invoke-static {}, Landroid/os/Trace;->endSection()V

    return-void

    :catchall_0
    move-exception v2

    goto :goto_1

    .line 4
    :cond_1
    :try_start_1
    invoke-virtual {p0}, Ld1/h;->n()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    if-eqz v1, :cond_2

    :goto_0
    invoke-interface {v1}, Lb1/c;->b()V

    .line 5
    :cond_2
    invoke-static {}, Landroid/os/Trace;->endSection()V

    goto :goto_3

    :goto_1
    const/4 v3, 0x3

    .line 6
    :try_start_2
    invoke-static {v0, v3}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    move-result v3

    if-eqz v3, :cond_3

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "DecodeJob threw unexpectedly, isCancelled: "

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-boolean v4, p0, Ld1/h;->I:Z

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string v4, ", stage: "

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v4, p0, Ld1/h;->w:I

    invoke-static {v4}, Landroidx/activity/result/a;->p(I)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-static {v0, v3, v2}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    goto :goto_2

    :catchall_1
    move-exception v0

    goto :goto_4

    :cond_3
    :goto_2
    iget v0, p0, Ld1/h;->w:I

    const/4 v3, 0x5

    if-eq v0, v3, :cond_4

    iget-object v0, p0, Ld1/h;->g:Ljava/util/List;

    invoke-interface {v0, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    invoke-virtual {p0}, Ld1/h;->k()V

    :cond_4
    iget-boolean v0, p0, Ld1/h;->I:Z

    if-eqz v0, :cond_5

    if-eqz v1, :cond_2

    goto :goto_0

    :goto_3
    return-void

    :cond_5
    throw v2
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    :goto_4
    if-eqz v1, :cond_6

    invoke-interface {v1}, Lb1/c;->b()V

    .line 7
    :cond_6
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 8
    throw v0
.end method
