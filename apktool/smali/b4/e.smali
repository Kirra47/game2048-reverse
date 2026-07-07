.class public final Lb4/e;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lx3/d;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lb4/e$a;,
        Lb4/e$b;
    }
.end annotation


# instance fields
.field public final f:Lb4/j;

.field public final g:Lx3/o;

.field public final h:Lb4/e$c;

.field public final i:Ljava/util/concurrent/atomic/AtomicBoolean;

.field public j:Ljava/lang/Object;

.field public k:Lb4/d;

.field public l:Lb4/i;

.field public m:Z

.field public n:Lb4/c;

.field public o:Z

.field public p:Z

.field public q:Z

.field public volatile r:Z

.field public volatile s:Lb4/c;

.field public volatile t:Lb4/i;

.field public final u:Lx3/v;

.field public final v:Lx3/x;

.field public final w:Z


# direct methods
.method public constructor <init>(Lx3/v;Lx3/x;Z)V
    .locals 1

    const-string v0, "client"

    invoke-static {p1, v0}, Ls/d;->z(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "originalRequest"

    invoke-static {p2, v0}, Ls/d;->z(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lb4/e;->u:Lx3/v;

    iput-object p2, p0, Lb4/e;->v:Lx3/x;

    iput-boolean p3, p0, Lb4/e;->w:Z

    .line 1
    iget-object p2, p1, Lx3/v;->g:Ld/r;

    .line 2
    iget-object p2, p2, Ld/r;->g:Ljava/lang/Object;

    check-cast p2, Lb4/j;

    .line 3
    iput-object p2, p0, Lb4/e;->f:Lb4/j;

    .line 4
    iget-object p1, p1, Lx3/v;->j:Lx3/o$b;

    .line 5
    invoke-interface {p1, p0}, Lx3/o$b;->a(Lx3/d;)Lx3/o;

    move-result-object p1

    iput-object p1, p0, Lb4/e;->g:Lx3/o;

    new-instance p1, Lb4/e$c;

    invoke-direct {p1, p0}, Lb4/e$c;-><init>(Lb4/e;)V

    const/4 p2, 0x0

    int-to-long p2, p2

    sget-object v0, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    invoke-virtual {p1, p2, p3, v0}, Lj4/z;->g(JLjava/util/concurrent/TimeUnit;)Lj4/z;

    iput-object p1, p0, Lb4/e;->h:Lb4/e$c;

    new-instance p1, Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-direct {p1}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>()V

    iput-object p1, p0, Lb4/e;->i:Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 p1, 0x1

    iput-boolean p1, p0, Lb4/e;->q:Z

    return-void
.end method

.method public static final a(Lb4/e;)Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 2
    iget-boolean v1, p0, Lb4/e;->r:Z

    if-eqz v1, :cond_0

    const-string v1, "canceled "

    goto :goto_0

    :cond_0
    const-string v1, ""

    .line 3
    :goto_0
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-boolean v1, p0, Lb4/e;->w:Z

    if-eqz v1, :cond_1

    const-string v1, "web socket"

    goto :goto_1

    :cond_1
    const-string v1, "call"

    :goto_1
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, " to "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 4
    iget-object p0, p0, Lb4/e;->v:Lx3/x;

    .line 5
    iget-object p0, p0, Lx3/x;->b:Lx3/s;

    .line 6
    invoke-virtual {p0}, Lx3/s;->f()Ljava/lang/String;

    move-result-object p0

    .line 7
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method public final b(Lb4/i;)V
    .locals 2

    sget-object v0, Ly3/c;->a:[B

    iget-object v0, p0, Lb4/e;->l:Lb4/i;

    if-nez v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    if-eqz v0, :cond_1

    iput-object p1, p0, Lb4/e;->l:Lb4/i;

    .line 1
    iget-object p1, p1, Lb4/i;->o:Ljava/util/List;

    .line 2
    new-instance v0, Lb4/e$b;

    iget-object v1, p0, Lb4/e;->j:Ljava/lang/Object;

    invoke-direct {v0, p0, v1}, Lb4/e$b;-><init>(Lb4/e;Ljava/lang/Object;)V

    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    return-void

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "Check failed."

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public final c(Ljava/io/IOException;)Ljava/io/IOException;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<E:",
            "Ljava/io/IOException;",
            ">(TE;)TE;"
        }
    .end annotation

    sget-object v0, Ly3/c;->a:[B

    iget-object v0, p0, Lb4/e;->l:Lb4/i;

    if-eqz v0, :cond_4

    monitor-enter v0

    :try_start_0
    invoke-virtual {p0}, Lb4/e;->i()Ljava/net/Socket;

    move-result-object v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v0

    iget-object v0, p0, Lb4/e;->l:Lb4/i;

    if-nez v0, :cond_1

    if-eqz v1, :cond_0

    invoke-static {v1}, Ly3/c;->e(Ljava/net/Socket;)V

    :cond_0
    iget-object v0, p0, Lb4/e;->g:Lx3/o;

    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_1

    :cond_1
    if-nez v1, :cond_2

    const/4 v0, 0x1

    goto :goto_0

    :cond_2
    const/4 v0, 0x0

    :goto_0
    if-eqz v0, :cond_3

    goto :goto_1

    :cond_3
    const-string p1, "Check failed."

    new-instance v0, Ljava/lang/IllegalStateException;

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :catchall_0
    move-exception p1

    monitor-exit v0

    throw p1

    .line 1
    :cond_4
    :goto_1
    iget-boolean v0, p0, Lb4/e;->m:Z

    if-eqz v0, :cond_5

    goto :goto_2

    :cond_5
    iget-object v0, p0, Lb4/e;->h:Lb4/e$c;

    invoke-virtual {v0}, Lj4/b;->i()Z

    move-result v0

    if-nez v0, :cond_6

    :goto_2
    move-object v0, p1

    goto :goto_3

    :cond_6
    new-instance v0, Ljava/io/InterruptedIOException;

    const-string v1, "timeout"

    invoke-direct {v0, v1}, Ljava/io/InterruptedIOException;-><init>(Ljava/lang/String;)V

    if-eqz p1, :cond_7

    invoke-virtual {v0, p1}, Ljava/io/InterruptedIOException;->initCause(Ljava/lang/Throwable;)Ljava/lang/Throwable;

    :cond_7
    :goto_3
    if-eqz p1, :cond_8

    .line 2
    iget-object p1, p0, Lb4/e;->g:Lx3/o;

    invoke-static {v0}, Ls/d;->x(Ljava/lang/Object;)V

    goto :goto_4

    :cond_8
    iget-object p1, p0, Lb4/e;->g:Lx3/o;

    :goto_4
    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    return-object v0
.end method

.method public clone()Ljava/lang/Object;
    .locals 4

    .line 1
    new-instance v0, Lb4/e;

    iget-object v1, p0, Lb4/e;->u:Lx3/v;

    iget-object v2, p0, Lb4/e;->v:Lx3/x;

    iget-boolean v3, p0, Lb4/e;->w:Z

    invoke-direct {v0, v1, v2, v3}, Lb4/e;-><init>(Lx3/v;Lx3/x;Z)V

    return-object v0
.end method

.method public d()V
    .locals 1

    iget-boolean v0, p0, Lb4/e;->r:Z

    if-eqz v0, :cond_0

    return-void

    :cond_0
    const/4 v0, 0x1

    iput-boolean v0, p0, Lb4/e;->r:Z

    iget-object v0, p0, Lb4/e;->s:Lb4/c;

    if-eqz v0, :cond_1

    .line 1
    iget-object v0, v0, Lb4/c;->f:Lc4/d;

    invoke-interface {v0}, Lc4/d;->cancel()V

    .line 2
    :cond_1
    iget-object v0, p0, Lb4/e;->t:Lb4/i;

    if-eqz v0, :cond_2

    .line 3
    iget-object v0, v0, Lb4/i;->b:Ljava/net/Socket;

    if-eqz v0, :cond_2

    invoke-static {v0}, Ly3/c;->e(Ljava/net/Socket;)V

    .line 4
    :cond_2
    iget-object v0, p0, Lb4/e;->g:Lx3/o;

    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method public final e(Z)V
    .locals 3

    monitor-enter p0

    :try_start_0
    iget-boolean v0, p0, Lb4/e;->q:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-eqz v0, :cond_1

    monitor-exit p0

    const/4 v0, 0x0

    if-eqz p1, :cond_0

    iget-object p1, p0, Lb4/e;->s:Lb4/c;

    if-eqz p1, :cond_0

    .line 1
    iget-object v1, p1, Lb4/c;->f:Lc4/d;

    invoke-interface {v1}, Lc4/d;->cancel()V

    iget-object v1, p1, Lb4/c;->c:Lb4/e;

    const/4 v2, 0x1

    invoke-virtual {v1, p1, v2, v2, v0}, Lb4/e;->g(Lb4/c;ZZLjava/io/IOException;)Ljava/io/IOException;

    .line 2
    :cond_0
    iput-object v0, p0, Lb4/e;->n:Lb4/c;

    return-void

    :cond_1
    :try_start_1
    const-string p1, "released"

    new-instance v0, Ljava/lang/IllegalStateException;

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :catchall_0
    move-exception p1

    monitor-exit p0

    throw p1
.end method

.method public final f()Lx3/y;
    .locals 10

    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    iget-object v0, p0, Lb4/e;->u:Lx3/v;

    .line 1
    iget-object v0, v0, Lx3/v;->h:Ljava/util/List;

    .line 2
    invoke-static {v2, v0}, Ln3/f;->n0(Ljava/util/Collection;Ljava/lang/Iterable;)Z

    new-instance v0, Lc4/h;

    iget-object v1, p0, Lb4/e;->u:Lx3/v;

    invoke-direct {v0, v1}, Lc4/h;-><init>(Lx3/v;)V

    invoke-virtual {v2, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    new-instance v0, Lc4/a;

    iget-object v1, p0, Lb4/e;->u:Lx3/v;

    .line 3
    iget-object v1, v1, Lx3/v;->o:Lx3/l;

    .line 4
    invoke-direct {v0, v1}, Lc4/a;-><init>(Lx3/l;)V

    invoke-virtual {v2, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    new-instance v0, Lz3/a;

    iget-object v1, p0, Lb4/e;->u:Lx3/v;

    invoke-static {v1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    invoke-direct {v0}, Lz3/a;-><init>()V

    invoke-virtual {v2, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    sget-object v0, Lb4/a;->a:Lb4/a;

    invoke-virtual {v2, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    iget-boolean v0, p0, Lb4/e;->w:Z

    if-nez v0, :cond_0

    iget-object v0, p0, Lb4/e;->u:Lx3/v;

    .line 5
    iget-object v0, v0, Lx3/v;->i:Ljava/util/List;

    .line 6
    invoke-static {v2, v0}, Ln3/f;->n0(Ljava/util/Collection;Ljava/lang/Iterable;)Z

    :cond_0
    new-instance v0, Lc4/b;

    iget-boolean v1, p0, Lb4/e;->w:Z

    invoke-direct {v0, v1}, Lc4/b;-><init>(Z)V

    invoke-virtual {v2, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    new-instance v9, Lc4/f;

    const/4 v3, 0x0

    const/4 v4, 0x0

    iget-object v5, p0, Lb4/e;->v:Lx3/x;

    iget-object v0, p0, Lb4/e;->u:Lx3/v;

    .line 7
    iget v6, v0, Lx3/v;->A:I

    .line 8
    iget v7, v0, Lx3/v;->B:I

    .line 9
    iget v8, v0, Lx3/v;->C:I

    move-object v0, v9

    move-object v1, p0

    .line 10
    invoke-direct/range {v0 .. v8}, Lc4/f;-><init>(Lb4/e;Ljava/util/List;ILb4/c;Lx3/x;III)V

    const/4 v0, 0x0

    const/4 v1, 0x0

    :try_start_0
    iget-object v2, p0, Lb4/e;->v:Lx3/x;

    invoke-virtual {v9, v2}, Lc4/f;->b(Lx3/x;)Lx3/y;

    move-result-object v2

    .line 11
    iget-boolean v3, p0, Lb4/e;->r:Z
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-nez v3, :cond_1

    .line 12
    invoke-virtual {p0, v1}, Lb4/e;->h(Ljava/io/IOException;)Ljava/io/IOException;

    return-object v2

    :cond_1
    :try_start_1
    invoke-static {v2}, Ly3/c;->d(Ljava/io/Closeable;)V

    new-instance v2, Ljava/io/IOException;

    const-string v3, "Canceled"

    invoke-direct {v2, v3}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw v2
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :catchall_0
    move-exception v2

    goto :goto_0

    :catch_0
    move-exception v0

    :try_start_2
    invoke-virtual {p0, v0}, Lb4/e;->h(Ljava/io/IOException;)Ljava/io/IOException;

    move-result-object v0

    if-nez v0, :cond_2

    new-instance v0, Ljava/lang/NullPointerException;

    const-string v2, "null cannot be cast to non-null type kotlin.Throwable"

    invoke-direct {v0, v2}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_2
    throw v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    :catchall_1
    move-exception v0

    move-object v2, v0

    const/4 v0, 0x1

    :goto_0
    if-nez v0, :cond_3

    invoke-virtual {p0, v1}, Lb4/e;->h(Ljava/io/IOException;)Ljava/io/IOException;

    :cond_3
    throw v2
.end method

.method public final g(Lb4/c;ZZLjava/io/IOException;)Ljava/io/IOException;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<E:",
            "Ljava/io/IOException;",
            ">(",
            "Lb4/c;",
            "ZZTE;)TE;"
        }
    .end annotation

    iget-object v0, p0, Lb4/e;->s:Lb4/c;

    invoke-static {p1, v0}, Ls/d;->q(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    const/4 v0, 0x1

    xor-int/2addr p1, v0

    if-eqz p1, :cond_0

    return-object p4

    :cond_0
    monitor-enter p0

    const/4 p1, 0x0

    if-eqz p2, :cond_1

    :try_start_0
    iget-boolean v1, p0, Lb4/e;->o:Z

    if-nez v1, :cond_2

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_2

    :cond_1
    :goto_0
    if-eqz p3, :cond_7

    iget-boolean v1, p0, Lb4/e;->p:Z

    if-eqz v1, :cond_7

    :cond_2
    if-eqz p2, :cond_3

    iput-boolean p1, p0, Lb4/e;->o:Z

    :cond_3
    if-eqz p3, :cond_4

    iput-boolean p1, p0, Lb4/e;->p:Z

    :cond_4
    iget-boolean p2, p0, Lb4/e;->o:Z

    if-nez p2, :cond_5

    iget-boolean p3, p0, Lb4/e;->p:Z

    if-nez p3, :cond_5

    const/4 p3, 0x1

    goto :goto_1

    :cond_5
    const/4 p3, 0x0

    :goto_1
    if-nez p2, :cond_6

    iget-boolean p2, p0, Lb4/e;->p:Z

    if-nez p2, :cond_6

    iget-boolean p2, p0, Lb4/e;->q:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-nez p2, :cond_6

    const/4 p1, 0x1

    :cond_6
    move p2, p1

    move p1, p3

    goto :goto_3

    :goto_2
    monitor-exit p0

    throw p1

    :cond_7
    const/4 p2, 0x0

    :goto_3
    monitor-exit p0

    if-eqz p1, :cond_8

    const/4 p1, 0x0

    iput-object p1, p0, Lb4/e;->s:Lb4/c;

    iget-object p1, p0, Lb4/e;->l:Lb4/i;

    if-eqz p1, :cond_8

    .line 1
    monitor-enter p1

    :try_start_1
    iget p3, p1, Lb4/i;->l:I

    add-int/2addr p3, v0

    iput p3, p1, Lb4/i;->l:I
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    monitor-exit p1

    goto :goto_4

    :catchall_1
    move-exception p2

    monitor-exit p1

    throw p2

    :cond_8
    :goto_4
    if-eqz p2, :cond_9

    .line 2
    invoke-virtual {p0, p4}, Lb4/e;->c(Ljava/io/IOException;)Ljava/io/IOException;

    move-result-object p1

    return-object p1

    :cond_9
    return-object p4
.end method

.method public final h(Ljava/io/IOException;)Ljava/io/IOException;
    .locals 2

    monitor-enter p0

    :try_start_0
    iget-boolean v0, p0, Lb4/e;->q:Z

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    iput-boolean v1, p0, Lb4/e;->q:Z

    iget-boolean v0, p0, Lb4/e;->o:Z

    if-nez v0, :cond_0

    iget-boolean v0, p0, Lb4/e;->p:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-nez v0, :cond_0

    const/4 v0, 0x1

    const/4 v1, 0x1

    :cond_0
    monitor-exit p0

    if-eqz v1, :cond_1

    invoke-virtual {p0, p1}, Lb4/e;->c(Ljava/io/IOException;)Ljava/io/IOException;

    move-result-object p1

    :cond_1
    return-object p1

    :catchall_0
    move-exception p1

    monitor-exit p0

    throw p1
.end method

.method public final i()Ljava/net/Socket;
    .locals 7

    iget-object v0, p0, Lb4/e;->l:Lb4/i;

    invoke-static {v0}, Ls/d;->x(Ljava/lang/Object;)V

    sget-object v1, Ly3/c;->a:[B

    .line 1
    iget-object v1, v0, Lb4/i;->o:Ljava/util/List;

    .line 2
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v2

    const/4 v3, 0x0

    const/4 v4, 0x0

    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    const/4 v6, -0x1

    if-eqz v5, :cond_1

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/ref/Reference;

    invoke-virtual {v5}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lb4/e;

    invoke-static {v5, p0}, Ls/d;->q(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_0

    goto :goto_1

    :cond_0
    add-int/lit8 v4, v4, 0x1

    goto :goto_0

    :cond_1
    const/4 v4, -0x1

    :goto_1
    const/4 v2, 0x1

    if-eq v4, v6, :cond_2

    const/4 v5, 0x1

    goto :goto_2

    :cond_2
    const/4 v5, 0x0

    :goto_2
    if-eqz v5, :cond_7

    invoke-interface {v1, v4}, Ljava/util/List;->remove(I)Ljava/lang/Object;

    const/4 v4, 0x0

    iput-object v4, p0, Lb4/e;->l:Lb4/i;

    invoke-interface {v1}, Ljava/util/List;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_6

    invoke-static {}, Ljava/lang/System;->nanoTime()J

    move-result-wide v5

    .line 3
    iput-wide v5, v0, Lb4/i;->p:J

    .line 4
    iget-object v1, p0, Lb4/e;->f:Lb4/j;

    invoke-static {v1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 5
    sget-object v5, Ly3/c;->a:[B

    .line 6
    iget-boolean v5, v0, Lb4/i;->i:Z

    if-nez v5, :cond_4

    .line 7
    iget v5, v1, Lb4/j;->e:I

    if-nez v5, :cond_3

    goto :goto_3

    :cond_3
    iget-object v2, v1, Lb4/j;->b:La4/c;

    iget-object v1, v1, Lb4/j;->c:Lb4/j$a;

    const-wide/16 v5, 0x0

    .line 8
    invoke-virtual {v2, v1, v5, v6}, La4/c;->c(La4/a;J)V

    goto :goto_4

    .line 9
    :cond_4
    :goto_3
    iput-boolean v2, v0, Lb4/i;->i:Z

    .line 10
    iget-object v2, v1, Lb4/j;->d:Ljava/util/concurrent/ConcurrentLinkedQueue;

    invoke-virtual {v2, v0}, Ljava/util/concurrent/ConcurrentLinkedQueue;->remove(Ljava/lang/Object;)Z

    iget-object v2, v1, Lb4/j;->d:Ljava/util/concurrent/ConcurrentLinkedQueue;

    invoke-virtual {v2}, Ljava/util/concurrent/ConcurrentLinkedQueue;->isEmpty()Z

    move-result v2

    if-eqz v2, :cond_5

    iget-object v1, v1, Lb4/j;->b:La4/c;

    invoke-virtual {v1}, La4/c;->a()V

    :cond_5
    const/4 v3, 0x1

    :goto_4
    if-eqz v3, :cond_6

    .line 11
    iget-object v0, v0, Lb4/i;->c:Ljava/net/Socket;

    invoke-static {v0}, Ls/d;->x(Ljava/lang/Object;)V

    return-object v0

    :cond_6
    return-object v4

    .line 12
    :cond_7
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "Check failed."

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method
