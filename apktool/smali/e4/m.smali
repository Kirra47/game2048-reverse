.class public final Le4/m;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc4/d;


# static fields
.field public static final g:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public static final h:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field public volatile a:Le4/o;

.field public final b:Lx3/w;

.field public volatile c:Z

.field public final d:Lb4/i;

.field public final e:Lc4/f;

.field public final f:Le4/f;


# direct methods
.method public static constructor <clinit>()V
    .locals 12

    const-string v0, "connection"

    const-string v1, "host"

    const-string v2, "keep-alive"

    const-string v3, "proxy-connection"

    const-string v4, "te"

    const-string v5, "transfer-encoding"

    const-string v6, "encoding"

    const-string v7, "upgrade"

    const-string v8, ":method"

    const-string v9, ":path"

    const-string v10, ":scheme"

    const-string v11, ":authority"

    filled-new-array/range {v0 .. v11}, [Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Ly3/c;->l([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    sput-object v0, Le4/m;->g:Ljava/util/List;

    const-string v1, "connection"

    const-string v2, "host"

    const-string v3, "keep-alive"

    const-string v4, "proxy-connection"

    const-string v5, "te"

    const-string v6, "transfer-encoding"

    const-string v7, "encoding"

    const-string v8, "upgrade"

    filled-new-array/range {v1 .. v8}, [Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Ly3/c;->l([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    sput-object v0, Le4/m;->h:Ljava/util/List;

    return-void
.end method

.method public constructor <init>(Lx3/v;Lb4/i;Lc4/f;Le4/f;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, Le4/m;->d:Lb4/i;

    iput-object p3, p0, Le4/m;->e:Lc4/f;

    iput-object p4, p0, Le4/m;->f:Le4/f;

    .line 1
    iget-object p1, p1, Lx3/v;->w:Ljava/util/List;

    .line 2
    sget-object p2, Lx3/w;->k:Lx3/w;

    invoke-interface {p1, p2}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_0

    goto :goto_0

    :cond_0
    sget-object p2, Lx3/w;->j:Lx3/w;

    :goto_0
    iput-object p2, p0, Le4/m;->b:Lx3/w;

    return-void
.end method


# virtual methods
.method public a(Lx3/y;)Lj4/y;
    .locals 0

    iget-object p1, p0, Le4/m;->a:Le4/o;

    invoke-static {p1}, Ls/d;->x(Ljava/lang/Object;)V

    .line 1
    iget-object p1, p1, Le4/o;->g:Le4/o$b;

    return-object p1
.end method

.method public b(Lx3/y;)J
    .locals 2

    invoke-static {p1}, Lc4/e;->a(Lx3/y;)Z

    move-result v0

    if-nez v0, :cond_0

    const-wide/16 v0, 0x0

    goto :goto_0

    :cond_0
    invoke-static {p1}, Ly3/c;->k(Lx3/y;)J

    move-result-wide v0

    :goto_0
    return-wide v0
.end method

.method public c(Lx3/x;)V
    .locals 14

    iget-object v0, p0, Le4/m;->a:Le4/o;

    if-eqz v0, :cond_0

    return-void

    .line 1
    :cond_0
    iget-object v0, p1, Lx3/x;->e:Landroidx/activity/result/d;

    const/4 v1, 0x0

    const/4 v2, 0x1

    if-eqz v0, :cond_1

    const/4 v0, 0x1

    goto :goto_0

    :cond_1
    const/4 v0, 0x0

    .line 2
    :goto_0
    iget-object v3, p1, Lx3/x;->d:Lx3/r;

    .line 3
    new-instance v4, Ljava/util/ArrayList;

    invoke-virtual {v3}, Lx3/r;->size()I

    move-result v5

    add-int/lit8 v5, v5, 0x4

    invoke-direct {v4, v5}, Ljava/util/ArrayList;-><init>(I)V

    new-instance v5, Le4/c;

    sget-object v6, Le4/c;->f:Lj4/h;

    .line 4
    iget-object v7, p1, Lx3/x;->c:Ljava/lang/String;

    .line 5
    invoke-direct {v5, v6, v7}, Le4/c;-><init>(Lj4/h;Ljava/lang/String;)V

    invoke-virtual {v4, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    new-instance v5, Le4/c;

    sget-object v6, Le4/c;->g:Lj4/h;

    .line 6
    iget-object v7, p1, Lx3/x;->b:Lx3/s;

    const-string v8, "url"

    .line 7
    invoke-static {v7, v8}, Ls/d;->z(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v7}, Lx3/s;->b()Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v7}, Lx3/s;->d()Ljava/lang/String;

    move-result-object v7

    if-eqz v7, :cond_2

    new-instance v9, Ljava/lang/StringBuilder;

    invoke-direct {v9}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v9, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 v8, 0x3f

    invoke-virtual {v9, v8}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v9, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v8

    .line 8
    :cond_2
    invoke-direct {v5, v6, v8}, Le4/c;-><init>(Lj4/h;Ljava/lang/String;)V

    invoke-virtual {v4, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    const-string v5, "Host"

    .line 9
    iget-object v6, p1, Lx3/x;->d:Lx3/r;

    invoke-virtual {v6, v5}, Lx3/r;->a(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    if-eqz v5, :cond_3

    .line 10
    new-instance v6, Le4/c;

    sget-object v7, Le4/c;->i:Lj4/h;

    invoke-direct {v6, v7, v5}, Le4/c;-><init>(Lj4/h;Ljava/lang/String;)V

    invoke-virtual {v4, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_3
    new-instance v5, Le4/c;

    sget-object v6, Le4/c;->h:Lj4/h;

    .line 11
    iget-object p1, p1, Lx3/x;->b:Lx3/s;

    .line 12
    iget-object p1, p1, Lx3/s;->b:Ljava/lang/String;

    .line 13
    invoke-direct {v5, v6, p1}, Le4/c;-><init>(Lj4/h;Ljava/lang/String;)V

    invoke-virtual {v4, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    invoke-virtual {v3}, Lx3/r;->size()I

    move-result p1

    const/4 v5, 0x0

    :goto_1
    if-ge v5, p1, :cond_6

    invoke-virtual {v3, v5}, Lx3/r;->b(I)Ljava/lang/String;

    move-result-object v6

    sget-object v7, Ljava/util/Locale;->US:Ljava/util/Locale;

    const-string v8, "Locale.US"

    invoke-static {v7, v8}, Ls/d;->y(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v8, "null cannot be cast to non-null type java.lang.String"

    invoke-static {v6, v8}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    invoke-virtual {v6, v7}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v6

    const-string v7, "(this as java.lang.String).toLowerCase(locale)"

    invoke-static {v6, v7}, Ls/d;->y(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    sget-object v7, Le4/m;->g:Ljava/util/List;

    .line 15
    invoke-interface {v7, v6}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_4

    const-string v7, "te"

    invoke-static {v6, v7}, Ls/d;->q(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_5

    invoke-virtual {v3, v5}, Lx3/r;->d(I)Ljava/lang/String;

    move-result-object v7

    const-string v8, "trailers"

    invoke-static {v7, v8}, Ls/d;->q(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_5

    :cond_4
    new-instance v7, Le4/c;

    invoke-virtual {v3, v5}, Lx3/r;->d(I)Ljava/lang/String;

    move-result-object v8

    invoke-direct {v7, v6, v8}, Le4/c;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {v4, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_5
    add-int/lit8 v5, v5, 0x1

    goto :goto_1

    .line 16
    :cond_6
    iget-object p1, p0, Le4/m;->f:Le4/f;

    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    xor-int/lit8 v3, v0, 0x1

    const/4 v10, 0x0

    .line 17
    iget-object v5, p1, Le4/f;->E:Le4/p;

    monitor-enter v5

    :try_start_0
    monitor-enter p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    :try_start_1
    iget v6, p1, Le4/f;->k:I

    const v7, 0x3fffffff    # 1.9999999f

    if-le v6, v7, :cond_7

    sget-object v6, Le4/b;->k:Le4/b;

    invoke-virtual {p1, v6}, Le4/f;->C(Le4/b;)V

    :cond_7
    iget-boolean v6, p1, Le4/f;->l:Z

    if-nez v6, :cond_d

    iget v12, p1, Le4/f;->k:I

    add-int/lit8 v6, v12, 0x2

    iput v6, p1, Le4/f;->k:I

    new-instance v13, Le4/o;

    const/4 v11, 0x0

    move-object v6, v13

    move v7, v12

    move-object v8, p1

    move v9, v3

    invoke-direct/range {v6 .. v11}, Le4/o;-><init>(ILe4/f;ZZLx3/r;)V

    if-eqz v0, :cond_8

    iget-wide v6, p1, Le4/f;->B:J

    iget-wide v8, p1, Le4/f;->C:J

    cmp-long v0, v6, v8

    if-gez v0, :cond_8

    .line 18
    iget-wide v6, v13, Le4/o;->c:J

    .line 19
    iget-wide v8, v13, Le4/o;->d:J

    cmp-long v0, v6, v8

    if-ltz v0, :cond_9

    :cond_8
    const/4 v1, 0x1

    .line 20
    :cond_9
    invoke-virtual {v13}, Le4/o;->i()Z

    move-result v0

    if-eqz v0, :cond_a

    iget-object v0, p1, Le4/f;->h:Ljava/util/Map;

    invoke-static {v12}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-interface {v0, v2, v13}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :cond_a
    :try_start_2
    monitor-exit p1

    iget-object v0, p1, Le4/f;->E:Le4/p;

    invoke-virtual {v0, v3, v12, v4}, Le4/p;->C(ZILjava/util/List;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    monitor-exit v5

    if-eqz v1, :cond_b

    iget-object p1, p1, Le4/f;->E:Le4/p;

    invoke-virtual {p1}, Le4/p;->flush()V

    .line 21
    :cond_b
    iput-object v13, p0, Le4/m;->a:Le4/o;

    iget-boolean p1, p0, Le4/m;->c:Z

    if-nez p1, :cond_c

    iget-object p1, p0, Le4/m;->a:Le4/o;

    invoke-static {p1}, Ls/d;->x(Ljava/lang/Object;)V

    .line 22
    iget-object p1, p1, Le4/o;->i:Le4/o$c;

    .line 23
    iget-object v0, p0, Le4/m;->e:Lc4/f;

    .line 24
    iget v0, v0, Lc4/f;->h:I

    int-to-long v0, v0

    .line 25
    sget-object v2, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    invoke-virtual {p1, v0, v1, v2}, Lj4/z;->g(JLjava/util/concurrent/TimeUnit;)Lj4/z;

    iget-object p1, p0, Le4/m;->a:Le4/o;

    invoke-static {p1}, Ls/d;->x(Ljava/lang/Object;)V

    .line 26
    iget-object p1, p1, Le4/o;->j:Le4/o$c;

    .line 27
    iget-object v0, p0, Le4/m;->e:Lc4/f;

    .line 28
    iget v0, v0, Lc4/f;->i:I

    int-to-long v0, v0

    .line 29
    invoke-virtual {p1, v0, v1, v2}, Lj4/z;->g(JLjava/util/concurrent/TimeUnit;)Lj4/z;

    return-void

    :cond_c
    iget-object p1, p0, Le4/m;->a:Le4/o;

    invoke-static {p1}, Ls/d;->x(Ljava/lang/Object;)V

    sget-object v0, Le4/b;->l:Le4/b;

    invoke-virtual {p1, v0}, Le4/o;->e(Le4/b;)V

    new-instance p1, Ljava/io/IOException;

    const-string v0, "Canceled"

    invoke-direct {p1, v0}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 30
    :cond_d
    :try_start_3
    new-instance v0, Le4/a;

    invoke-direct {v0}, Le4/a;-><init>()V

    throw v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    :catchall_0
    move-exception v0

    :try_start_4
    monitor-exit p1

    throw v0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    :catchall_1
    move-exception p1

    monitor-exit v5

    throw p1
.end method

.method public cancel()V
    .locals 2

    const/4 v0, 0x1

    iput-boolean v0, p0, Le4/m;->c:Z

    iget-object v0, p0, Le4/m;->a:Le4/o;

    if-eqz v0, :cond_0

    sget-object v1, Le4/b;->l:Le4/b;

    invoke-virtual {v0, v1}, Le4/o;->e(Le4/b;)V

    :cond_0
    return-void
.end method

.method public d()V
    .locals 1

    iget-object v0, p0, Le4/m;->a:Le4/o;

    invoke-static {v0}, Ls/d;->x(Ljava/lang/Object;)V

    invoke-virtual {v0}, Le4/o;->g()Lj4/w;

    move-result-object v0

    check-cast v0, Le4/o$a;

    invoke-virtual {v0}, Le4/o$a;->close()V

    return-void
.end method

.method public e(Lx3/x;J)Lj4/w;
    .locals 0

    iget-object p1, p0, Le4/m;->a:Le4/o;

    invoke-static {p1}, Ls/d;->x(Ljava/lang/Object;)V

    invoke-virtual {p1}, Le4/o;->g()Lj4/w;

    move-result-object p1

    return-object p1
.end method

.method public f()V
    .locals 1

    iget-object v0, p0, Le4/m;->f:Le4/f;

    .line 1
    iget-object v0, v0, Le4/f;->E:Le4/p;

    invoke-virtual {v0}, Le4/p;->flush()V

    return-void
.end method

.method public g(Z)Lx3/y$a;
    .locals 11

    iget-object v0, p0, Le4/m;->a:Le4/o;

    invoke-static {v0}, Ls/d;->x(Ljava/lang/Object;)V

    .line 1
    monitor-enter v0

    :try_start_0
    iget-object v1, v0, Le4/o;->i:Le4/o$c;

    invoke-virtual {v1}, Lj4/b;->h()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    :goto_0
    :try_start_1
    iget-object v1, v0, Le4/o;->e:Ljava/util/ArrayDeque;

    invoke-virtual {v1}, Ljava/util/ArrayDeque;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_0

    iget-object v1, v0, Le4/o;->k:Le4/b;

    if-nez v1, :cond_0

    invoke-virtual {v0}, Le4/o;->l()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_0

    :cond_0
    :try_start_2
    iget-object v1, v0, Le4/o;->i:Le4/o$c;

    invoke-virtual {v1}, Le4/o$c;->l()V

    iget-object v1, v0, Le4/o;->e:Ljava/util/ArrayDeque;

    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    move-result v1

    xor-int/lit8 v1, v1, 0x1

    if-eqz v1, :cond_6

    iget-object v1, v0, Le4/o;->e:Ljava/util/ArrayDeque;

    invoke-virtual {v1}, Ljava/util/ArrayDeque;->removeFirst()Ljava/lang/Object;

    move-result-object v1

    const-string v2, "headersQueue.removeFirst()"

    invoke-static {v1, v2}, Ls/d;->y(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v1, Lx3/r;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    monitor-exit v0

    .line 2
    iget-object v0, p0, Le4/m;->b:Lx3/w;

    const-string v2, "protocol"

    .line 3
    invoke-static {v0, v2}, Ls/d;->z(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    new-instance v2, Ljava/util/ArrayList;

    const/16 v3, 0x14

    invoke-direct {v2, v3}, Ljava/util/ArrayList;-><init>(I)V

    .line 5
    invoke-virtual {v1}, Lx3/r;->size()I

    move-result v3

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    move-object v7, v4

    :goto_1
    if-ge v6, v3, :cond_3

    invoke-virtual {v1, v6}, Lx3/r;->b(I)Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v1, v6}, Lx3/r;->d(I)Ljava/lang/String;

    move-result-object v9

    const-string v10, ":status"

    invoke-static {v8, v10}, Ls/d;->q(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v10

    if-eqz v10, :cond_1

    new-instance v7, Ljava/lang/StringBuilder;

    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    const-string v8, "HTTP/1.1 "

    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v7

    invoke-static {v7}, Lc4/i;->a(Ljava/lang/String;)Lc4/i;

    move-result-object v7

    goto :goto_2

    .line 6
    :cond_1
    sget-object v10, Le4/m;->h:Ljava/util/List;

    .line 7
    invoke-interface {v10, v8}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v10

    if-nez v10, :cond_2

    const-string v10, "name"

    .line 8
    invoke-static {v8, v10}, Ls/d;->z(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v10, "value"

    invoke-static {v9, v10}, Ls/d;->z(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v2, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    invoke-static {v9}, Lw3/j;->K0(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v8

    invoke-virtual {v8}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v2, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_2
    :goto_2
    add-int/lit8 v6, v6, 0x1

    goto :goto_1

    :cond_3
    if-eqz v7, :cond_5

    .line 9
    new-instance v1, Lx3/y$a;

    invoke-direct {v1}, Lx3/y$a;-><init>()V

    invoke-virtual {v1, v0}, Lx3/y$a;->f(Lx3/w;)Lx3/y$a;

    iget v0, v7, Lc4/i;->b:I

    .line 10
    iput v0, v1, Lx3/y$a;->c:I

    .line 11
    iget-object v0, v7, Lc4/i;->c:Ljava/lang/String;

    invoke-virtual {v1, v0}, Lx3/y$a;->e(Ljava/lang/String;)Lx3/y$a;

    .line 12
    new-instance v0, Lx3/r;

    new-array v3, v5, [Ljava/lang/String;

    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object v2

    const-string v3, "null cannot be cast to non-null type kotlin.Array<T>"

    invoke-static {v2, v3}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    check-cast v2, [Ljava/lang/String;

    invoke-direct {v0, v2, v4}, Lx3/r;-><init>([Ljava/lang/String;Lv2/e;)V

    .line 13
    invoke-virtual {v1, v0}, Lx3/y$a;->d(Lx3/r;)Lx3/y$a;

    if-eqz p1, :cond_4

    .line 14
    iget p1, v1, Lx3/y$a;->c:I

    const/16 v0, 0x64

    if-ne p1, v0, :cond_4

    goto :goto_3

    :cond_4
    move-object v4, v1

    :goto_3
    return-object v4

    .line 15
    :cond_5
    new-instance p1, Ljava/net/ProtocolException;

    const-string v0, "Expected \':status\' header not present"

    invoke-direct {p1, v0}, Ljava/net/ProtocolException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 16
    :cond_6
    :try_start_3
    iget-object p1, v0, Le4/o;->l:Ljava/io/IOException;

    if-eqz p1, :cond_7

    goto :goto_4

    :cond_7
    new-instance p1, Le4/t;

    iget-object v1, v0, Le4/o;->k:Le4/b;

    invoke-static {v1}, Ls/d;->x(Ljava/lang/Object;)V

    invoke-direct {p1, v1}, Le4/t;-><init>(Le4/b;)V

    :goto_4
    throw p1

    :catchall_0
    move-exception p1

    iget-object v1, v0, Le4/o;->i:Le4/o$c;

    invoke-virtual {v1}, Le4/o$c;->l()V

    throw p1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    :catchall_1
    move-exception p1

    monitor-exit v0

    throw p1
.end method

.method public h()Lb4/i;
    .locals 1

    iget-object v0, p0, Le4/m;->d:Lb4/i;

    return-object v0
.end method
