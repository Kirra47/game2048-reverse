.class public final Lb4/i;
.super Le4/f$c;
.source ""

# interfaces
.implements Lx3/i;


# instance fields
.field public b:Ljava/net/Socket;

.field public c:Ljava/net/Socket;

.field public d:Lx3/q;

.field public e:Lx3/w;

.field public f:Le4/f;

.field public g:Lj4/g;

.field public h:Lj4/f;

.field public i:Z

.field public j:Z

.field public k:I

.field public l:I

.field public m:I

.field public n:I

.field public final o:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/ref/Reference<",
            "Lb4/e;",
            ">;>;"
        }
    .end annotation
.end field

.field public p:J

.field public final q:Lx3/b0;


# direct methods
.method public constructor <init>(Lb4/j;Lx3/b0;)V
    .locals 1

    const-string v0, "connectionPool"

    invoke-static {p1, v0}, Ls/d;->z(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p1, "route"

    invoke-static {p2, p1}, Ls/d;->z(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Le4/f$c;-><init>()V

    iput-object p2, p0, Lb4/i;->q:Lx3/b0;

    const/4 p1, 0x1

    iput p1, p0, Lb4/i;->n:I

    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, Lb4/i;->o:Ljava/util/List;

    const-wide p1, 0x7fffffffffffffffL

    iput-wide p1, p0, Lb4/i;->p:J

    return-void
.end method


# virtual methods
.method public declared-synchronized a(Le4/f;Le4/s;)V
    .locals 1

    monitor-enter p0

    :try_start_0
    const-string v0, "connection"

    invoke-static {p1, v0}, Ls/d;->z(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p1, "settings"

    invoke-static {p2, p1}, Ls/d;->z(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iget p1, p2, Le4/s;->a:I

    and-int/lit8 p1, p1, 0x10

    if-eqz p1, :cond_0

    iget-object p1, p2, Le4/s;->b:[I

    const/4 p2, 0x4

    aget p1, p1, p2

    goto :goto_0

    :cond_0
    const p1, 0x7fffffff

    .line 2
    :goto_0
    iput p1, p0, Lb4/i;->n:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    return-void

    :catchall_0
    move-exception p1

    monitor-exit p0

    throw p1
.end method

.method public b(Le4/o;)V
    .locals 2

    const-string v0, "stream"

    invoke-static {p1, v0}, Ls/d;->z(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, Le4/b;->k:Le4/b;

    const/4 v1, 0x0

    invoke-virtual {p1, v0, v1}, Le4/o;->c(Le4/b;Ljava/io/IOException;)V

    return-void
.end method

.method public final c(IIIIZLx3/d;Lx3/o;)V
    .locals 16

    move-object/from16 v7, p0

    move-object/from16 v8, p6

    move-object/from16 v9, p7

    const-string v10, "proxy"

    const-string v11, "inetSocketAddress"

    const-string v0, "call"

    invoke-static {v8, v0}, Ls/d;->z(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "eventListener"

    invoke-static {v9, v0}, Ls/d;->z(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, v7, Lb4/i;->e:Lx3/w;

    const/4 v12, 0x1

    if-nez v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    if-eqz v0, :cond_13

    iget-object v0, v7, Lb4/i;->q:Lx3/b0;

    .line 1
    iget-object v0, v0, Lx3/b0;->a:Lx3/a;

    .line 2
    iget-object v0, v0, Lx3/a;->c:Ljava/util/List;

    .line 3
    new-instance v13, Lb4/b;

    invoke-direct {v13, v0}, Lb4/b;-><init>(Ljava/util/List;)V

    iget-object v1, v7, Lb4/i;->q:Lx3/b0;

    .line 4
    iget-object v1, v1, Lx3/b0;->a:Lx3/a;

    .line 5
    iget-object v2, v1, Lx3/a;->f:Ljavax/net/ssl/SSLSocketFactory;

    if-nez v2, :cond_3

    .line 6
    sget-object v1, Lx3/j;->f:Lx3/j;

    invoke-interface {v0, v1}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2

    iget-object v0, v7, Lb4/i;->q:Lx3/b0;

    .line 7
    iget-object v0, v0, Lx3/b0;->a:Lx3/a;

    .line 8
    iget-object v0, v0, Lx3/a;->a:Lx3/s;

    .line 9
    iget-object v0, v0, Lx3/s;->e:Ljava/lang/String;

    .line 10
    sget-object v1, Lf4/h;->c:Lf4/h$a;

    .line 11
    sget-object v1, Lf4/h;->a:Lf4/h;

    .line 12
    invoke-virtual {v1, v0}, Lf4/h;->h(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_1

    goto :goto_1

    :cond_1
    new-instance v1, Lb4/l;

    new-instance v2, Ljava/net/UnknownServiceException;

    const-string v3, "CLEARTEXT communication to "

    const-string v4, " not permitted by network security policy"

    invoke-static {v3, v0, v4}, Landroidx/activity/result/a;->j(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {v2, v0}, Ljava/net/UnknownServiceException;-><init>(Ljava/lang/String;)V

    invoke-direct {v1, v2}, Lb4/l;-><init>(Ljava/io/IOException;)V

    throw v1

    :cond_2
    new-instance v0, Lb4/l;

    new-instance v1, Ljava/net/UnknownServiceException;

    const-string v2, "CLEARTEXT communication not enabled for client"

    invoke-direct {v1, v2}, Ljava/net/UnknownServiceException;-><init>(Ljava/lang/String;)V

    invoke-direct {v0, v1}, Lb4/l;-><init>(Ljava/io/IOException;)V

    throw v0

    .line 13
    :cond_3
    iget-object v0, v1, Lx3/a;->b:Ljava/util/List;

    .line 14
    sget-object v1, Lx3/w;->k:Lx3/w;

    invoke-interface {v0, v1}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_12

    :goto_1
    const/4 v14, 0x0

    move-object v15, v14

    :goto_2
    :try_start_0
    iget-object v0, v7, Lb4/i;->q:Lx3/b0;

    invoke-virtual {v0}, Lx3/b0;->a()Z

    move-result v0

    if-eqz v0, :cond_5

    move-object/from16 v1, p0

    move/from16 v2, p1

    move/from16 v3, p2

    move/from16 v4, p3

    move-object/from16 v5, p6

    move-object/from16 v6, p7

    invoke-virtual/range {v1 .. v6}, Lb4/i;->f(IIILx3/d;Lx3/o;)V

    iget-object v0, v7, Lb4/i;->b:Ljava/net/Socket;
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_2

    if-nez v0, :cond_4

    goto :goto_5

    :cond_4
    move/from16 v1, p1

    move/from16 v2, p2

    goto :goto_4

    :goto_3
    move/from16 v1, p1

    move/from16 v2, p2

    goto :goto_7

    :cond_5
    move/from16 v1, p1

    move/from16 v2, p2

    :try_start_1
    invoke-virtual {v7, v1, v2, v8, v9}, Lb4/i;->e(IILx3/d;Lx3/o;)V
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_1

    :goto_4
    move/from16 v3, p4

    :try_start_2
    invoke-virtual {v7, v13, v3, v8, v9}, Lb4/i;->g(Lb4/b;ILx3/d;Lx3/o;)V

    iget-object v0, v7, Lb4/i;->q:Lx3/b0;

    .line 15
    iget-object v4, v0, Lx3/b0;->c:Ljava/net/InetSocketAddress;

    .line 16
    iget-object v0, v0, Lx3/b0;->b:Ljava/net/Proxy;

    .line 17
    invoke-static {v4, v11}, Ls/d;->z(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v0, v10}, Ls/d;->z(Ljava/lang/Object;Ljava/lang/String;)V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_0

    .line 18
    :goto_5
    iget-object v0, v7, Lb4/i;->q:Lx3/b0;

    invoke-virtual {v0}, Lx3/b0;->a()Z

    move-result v0

    if-eqz v0, :cond_7

    iget-object v0, v7, Lb4/i;->b:Ljava/net/Socket;

    if-eqz v0, :cond_6

    goto :goto_6

    :cond_6
    new-instance v0, Lb4/l;

    new-instance v1, Ljava/net/ProtocolException;

    const-string v2, "Too many tunnel connections attempted: 21"

    invoke-direct {v1, v2}, Ljava/net/ProtocolException;-><init>(Ljava/lang/String;)V

    invoke-direct {v0, v1}, Lb4/l;-><init>(Ljava/io/IOException;)V

    throw v0

    :cond_7
    :goto_6
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    move-result-wide v0

    iput-wide v0, v7, Lb4/i;->p:J

    return-void

    :catch_0
    move-exception v0

    goto :goto_8

    :catch_1
    move-exception v0

    :goto_7
    move/from16 v3, p4

    goto :goto_8

    :catch_2
    move-exception v0

    goto :goto_3

    :goto_8
    iget-object v4, v7, Lb4/i;->c:Ljava/net/Socket;

    if-eqz v4, :cond_8

    invoke-static {v4}, Ly3/c;->e(Ljava/net/Socket;)V

    :cond_8
    iget-object v4, v7, Lb4/i;->b:Ljava/net/Socket;

    if-eqz v4, :cond_9

    invoke-static {v4}, Ly3/c;->e(Ljava/net/Socket;)V

    :cond_9
    iput-object v14, v7, Lb4/i;->c:Ljava/net/Socket;

    iput-object v14, v7, Lb4/i;->b:Ljava/net/Socket;

    iput-object v14, v7, Lb4/i;->g:Lj4/g;

    iput-object v14, v7, Lb4/i;->h:Lj4/f;

    iput-object v14, v7, Lb4/i;->d:Lx3/q;

    iput-object v14, v7, Lb4/i;->e:Lx3/w;

    iput-object v14, v7, Lb4/i;->f:Le4/f;

    iput v12, v7, Lb4/i;->n:I

    iget-object v4, v7, Lb4/i;->q:Lx3/b0;

    .line 19
    iget-object v5, v4, Lx3/b0;->c:Ljava/net/InetSocketAddress;

    .line 20
    iget-object v4, v4, Lx3/b0;->b:Ljava/net/Proxy;

    .line 21
    invoke-static {v5, v11}, Ls/d;->z(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v4, v10}, Ls/d;->z(Ljava/lang/Object;Ljava/lang/String;)V

    if-nez v15, :cond_a

    .line 22
    new-instance v15, Lb4/l;

    invoke-direct {v15, v0}, Lb4/l;-><init>(Ljava/io/IOException;)V

    goto :goto_9

    .line 23
    :cond_a
    iget-object v4, v15, Lb4/l;->g:Ljava/io/IOException;

    invoke-static {v4, v0}, Lv2/e;->d(Ljava/lang/Throwable;Ljava/lang/Throwable;)V

    iput-object v0, v15, Lb4/l;->f:Ljava/io/IOException;

    :goto_9
    if-eqz p5, :cond_11

    .line 24
    iput-boolean v12, v13, Lb4/b;->c:Z

    iget-boolean v4, v13, Lb4/b;->b:Z

    if-nez v4, :cond_b

    goto :goto_a

    :cond_b
    instance-of v4, v0, Ljava/net/ProtocolException;

    if-eqz v4, :cond_c

    goto :goto_a

    :cond_c
    instance-of v4, v0, Ljava/io/InterruptedIOException;

    if-eqz v4, :cond_d

    goto :goto_a

    :cond_d
    instance-of v4, v0, Ljavax/net/ssl/SSLHandshakeException;

    if-eqz v4, :cond_e

    invoke-virtual {v0}, Ljava/io/IOException;->getCause()Ljava/lang/Throwable;

    move-result-object v4

    instance-of v4, v4, Ljava/security/cert/CertificateException;

    if-eqz v4, :cond_e

    goto :goto_a

    :cond_e
    instance-of v4, v0, Ljavax/net/ssl/SSLPeerUnverifiedException;

    if-eqz v4, :cond_f

    goto :goto_a

    :cond_f
    instance-of v0, v0, Ljavax/net/ssl/SSLException;

    if-eqz v0, :cond_10

    const/4 v0, 0x1

    goto :goto_b

    :cond_10
    :goto_a
    const/4 v0, 0x0

    :goto_b
    if-eqz v0, :cond_11

    goto/16 :goto_2

    .line 25
    :cond_11
    throw v15

    :cond_12
    new-instance v0, Lb4/l;

    new-instance v1, Ljava/net/UnknownServiceException;

    const-string v2, "H2_PRIOR_KNOWLEDGE cannot be used with HTTPS"

    invoke-direct {v1, v2}, Ljava/net/UnknownServiceException;-><init>(Ljava/lang/String;)V

    invoke-direct {v0, v1}, Lb4/l;-><init>(Ljava/io/IOException;)V

    throw v0

    :cond_13
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "already connected"

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public final d(Lx3/v;Lx3/b0;Ljava/io/IOException;)V
    .locals 3

    const-string v0, "client"

    invoke-static {p1, v0}, Ls/d;->z(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "failedRoute"

    invoke-static {p2, v0}, Ls/d;->z(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iget-object v0, p2, Lx3/b0;->b:Ljava/net/Proxy;

    .line 2
    invoke-virtual {v0}, Ljava/net/Proxy;->type()Ljava/net/Proxy$Type;

    move-result-object v0

    sget-object v1, Ljava/net/Proxy$Type;->DIRECT:Ljava/net/Proxy$Type;

    if-eq v0, v1, :cond_0

    .line 3
    iget-object v0, p2, Lx3/b0;->a:Lx3/a;

    .line 4
    iget-object v1, v0, Lx3/a;->k:Ljava/net/ProxySelector;

    .line 5
    iget-object v0, v0, Lx3/a;->a:Lx3/s;

    .line 6
    invoke-virtual {v0}, Lx3/s;->g()Ljava/net/URI;

    move-result-object v0

    .line 7
    iget-object v2, p2, Lx3/b0;->b:Ljava/net/Proxy;

    .line 8
    invoke-virtual {v2}, Ljava/net/Proxy;->address()Ljava/net/SocketAddress;

    move-result-object v2

    invoke-virtual {v1, v0, v2, p3}, Ljava/net/ProxySelector;->connectFailed(Ljava/net/URI;Ljava/net/SocketAddress;Ljava/io/IOException;)V

    .line 9
    :cond_0
    iget-object p1, p1, Lx3/v;->D:Lb4/k;

    .line 10
    monitor-enter p1

    :try_start_0
    iget-object p3, p1, Lb4/k;->a:Ljava/util/Set;

    invoke-interface {p3, p2}, Ljava/util/Set;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p1

    return-void

    :catchall_0
    move-exception p2

    monitor-exit p1

    throw p2
.end method

.method public final e(IILx3/d;Lx3/o;)V
    .locals 4

    iget-object v0, p0, Lb4/i;->q:Lx3/b0;

    .line 1
    iget-object v1, v0, Lx3/b0;->b:Ljava/net/Proxy;

    .line 2
    iget-object v0, v0, Lx3/b0;->a:Lx3/a;

    .line 3
    invoke-virtual {v1}, Ljava/net/Proxy;->type()Ljava/net/Proxy$Type;

    move-result-object v2

    if-nez v2, :cond_0

    goto :goto_0

    :cond_0
    sget-object v3, Lb4/f;->a:[I

    invoke-virtual {v2}, Ljava/net/Proxy$Type;->ordinal()I

    move-result v2

    aget v2, v3, v2

    const/4 v3, 0x1

    if-eq v2, v3, :cond_1

    const/4 v3, 0x2

    if-eq v2, v3, :cond_1

    :goto_0
    new-instance v0, Ljava/net/Socket;

    invoke-direct {v0, v1}, Ljava/net/Socket;-><init>(Ljava/net/Proxy;)V

    goto :goto_1

    .line 4
    :cond_1
    iget-object v0, v0, Lx3/a;->e:Ljavax/net/SocketFactory;

    .line 5
    invoke-virtual {v0}, Ljavax/net/SocketFactory;->createSocket()Ljava/net/Socket;

    move-result-object v0

    invoke-static {v0}, Ls/d;->x(Ljava/lang/Object;)V

    :goto_1
    iput-object v0, p0, Lb4/i;->b:Ljava/net/Socket;

    iget-object v1, p0, Lb4/i;->q:Lx3/b0;

    .line 6
    iget-object v1, v1, Lx3/b0;->c:Ljava/net/InetSocketAddress;

    .line 7
    invoke-static {p4}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    const-string p4, "call"

    .line 8
    invoke-static {p3, p4}, Ls/d;->z(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p3, "inetSocketAddress"

    invoke-static {v1, p3}, Ls/d;->z(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    invoke-virtual {v0, p2}, Ljava/net/Socket;->setSoTimeout(I)V

    :try_start_0
    sget-object p2, Lf4/h;->c:Lf4/h$a;

    .line 10
    sget-object p2, Lf4/h;->a:Lf4/h;

    .line 11
    iget-object p3, p0, Lb4/i;->q:Lx3/b0;

    .line 12
    iget-object p3, p3, Lx3/b0;->c:Ljava/net/InetSocketAddress;

    .line 13
    invoke-virtual {p2, v0, p3, p1}, Lf4/h;->e(Ljava/net/Socket;Ljava/net/InetSocketAddress;I)V
    :try_end_0
    .catch Ljava/net/ConnectException; {:try_start_0 .. :try_end_0} :catch_1

    :try_start_1
    invoke-static {v0}, Ls/d;->d0(Ljava/net/Socket;)Lj4/y;

    move-result-object p1

    invoke-static {p1}, Ls/d;->s(Lj4/y;)Lj4/g;

    move-result-object p1

    iput-object p1, p0, Lb4/i;->g:Lj4/g;

    invoke-static {v0}, Ls/d;->c0(Ljava/net/Socket;)Lj4/w;

    move-result-object p1

    invoke-static {p1}, Ls/d;->r(Lj4/w;)Lj4/f;

    move-result-object p1

    iput-object p1, p0, Lb4/i;->h:Lj4/f;
    :try_end_1
    .catch Ljava/lang/NullPointerException; {:try_start_1 .. :try_end_1} :catch_0

    goto :goto_2

    :catch_0
    move-exception p1

    invoke-virtual {p1}, Ljava/lang/NullPointerException;->getMessage()Ljava/lang/String;

    move-result-object p2

    const-string p3, "throw with null exception"

    invoke-static {p2, p3}, Ls/d;->q(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_2

    :goto_2
    return-void

    :cond_2
    new-instance p2, Ljava/io/IOException;

    invoke-direct {p2, p1}, Ljava/io/IOException;-><init>(Ljava/lang/Throwable;)V

    throw p2

    :catch_1
    move-exception p1

    new-instance p2, Ljava/net/ConnectException;

    const-string p3, "Failed to connect to "

    invoke-static {p3}, Landroidx/activity/result/a;->l(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p3

    iget-object p4, p0, Lb4/i;->q:Lx3/b0;

    .line 14
    iget-object p4, p4, Lx3/b0;->c:Ljava/net/InetSocketAddress;

    .line 15
    invoke-virtual {p3, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p3

    invoke-direct {p2, p3}, Ljava/net/ConnectException;-><init>(Ljava/lang/String;)V

    invoke-virtual {p2, p1}, Ljava/net/ConnectException;->initCause(Ljava/lang/Throwable;)Ljava/lang/Throwable;

    throw p2
.end method

.method public final f(IIILx3/d;Lx3/o;)V
    .locals 19

    move-object/from16 v0, p0

    move/from16 v1, p2

    .line 1
    new-instance v2, Lx3/x$a;

    invoke-direct {v2}, Lx3/x$a;-><init>()V

    iget-object v3, v0, Lb4/i;->q:Lx3/b0;

    .line 2
    iget-object v3, v3, Lx3/b0;->a:Lx3/a;

    .line 3
    iget-object v3, v3, Lx3/a;->a:Lx3/s;

    .line 4
    invoke-virtual {v2, v3}, Lx3/x$a;->d(Lx3/s;)Lx3/x$a;

    const-string v3, "CONNECT"

    const/4 v4, 0x0

    invoke-virtual {v2, v3, v4}, Lx3/x$a;->c(Ljava/lang/String;Landroidx/activity/result/d;)Lx3/x$a;

    iget-object v3, v0, Lb4/i;->q:Lx3/b0;

    .line 5
    iget-object v3, v3, Lx3/b0;->a:Lx3/a;

    .line 6
    iget-object v3, v3, Lx3/a;->a:Lx3/s;

    const/4 v5, 0x1

    .line 7
    invoke-static {v3, v5}, Ly3/c;->w(Lx3/s;Z)Ljava/lang/String;

    move-result-object v3

    const-string v6, "Host"

    invoke-virtual {v2, v6, v3}, Lx3/x$a;->b(Ljava/lang/String;Ljava/lang/String;)Lx3/x$a;

    const-string v3, "Proxy-Connection"

    const-string v6, "Keep-Alive"

    invoke-virtual {v2, v3, v6}, Lx3/x$a;->b(Ljava/lang/String;Ljava/lang/String;)Lx3/x$a;

    const-string v3, "User-Agent"

    const-string v6, "okhttp/4.9.0"

    invoke-virtual {v2, v3, v6}, Lx3/x$a;->b(Ljava/lang/String;Ljava/lang/String;)Lx3/x$a;

    invoke-virtual {v2}, Lx3/x$a;->a()Lx3/x;

    move-result-object v2

    new-instance v3, Lx3/y$a;

    invoke-direct {v3}, Lx3/y$a;-><init>()V

    invoke-virtual {v3, v2}, Lx3/y$a;->g(Lx3/x;)Lx3/y$a;

    sget-object v6, Lx3/w;->h:Lx3/w;

    invoke-virtual {v3, v6}, Lx3/y$a;->f(Lx3/w;)Lx3/y$a;

    const/16 v6, 0x197

    .line 8
    iput v6, v3, Lx3/y$a;->c:I

    const-string v6, "Preemptive Authenticate"

    .line 9
    invoke-virtual {v3, v6}, Lx3/y$a;->e(Ljava/lang/String;)Lx3/y$a;

    sget-object v6, Ly3/c;->c:Lx3/a0;

    .line 10
    iput-object v6, v3, Lx3/y$a;->g:Lx3/a0;

    const-wide/16 v6, -0x1

    .line 11
    iput-wide v6, v3, Lx3/y$a;->k:J

    .line 12
    iput-wide v6, v3, Lx3/y$a;->l:J

    .line 13
    iget-object v6, v3, Lx3/y$a;->f:Lx3/r$a;

    invoke-static {v6}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    sget-object v7, Lx3/r;->g:Lx3/r$b;

    const-string v8, "Proxy-Authenticate"

    .line 15
    invoke-virtual {v7, v8}, Lx3/r$b;->a(Ljava/lang/String;)V

    const-string v9, "OkHttp-Preemptive"

    .line 16
    invoke-virtual {v7, v9, v8}, Lx3/r$b;->b(Ljava/lang/String;Ljava/lang/String;)V

    .line 17
    invoke-virtual {v6, v8}, Lx3/r$a;->c(Ljava/lang/String;)Lx3/r$a;

    invoke-virtual {v6, v8, v9}, Lx3/r$a;->a(Ljava/lang/String;Ljava/lang/String;)Lx3/r$a;

    .line 18
    invoke-virtual {v3}, Lx3/y$a;->a()Lx3/y;

    move-result-object v3

    iget-object v6, v0, Lb4/i;->q:Lx3/b0;

    .line 19
    iget-object v7, v6, Lx3/b0;->a:Lx3/a;

    .line 20
    iget-object v7, v7, Lx3/a;->i:Lx3/b;

    .line 21
    invoke-interface {v7, v6, v3}, Lx3/b;->a(Lx3/b0;Lx3/y;)Lx3/x;

    move-result-object v3

    if-eqz v3, :cond_0

    move-object v2, v3

    .line 22
    :cond_0
    iget-object v3, v2, Lx3/x;->b:Lx3/s;

    const/4 v6, 0x0

    :goto_0
    const/16 v7, 0x15

    if-ge v6, v7, :cond_8

    move/from16 v7, p1

    move-object/from16 v8, p4

    move-object/from16 v9, p5

    .line 23
    invoke-virtual {v0, v7, v1, v8, v9}, Lb4/i;->e(IILx3/d;Lx3/o;)V

    .line 24
    new-instance v10, Ljava/lang/StringBuilder;

    invoke-direct {v10}, Ljava/lang/StringBuilder;-><init>()V

    const-string v11, "CONNECT "

    invoke-virtual {v10, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {v3, v5}, Ly3/c;->w(Lx3/s;Z)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v10, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v5, " HTTP/1.1"

    invoke-virtual {v10, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    :goto_1
    iget-object v10, v0, Lb4/i;->g:Lj4/g;

    invoke-static {v10}, Ls/d;->x(Ljava/lang/Object;)V

    iget-object v11, v0, Lb4/i;->h:Lj4/f;

    invoke-static {v11}, Ls/d;->x(Ljava/lang/Object;)V

    new-instance v12, Ld4/b;

    invoke-direct {v12, v4, v0, v10, v11}, Ld4/b;-><init>(Lx3/v;Lb4/i;Lj4/g;Lj4/f;)V

    invoke-interface {v10}, Lj4/y;->c()Lj4/z;

    move-result-object v4

    int-to-long v13, v1

    sget-object v15, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    invoke-virtual {v4, v13, v14, v15}, Lj4/z;->g(JLjava/util/concurrent/TimeUnit;)Lj4/z;

    invoke-interface {v11}, Lj4/w;->c()Lj4/z;

    move-result-object v4

    move/from16 v13, p3

    int-to-long v7, v13

    invoke-virtual {v4, v7, v8, v15}, Lj4/z;->g(JLjava/util/concurrent/TimeUnit;)Lj4/z;

    .line 25
    iget-object v4, v2, Lx3/x;->d:Lx3/r;

    .line 26
    invoke-virtual {v12, v4, v5}, Ld4/b;->k(Lx3/r;Ljava/lang/String;)V

    .line 27
    invoke-interface {v11}, Lj4/f;->flush()V

    const/4 v4, 0x0

    .line 28
    invoke-virtual {v12, v4}, Ld4/b;->g(Z)Lx3/y$a;

    move-result-object v4

    invoke-static {v4}, Ls/d;->x(Ljava/lang/Object;)V

    invoke-virtual {v4, v2}, Lx3/y$a;->g(Lx3/x;)Lx3/y$a;

    invoke-virtual {v4}, Lx3/y$a;->a()Lx3/y;

    move-result-object v2

    .line 29
    invoke-static {v2}, Ly3/c;->k(Lx3/y;)J

    move-result-wide v7

    const-wide/16 v16, -0x1

    cmp-long v4, v7, v16

    if-nez v4, :cond_1

    goto :goto_2

    :cond_1
    invoke-virtual {v12, v7, v8}, Ld4/b;->j(J)Lj4/y;

    move-result-object v4

    const v7, 0x7fffffff

    invoke-static {v4, v7, v15}, Ly3/c;->u(Lj4/y;ILjava/util/concurrent/TimeUnit;)Z

    check-cast v4, Ld4/b$d;

    invoke-virtual {v4}, Ld4/b$d;->close()V

    .line 30
    :goto_2
    iget v4, v2, Lx3/y;->i:I

    const/16 v7, 0xc8

    if-eq v4, v7, :cond_5

    const/16 v7, 0x197

    if-ne v4, v7, :cond_4

    .line 31
    iget-object v4, v0, Lb4/i;->q:Lx3/b0;

    .line 32
    iget-object v7, v4, Lx3/b0;->a:Lx3/a;

    .line 33
    iget-object v7, v7, Lx3/a;->i:Lx3/b;

    .line 34
    invoke-interface {v7, v4, v2}, Lx3/b;->a(Lx3/b0;Lx3/y;)Lx3/x;

    move-result-object v4

    if-eqz v4, :cond_3

    const/4 v7, 0x2

    const-string v8, "Connection"

    const/4 v10, 0x0

    invoke-static {v2, v8, v10, v7}, Lx3/y;->y(Lx3/y;Ljava/lang/String;Ljava/lang/String;I)Ljava/lang/String;

    move-result-object v2

    const-string v7, "close"

    const/4 v8, 0x1

    invoke-static {v7, v2, v8}, Lw3/g;->o0(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result v2

    if-eqz v2, :cond_2

    move-object v2, v4

    goto :goto_3

    :cond_2
    const/4 v2, 0x0

    move/from16 v7, p1

    move-object/from16 v8, p4

    move-object/from16 v18, v4

    move-object v4, v2

    move-object/from16 v2, v18

    goto/16 :goto_1

    :cond_3
    new-instance v1, Ljava/io/IOException;

    const-string v2, "Failed to authenticate with proxy"

    invoke-direct {v1, v2}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_4
    new-instance v1, Ljava/io/IOException;

    const-string v3, "Unexpected response code for CONNECT: "

    invoke-static {v3}, Landroidx/activity/result/a;->l(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    .line 35
    iget v2, v2, Lx3/y;->i:I

    .line 36
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-direct {v1, v2}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_5
    invoke-interface {v10}, Lj4/g;->b()Lj4/e;

    move-result-object v2

    invoke-virtual {v2}, Lj4/e;->r()Z

    move-result v2

    if-eqz v2, :cond_7

    invoke-interface {v11}, Lj4/f;->b()Lj4/e;

    move-result-object v2

    invoke-virtual {v2}, Lj4/e;->r()Z

    move-result v2

    if-eqz v2, :cond_7

    const/4 v2, 0x0

    :goto_3
    if-eqz v2, :cond_8

    .line 37
    iget-object v4, v0, Lb4/i;->b:Ljava/net/Socket;

    if-eqz v4, :cond_6

    invoke-static {v4}, Ly3/c;->e(Ljava/net/Socket;)V

    :cond_6
    const/4 v4, 0x0

    iput-object v4, v0, Lb4/i;->b:Ljava/net/Socket;

    iput-object v4, v0, Lb4/i;->h:Lj4/f;

    iput-object v4, v0, Lb4/i;->g:Lj4/g;

    iget-object v5, v0, Lb4/i;->q:Lx3/b0;

    .line 38
    iget-object v7, v5, Lx3/b0;->c:Ljava/net/InetSocketAddress;

    .line 39
    iget-object v5, v5, Lx3/b0;->b:Ljava/net/Proxy;

    const-string v8, "inetSocketAddress"

    .line 40
    invoke-static {v7, v8}, Ls/d;->z(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v7, "proxy"

    invoke-static {v5, v7}, Ls/d;->z(Ljava/lang/Object;Ljava/lang/String;)V

    add-int/lit8 v6, v6, 0x1

    const/4 v5, 0x1

    goto/16 :goto_0

    .line 41
    :cond_7
    new-instance v1, Ljava/io/IOException;

    const-string v2, "TLS tunnel buffered too many bytes!"

    invoke-direct {v1, v2}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_8
    return-void
.end method

.method public final g(Lb4/b;ILx3/d;Lx3/o;)V
    .locals 11

    sget-object p3, Lx3/w;->j:Lx3/w;

    sget-object p4, Lx3/w;->k:Lx3/w;

    sget-object v0, Lx3/w;->h:Lx3/w;

    iget-object v1, p0, Lb4/i;->q:Lx3/b0;

    .line 1
    iget-object v1, v1, Lx3/b0;->a:Lx3/a;

    .line 2
    iget-object v2, v1, Lx3/a;->f:Ljavax/net/ssl/SSLSocketFactory;

    if-nez v2, :cond_1

    .line 3
    iget-object p1, v1, Lx3/a;->b:Ljava/util/List;

    .line 4
    invoke-interface {p1, p4}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_0

    iget-object p1, p0, Lb4/i;->b:Ljava/net/Socket;

    iput-object p1, p0, Lb4/i;->c:Ljava/net/Socket;

    iput-object p4, p0, Lb4/i;->e:Lx3/w;

    invoke-virtual {p0, p2}, Lb4/i;->m(I)V

    return-void

    :cond_0
    iget-object p1, p0, Lb4/i;->b:Ljava/net/Socket;

    iput-object p1, p0, Lb4/i;->c:Ljava/net/Socket;

    iput-object v0, p0, Lb4/i;->e:Lx3/w;

    return-void

    :cond_1
    const/4 v3, 0x0

    .line 5
    :try_start_0
    invoke-static {v2}, Ls/d;->x(Ljava/lang/Object;)V

    iget-object v4, p0, Lb4/i;->b:Ljava/net/Socket;

    .line 6
    iget-object v5, v1, Lx3/a;->a:Lx3/s;

    .line 7
    iget-object v6, v5, Lx3/s;->e:Ljava/lang/String;

    .line 8
    iget v5, v5, Lx3/s;->f:I

    const/4 v7, 0x1

    .line 9
    invoke-virtual {v2, v4, v6, v5, v7}, Ljavax/net/ssl/SSLSocketFactory;->createSocket(Ljava/net/Socket;Ljava/lang/String;IZ)Ljava/net/Socket;

    move-result-object v2

    if-eqz v2, :cond_f

    check-cast v2, Ljavax/net/ssl/SSLSocket;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    :try_start_1
    invoke-virtual {p1, v2}, Lb4/b;->a(Ljavax/net/ssl/SSLSocket;)Lx3/j;

    move-result-object p1

    .line 10
    iget-boolean v4, p1, Lx3/j;->b:Z

    if-eqz v4, :cond_2

    .line 11
    sget-object v4, Lf4/h;->c:Lf4/h$a;

    .line 12
    sget-object v4, Lf4/h;->a:Lf4/h;

    .line 13
    iget-object v5, v1, Lx3/a;->a:Lx3/s;

    .line 14
    iget-object v5, v5, Lx3/s;->e:Ljava/lang/String;

    .line 15
    iget-object v6, v1, Lx3/a;->b:Ljava/util/List;

    .line 16
    invoke-virtual {v4, v2, v5, v6}, Lf4/h;->d(Ljavax/net/ssl/SSLSocket;Ljava/lang/String;Ljava/util/List;)V

    :cond_2
    invoke-virtual {v2}, Ljavax/net/ssl/SSLSocket;->startHandshake()V

    invoke-virtual {v2}, Ljavax/net/ssl/SSLSocket;->getSession()Ljavax/net/ssl/SSLSession;

    move-result-object v4

    const-string v5, "sslSocketSession"

    invoke-static {v4, v5}, Ls/d;->y(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v4}, Lx3/q;->a(Ljavax/net/ssl/SSLSession;)Lx3/q;

    move-result-object v5

    .line 17
    iget-object v6, v1, Lx3/a;->g:Ljavax/net/ssl/HostnameVerifier;

    .line 18
    invoke-static {v6}, Ls/d;->x(Ljava/lang/Object;)V

    .line 19
    iget-object v8, v1, Lx3/a;->a:Lx3/s;

    .line 20
    iget-object v8, v8, Lx3/s;->e:Ljava/lang/String;

    .line 21
    invoke-interface {v6, v8, v4}, Ljavax/net/ssl/HostnameVerifier;->verify(Ljava/lang/String;Ljavax/net/ssl/SSLSession;)Z

    move-result v4

    if-nez v4, :cond_5

    invoke-virtual {v5}, Lx3/q;->c()Ljava/util/List;

    move-result-object p1

    invoke-interface {p1}, Ljava/util/Collection;->isEmpty()Z

    move-result p2

    xor-int/2addr p2, v7

    if-eqz p2, :cond_4

    const/4 p2, 0x0

    invoke-interface {p1, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p1

    if-nez p1, :cond_3

    new-instance p1, Ljava/lang/NullPointerException;

    const-string p2, "null cannot be cast to non-null type java.security.cert.X509Certificate"

    invoke-direct {p1, p2}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_3
    check-cast p1, Ljava/security/cert/X509Certificate;

    new-instance p2, Ljavax/net/ssl/SSLPeerUnverifiedException;

    new-instance p3, Ljava/lang/StringBuilder;

    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    const-string p4, "\n              |Hostname "

    invoke-virtual {p3, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 22
    iget-object p4, v1, Lx3/a;->a:Lx3/s;

    .line 23
    iget-object p4, p4, Lx3/s;->e:Ljava/lang/String;

    .line 24
    invoke-virtual {p3, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p4, " not verified:\n              |    certificate: "

    invoke-virtual {p3, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    sget-object p4, Lx3/f;->d:Lx3/f$a;

    invoke-virtual {p4, p1}, Lx3/f$a;->a(Ljava/security/cert/Certificate;)Ljava/lang/String;

    move-result-object p4

    invoke-virtual {p3, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p4, "\n              |    DN: "

    invoke-virtual {p3, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/security/cert/X509Certificate;->getSubjectDN()Ljava/security/Principal;

    move-result-object p4

    const-string v0, "cert.subjectDN"

    invoke-static {p4, v0}, Ls/d;->y(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {p4}, Ljava/security/Principal;->getName()Ljava/lang/String;

    move-result-object p4

    invoke-virtual {p3, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p4, "\n              |    subjectAltNames: "

    invoke-virtual {p3, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    sget-object p4, Li4/c;->a:Li4/c;

    const/4 v0, 0x7

    .line 25
    invoke-virtual {p4, p1, v0}, Li4/c;->a(Ljava/security/cert/X509Certificate;I)Ljava/util/List;

    move-result-object v0

    const/4 v1, 0x2

    invoke-virtual {p4, p1, v1}, Li4/c;->a(Ljava/security/cert/X509Certificate;I)Ljava/util/List;

    move-result-object p1

    .line 26
    new-instance p4, Ljava/util/ArrayList;

    invoke-interface {v0}, Ljava/util/Collection;->size()I

    move-result v1

    invoke-interface {p1}, Ljava/util/Collection;->size()I

    move-result v4

    add-int/2addr v4, v1

    invoke-direct {p4, v4}, Ljava/util/ArrayList;-><init>(I)V

    invoke-virtual {p4, v0}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    invoke-virtual {p4, p1}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 27
    invoke-virtual {p3, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string p1, "\n              "

    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1, v3, v7}, Ln3/d;->m0(Ljava/lang/String;Ljava/lang/String;I)Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Ljavax/net/ssl/SSLPeerUnverifiedException;-><init>(Ljava/lang/String;)V

    throw p2

    :cond_4
    new-instance p1, Ljavax/net/ssl/SSLPeerUnverifiedException;

    new-instance p2, Ljava/lang/StringBuilder;

    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    const-string p3, "Hostname "

    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    iget-object p3, v1, Lx3/a;->a:Lx3/s;

    .line 29
    iget-object p3, p3, Lx3/s;->e:Ljava/lang/String;

    .line 30
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p3, " not verified (no certificates)"

    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljavax/net/ssl/SSLPeerUnverifiedException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 31
    :cond_5
    iget-object v4, v1, Lx3/a;->h:Lx3/f;

    .line 32
    invoke-static {v4}, Ls/d;->x(Ljava/lang/Object;)V

    new-instance v6, Lx3/q;

    .line 33
    iget-object v7, v5, Lx3/q;->b:Lx3/c0;

    .line 34
    iget-object v8, v5, Lx3/q;->c:Lx3/h;

    .line 35
    iget-object v9, v5, Lx3/q;->d:Ljava/util/List;

    .line 36
    new-instance v10, Lb4/g;

    invoke-direct {v10, v4, v5, v1}, Lb4/g;-><init>(Lx3/f;Lx3/q;Lx3/a;)V

    invoke-direct {v6, v7, v8, v9, v10}, Lx3/q;-><init>(Lx3/c0;Lx3/h;Ljava/util/List;Lr3/a;)V

    iput-object v6, p0, Lb4/i;->d:Lx3/q;

    .line 37
    iget-object v1, v1, Lx3/a;->a:Lx3/s;

    .line 38
    iget-object v1, v1, Lx3/s;->e:Ljava/lang/String;

    .line 39
    new-instance v5, Lb4/h;

    invoke-direct {v5, p0}, Lb4/h;-><init>(Lb4/i;)V

    invoke-virtual {v4, v1, v5}, Lx3/f;->a(Ljava/lang/String;Lr3/a;)V

    .line 40
    iget-boolean p1, p1, Lx3/j;->b:Z

    if-eqz p1, :cond_6

    .line 41
    sget-object p1, Lf4/h;->c:Lf4/h$a;

    .line 42
    sget-object p1, Lf4/h;->a:Lf4/h;

    .line 43
    invoke-virtual {p1, v2}, Lf4/h;->f(Ljavax/net/ssl/SSLSocket;)Ljava/lang/String;

    move-result-object v3

    :cond_6
    iput-object v2, p0, Lb4/i;->c:Ljava/net/Socket;

    invoke-static {v2}, Ls/d;->d0(Ljava/net/Socket;)Lj4/y;

    move-result-object p1

    .line 44
    new-instance v1, Lj4/s;

    invoke-direct {v1, p1}, Lj4/s;-><init>(Lj4/y;)V

    .line 45
    iput-object v1, p0, Lb4/i;->g:Lj4/g;

    invoke-static {v2}, Ls/d;->c0(Ljava/net/Socket;)Lj4/w;

    move-result-object p1

    invoke-static {p1}, Ls/d;->r(Lj4/w;)Lj4/f;

    move-result-object p1

    iput-object p1, p0, Lb4/i;->h:Lj4/f;

    if-eqz v3, :cond_d

    .line 46
    sget-object p1, Lx3/w;->g:Lx3/w;

    const-string v1, "http/1.0"

    invoke-static {v3, v1}, Ls/d;->q(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_7

    move-object p4, p1

    goto :goto_0

    :cond_7
    const-string p1, "http/1.1"

    invoke-static {v3, p1}, Ls/d;->q(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_8

    goto :goto_1

    :cond_8
    const-string p1, "h2_prior_knowledge"

    invoke-static {v3, p1}, Ls/d;->q(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_9

    goto :goto_0

    :cond_9
    const-string p1, "h2"

    invoke-static {v3, p1}, Ls/d;->q(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_a

    move-object p4, p3

    goto :goto_0

    :cond_a
    sget-object p4, Lx3/w;->i:Lx3/w;

    const-string p1, "spdy/3.1"

    invoke-static {v3, p1}, Ls/d;->q(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_b

    goto :goto_0

    :cond_b
    sget-object p4, Lx3/w;->l:Lx3/w;

    const-string p1, "quic"

    invoke-static {v3, p1}, Ls/d;->q(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_c

    :goto_0
    move-object v0, p4

    goto :goto_1

    :cond_c
    new-instance p1, Ljava/io/IOException;

    new-instance p2, Ljava/lang/StringBuilder;

    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    const-string p3, "Unexpected protocol: "

    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 47
    :cond_d
    :goto_1
    iput-object v0, p0, Lb4/i;->e:Lx3/w;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    sget-object p1, Lf4/h;->c:Lf4/h$a;

    .line 48
    sget-object p1, Lf4/h;->a:Lf4/h;

    .line 49
    invoke-virtual {p1, v2}, Lf4/h;->a(Ljavax/net/ssl/SSLSocket;)V

    .line 50
    iget-object p1, p0, Lb4/i;->e:Lx3/w;

    if-ne p1, p3, :cond_e

    invoke-virtual {p0, p2}, Lb4/i;->m(I)V

    :cond_e
    return-void

    :catchall_0
    move-exception p1

    move-object v3, v2

    goto :goto_2

    .line 51
    :cond_f
    :try_start_2
    new-instance p1, Ljava/lang/NullPointerException;

    const-string p2, "null cannot be cast to non-null type javax.net.ssl.SSLSocket"

    invoke-direct {p1, p2}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw p1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    :catchall_1
    move-exception p1

    :goto_2
    if-eqz v3, :cond_10

    sget-object p2, Lf4/h;->c:Lf4/h$a;

    .line 52
    sget-object p2, Lf4/h;->a:Lf4/h;

    .line 53
    invoke-virtual {p2, v3}, Lf4/h;->a(Ljavax/net/ssl/SSLSocket;)V

    :cond_10
    if-eqz v3, :cond_11

    invoke-static {v3}, Ly3/c;->e(Ljava/net/Socket;)V

    :cond_11
    throw p1
.end method

.method public final h(Lx3/a;Ljava/util/List;)Z
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lx3/a;",
            "Ljava/util/List<",
            "Lx3/b0;",
            ">;)Z"
        }
    .end annotation

    sget-object v0, Ly3/c;->a:[B

    iget-object v0, p0, Lb4/i;->o:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    iget v1, p0, Lb4/i;->n:I

    const/4 v2, 0x0

    if-ge v0, v1, :cond_f

    iget-boolean v0, p0, Lb4/i;->i:Z

    if-eqz v0, :cond_0

    goto/16 :goto_7

    :cond_0
    iget-object v0, p0, Lb4/i;->q:Lx3/b0;

    .line 1
    iget-object v0, v0, Lx3/b0;->a:Lx3/a;

    .line 2
    invoke-virtual {v0, p1}, Lx3/a;->a(Lx3/a;)Z

    move-result v0

    if-nez v0, :cond_1

    return v2

    .line 3
    :cond_1
    iget-object v0, p1, Lx3/a;->a:Lx3/s;

    .line 4
    iget-object v0, v0, Lx3/s;->e:Ljava/lang/String;

    .line 5
    iget-object v1, p0, Lb4/i;->q:Lx3/b0;

    .line 6
    iget-object v1, v1, Lx3/b0;->a:Lx3/a;

    .line 7
    iget-object v1, v1, Lx3/a;->a:Lx3/s;

    .line 8
    iget-object v1, v1, Lx3/s;->e:Ljava/lang/String;

    .line 9
    invoke-static {v0, v1}, Ls/d;->q(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    const/4 v1, 0x1

    if-eqz v0, :cond_2

    return v1

    :cond_2
    iget-object v0, p0, Lb4/i;->f:Le4/f;

    if-nez v0, :cond_3

    return v2

    :cond_3
    if-eqz p2, :cond_f

    .line 10
    invoke-interface {p2}, Ljava/util/Collection;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_4

    goto :goto_1

    :cond_4
    invoke-interface {p2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p2

    :cond_5
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_7

    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lx3/b0;

    .line 11
    iget-object v3, v0, Lx3/b0;->b:Ljava/net/Proxy;

    .line 12
    invoke-virtual {v3}, Ljava/net/Proxy;->type()Ljava/net/Proxy$Type;

    move-result-object v3

    sget-object v4, Ljava/net/Proxy$Type;->DIRECT:Ljava/net/Proxy$Type;

    if-ne v3, v4, :cond_6

    iget-object v3, p0, Lb4/i;->q:Lx3/b0;

    .line 13
    iget-object v3, v3, Lx3/b0;->b:Ljava/net/Proxy;

    .line 14
    invoke-virtual {v3}, Ljava/net/Proxy;->type()Ljava/net/Proxy$Type;

    move-result-object v3

    sget-object v4, Ljava/net/Proxy$Type;->DIRECT:Ljava/net/Proxy$Type;

    if-ne v3, v4, :cond_6

    iget-object v3, p0, Lb4/i;->q:Lx3/b0;

    .line 15
    iget-object v3, v3, Lx3/b0;->c:Ljava/net/InetSocketAddress;

    iget-object v0, v0, Lx3/b0;->c:Ljava/net/InetSocketAddress;

    .line 16
    invoke-static {v3, v0}, Ls/d;->q(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_6

    const/4 v0, 0x1

    goto :goto_0

    :cond_6
    const/4 v0, 0x0

    :goto_0
    if-eqz v0, :cond_5

    const/4 p2, 0x1

    goto :goto_2

    :cond_7
    :goto_1
    const/4 p2, 0x0

    :goto_2
    if-nez p2, :cond_8

    goto/16 :goto_7

    .line 17
    :cond_8
    iget-object p2, p1, Lx3/a;->g:Ljavax/net/ssl/HostnameVerifier;

    .line 18
    sget-object v0, Li4/c;->a:Li4/c;

    if-eq p2, v0, :cond_9

    return v2

    .line 19
    :cond_9
    iget-object p2, p1, Lx3/a;->a:Lx3/s;

    .line 20
    sget-object v3, Ly3/c;->a:[B

    iget-object v3, p0, Lb4/i;->q:Lx3/b0;

    .line 21
    iget-object v3, v3, Lx3/b0;->a:Lx3/a;

    .line 22
    iget-object v3, v3, Lx3/a;->a:Lx3/s;

    .line 23
    iget v4, p2, Lx3/s;->f:I

    iget v5, v3, Lx3/s;->f:I

    if-eq v4, v5, :cond_a

    goto :goto_5

    .line 24
    :cond_a
    iget-object v4, p2, Lx3/s;->e:Ljava/lang/String;

    iget-object v3, v3, Lx3/s;->e:Ljava/lang/String;

    .line 25
    invoke-static {v4, v3}, Ls/d;->q(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_b

    goto :goto_4

    :cond_b
    iget-boolean v3, p0, Lb4/i;->j:Z

    if-nez v3, :cond_d

    iget-object v3, p0, Lb4/i;->d:Lx3/q;

    if-eqz v3, :cond_d

    .line 26
    invoke-virtual {v3}, Lx3/q;->c()Ljava/util/List;

    move-result-object v3

    invoke-interface {v3}, Ljava/util/Collection;->isEmpty()Z

    move-result v4

    xor-int/2addr v4, v1

    if-eqz v4, :cond_c

    .line 27
    iget-object p2, p2, Lx3/s;->e:Ljava/lang/String;

    .line 28
    invoke-interface {v3, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v3

    const-string v4, "null cannot be cast to non-null type java.security.cert.X509Certificate"

    invoke-static {v3, v4}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    check-cast v3, Ljava/security/cert/X509Certificate;

    invoke-virtual {v0, p2, v3}, Li4/c;->b(Ljava/lang/String;Ljava/security/cert/X509Certificate;)Z

    move-result p2

    if-eqz p2, :cond_c

    const/4 p2, 0x1

    goto :goto_3

    :cond_c
    const/4 p2, 0x0

    :goto_3
    if-eqz p2, :cond_d

    :goto_4
    const/4 p2, 0x1

    goto :goto_6

    :cond_d
    :goto_5
    const/4 p2, 0x0

    :goto_6
    if-nez p2, :cond_e

    return v2

    .line 29
    :cond_e
    :try_start_0
    iget-object p2, p1, Lx3/a;->h:Lx3/f;

    .line 30
    invoke-static {p2}, Ls/d;->x(Ljava/lang/Object;)V

    .line 31
    iget-object p1, p1, Lx3/a;->a:Lx3/s;

    .line 32
    iget-object p1, p1, Lx3/s;->e:Ljava/lang/String;

    .line 33
    iget-object v0, p0, Lb4/i;->d:Lx3/q;

    .line 34
    invoke-static {v0}, Ls/d;->x(Ljava/lang/Object;)V

    invoke-virtual {v0}, Lx3/q;->c()Ljava/util/List;

    move-result-object v0

    const-string v3, "hostname"

    .line 35
    invoke-static {p1, v3}, Ls/d;->z(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v3, "peerCertificates"

    invoke-static {v0, v3}, Ls/d;->z(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v3, Lx3/g;

    invoke-direct {v3, p2, v0, p1}, Lx3/g;-><init>(Lx3/f;Ljava/util/List;Ljava/lang/String;)V

    invoke-virtual {p2, p1, v3}, Lx3/f;->a(Ljava/lang/String;Lr3/a;)V
    :try_end_0
    .catch Ljavax/net/ssl/SSLPeerUnverifiedException; {:try_start_0 .. :try_end_0} :catch_0

    return v1

    :catch_0
    :cond_f
    :goto_7
    return v2
.end method

.method public final i(Z)Z
    .locals 9

    sget-object v0, Ly3/c;->a:[B

    invoke-static {}, Ljava/lang/System;->nanoTime()J

    move-result-wide v0

    iget-object v2, p0, Lb4/i;->b:Ljava/net/Socket;

    invoke-static {v2}, Ls/d;->x(Ljava/lang/Object;)V

    iget-object v3, p0, Lb4/i;->c:Ljava/net/Socket;

    invoke-static {v3}, Ls/d;->x(Ljava/lang/Object;)V

    iget-object v4, p0, Lb4/i;->g:Lj4/g;

    invoke-static {v4}, Ls/d;->x(Ljava/lang/Object;)V

    invoke-virtual {v2}, Ljava/net/Socket;->isClosed()Z

    move-result v2

    const/4 v5, 0x0

    if-nez v2, :cond_5

    invoke-virtual {v3}, Ljava/net/Socket;->isClosed()Z

    move-result v2

    if-nez v2, :cond_5

    invoke-virtual {v3}, Ljava/net/Socket;->isInputShutdown()Z

    move-result v2

    if-nez v2, :cond_5

    invoke-virtual {v3}, Ljava/net/Socket;->isOutputShutdown()Z

    move-result v2

    if-eqz v2, :cond_0

    goto :goto_3

    :cond_0
    iget-object v2, p0, Lb4/i;->f:Le4/f;

    const/4 v6, 0x1

    if-eqz v2, :cond_3

    .line 1
    monitor-enter v2

    :try_start_0
    iget-boolean p1, v2, Le4/f;->l:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-eqz p1, :cond_1

    :goto_0
    monitor-exit v2

    goto :goto_1

    :cond_1
    :try_start_1
    iget-wide v3, v2, Le4/f;->u:J

    iget-wide v7, v2, Le4/f;->t:J

    cmp-long p1, v3, v7

    if-gez p1, :cond_2

    iget-wide v3, v2, Le4/f;->w:J
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    cmp-long p1, v0, v3

    if-ltz p1, :cond_2

    goto :goto_0

    :cond_2
    monitor-exit v2

    const/4 v5, 0x1

    :goto_1
    return v5

    :catchall_0
    move-exception p1

    monitor-exit v2

    throw p1

    .line 2
    :cond_3
    monitor-enter p0

    :try_start_2
    iget-wide v7, p0, Lb4/i;->p:J
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    sub-long/2addr v0, v7

    monitor-exit p0

    const-wide v7, 0x2540be400L

    cmp-long v2, v0, v7

    if-ltz v2, :cond_4

    if-eqz p1, :cond_4

    .line 3
    :try_start_3
    invoke-virtual {v3}, Ljava/net/Socket;->getSoTimeout()I

    move-result p1
    :try_end_3
    .catch Ljava/net/SocketTimeoutException; {:try_start_3 .. :try_end_3} :catch_0
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_1

    :try_start_4
    invoke-virtual {v3, v6}, Ljava/net/Socket;->setSoTimeout(I)V

    invoke-interface {v4}, Lj4/g;->r()Z

    move-result v0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    xor-int/2addr v0, v6

    :try_start_5
    invoke-virtual {v3, p1}, Ljava/net/Socket;->setSoTimeout(I)V

    move v5, v0

    goto :goto_2

    :catchall_1
    move-exception v0

    invoke-virtual {v3, p1}, Ljava/net/Socket;->setSoTimeout(I)V

    throw v0
    :try_end_5
    .catch Ljava/net/SocketTimeoutException; {:try_start_5 .. :try_end_5} :catch_0
    .catch Ljava/io/IOException; {:try_start_5 .. :try_end_5} :catch_1

    :catch_0
    const/4 v5, 0x1

    :catch_1
    :goto_2
    return v5

    :cond_4
    return v6

    :catchall_2
    move-exception p1

    .line 4
    monitor-exit p0

    throw p1

    :cond_5
    :goto_3
    return v5
.end method

.method public final j()Z
    .locals 1

    iget-object v0, p0, Lb4/i;->f:Le4/f;

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0
.end method

.method public final k(Lx3/v;Lc4/f;)Lc4/d;
    .locals 6

    iget-object v0, p0, Lb4/i;->c:Ljava/net/Socket;

    invoke-static {v0}, Ls/d;->x(Ljava/lang/Object;)V

    iget-object v1, p0, Lb4/i;->g:Lj4/g;

    invoke-static {v1}, Ls/d;->x(Ljava/lang/Object;)V

    iget-object v2, p0, Lb4/i;->h:Lj4/f;

    invoke-static {v2}, Ls/d;->x(Ljava/lang/Object;)V

    iget-object v3, p0, Lb4/i;->f:Le4/f;

    if-eqz v3, :cond_0

    new-instance v0, Le4/m;

    invoke-direct {v0, p1, p0, p2, v3}, Le4/m;-><init>(Lx3/v;Lb4/i;Lc4/f;Le4/f;)V

    goto :goto_0

    .line 1
    :cond_0
    iget v3, p2, Lc4/f;->h:I

    .line 2
    invoke-virtual {v0, v3}, Ljava/net/Socket;->setSoTimeout(I)V

    invoke-interface {v1}, Lj4/y;->c()Lj4/z;

    move-result-object v0

    .line 3
    iget v3, p2, Lc4/f;->h:I

    int-to-long v3, v3

    .line 4
    sget-object v5, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    invoke-virtual {v0, v3, v4, v5}, Lj4/z;->g(JLjava/util/concurrent/TimeUnit;)Lj4/z;

    invoke-interface {v2}, Lj4/w;->c()Lj4/z;

    move-result-object v0

    .line 5
    iget p2, p2, Lc4/f;->i:I

    int-to-long v3, p2

    .line 6
    invoke-virtual {v0, v3, v4, v5}, Lj4/z;->g(JLjava/util/concurrent/TimeUnit;)Lj4/z;

    new-instance v0, Ld4/b;

    invoke-direct {v0, p1, p0, v1, v2}, Ld4/b;-><init>(Lx3/v;Lb4/i;Lj4/g;Lj4/f;)V

    :goto_0
    return-object v0
.end method

.method public final declared-synchronized l()V
    .locals 1

    monitor-enter p0

    const/4 v0, 0x1

    :try_start_0
    iput-boolean v0, p0, Lb4/i;->i:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    return-void

    :catchall_0
    move-exception v0

    monitor-exit p0

    throw v0
.end method

.method public final m(I)V
    .locals 10

    iget-object v0, p0, Lb4/i;->c:Ljava/net/Socket;

    invoke-static {v0}, Ls/d;->x(Ljava/lang/Object;)V

    iget-object v1, p0, Lb4/i;->g:Lj4/g;

    invoke-static {v1}, Ls/d;->x(Ljava/lang/Object;)V

    iget-object v2, p0, Lb4/i;->h:Lj4/f;

    invoke-static {v2}, Ls/d;->x(Ljava/lang/Object;)V

    const/4 v3, 0x0

    invoke-virtual {v0, v3}, Ljava/net/Socket;->setSoTimeout(I)V

    new-instance v4, Le4/f$b;

    sget-object v5, La4/d;->h:La4/d;

    const/4 v6, 0x1

    invoke-direct {v4, v6, v5}, Le4/f$b;-><init>(ZLa4/d;)V

    iget-object v7, p0, Lb4/i;->q:Lx3/b0;

    .line 1
    iget-object v7, v7, Lx3/b0;->a:Lx3/a;

    .line 2
    iget-object v7, v7, Lx3/a;->a:Lx3/s;

    .line 3
    iget-object v7, v7, Lx3/s;->e:Ljava/lang/String;

    const-string v8, "peerName"

    .line 4
    invoke-static {v7, v8}, Ls/d;->z(Ljava/lang/Object;Ljava/lang/String;)V

    iput-object v0, v4, Le4/f$b;->a:Ljava/net/Socket;

    iget-boolean v0, v4, Le4/f$b;->h:Z

    if-eqz v0, :cond_0

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    sget-object v8, Ly3/c;->g:Ljava/lang/String;

    invoke-virtual {v0, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 v8, 0x20

    invoke-virtual {v0, v8}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    goto :goto_0

    :cond_0
    const-string v0, "MockWebServer "

    invoke-static {v0}, Landroidx/activity/result/a;->l(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    :goto_0
    invoke-virtual {v0, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    iput-object v0, v4, Le4/f$b;->b:Ljava/lang/String;

    iput-object v1, v4, Le4/f$b;->c:Lj4/g;

    iput-object v2, v4, Le4/f$b;->d:Lj4/f;

    .line 5
    iput-object p0, v4, Le4/f$b;->e:Le4/f$c;

    .line 6
    iput p1, v4, Le4/f$b;->g:I

    .line 7
    new-instance p1, Le4/f;

    invoke-direct {p1, v4}, Le4/f;-><init>(Le4/f$b;)V

    .line 8
    iput-object p1, p0, Lb4/i;->f:Le4/f;

    sget-object v0, Le4/f;->I:Le4/f;

    .line 9
    sget-object v0, Le4/f;->H:Le4/s;

    .line 10
    iget v1, v0, Le4/s;->a:I

    and-int/lit8 v1, v1, 0x10

    const/4 v2, 0x4

    if-eqz v1, :cond_1

    iget-object v0, v0, Le4/s;->b:[I

    aget v0, v0, v2

    goto :goto_1

    :cond_1
    const v0, 0x7fffffff

    .line 11
    :goto_1
    iput v0, p0, Lb4/i;->n:I

    .line 12
    iget-object v0, p1, Le4/f;->E:Le4/p;

    .line 13
    monitor-enter v0

    :try_start_0
    iget-boolean v1, v0, Le4/p;->h:Z

    if-nez v1, :cond_b

    iget-boolean v1, v0, Le4/p;->k:Z

    if-nez v1, :cond_2

    goto :goto_2

    :cond_2
    sget-object v1, Le4/p;->l:Ljava/util/logging/Logger;

    sget-object v4, Ljava/util/logging/Level;->FINE:Ljava/util/logging/Level;

    invoke-virtual {v1, v4}, Ljava/util/logging/Logger;->isLoggable(Ljava/util/logging/Level;)Z

    move-result v4

    if-eqz v4, :cond_3

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    const-string v7, ">> CONNECTION "

    invoke-virtual {v4, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    sget-object v7, Le4/e;->a:Lj4/h;

    invoke-virtual {v7}, Lj4/h;->d()Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v4, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    new-array v7, v3, [Ljava/lang/Object;

    invoke-static {v4, v7}, Ly3/c;->i(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v1, v4}, Ljava/util/logging/Logger;->fine(Ljava/lang/String;)V

    :cond_3
    iget-object v1, v0, Le4/p;->j:Lj4/f;

    sget-object v4, Le4/e;->a:Lj4/h;

    invoke-interface {v1, v4}, Lj4/f;->n(Lj4/h;)Lj4/f;

    iget-object v1, v0, Le4/p;->j:Lj4/f;

    invoke-interface {v1}, Lj4/f;->flush()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    :goto_2
    monitor-exit v0

    .line 14
    iget-object v0, p1, Le4/f;->E:Le4/p;

    iget-object v1, p1, Le4/f;->x:Le4/s;

    .line 15
    monitor-enter v0

    :try_start_1
    const-string v4, "settings"

    invoke-static {v1, v4}, Ls/d;->z(Ljava/lang/Object;Ljava/lang/String;)V

    iget-boolean v4, v0, Le4/p;->h:Z

    if-nez v4, :cond_a

    .line 16
    iget v4, v1, Le4/s;->a:I

    invoke-static {v4}, Ljava/lang/Integer;->bitCount(I)I

    move-result v4

    mul-int/lit8 v4, v4, 0x6

    .line 17
    invoke-virtual {v0, v3, v4, v2, v3}, Le4/p;->A(IIII)V

    const/16 v4, 0xa

    const/4 v7, 0x0

    :goto_3
    if-ge v7, v4, :cond_8

    shl-int v8, v6, v7

    .line 18
    iget v9, v1, Le4/s;->a:I

    and-int/2addr v8, v9

    if-eqz v8, :cond_4

    const/4 v8, 0x1

    goto :goto_4

    :cond_4
    const/4 v8, 0x0

    :goto_4
    if-nez v8, :cond_5

    goto :goto_6

    :cond_5
    if-eq v7, v2, :cond_7

    const/4 v8, 0x7

    if-eq v7, v8, :cond_6

    move v8, v7

    goto :goto_5

    :cond_6
    const/4 v8, 0x4

    goto :goto_5

    :cond_7
    const/4 v8, 0x3

    .line 19
    :goto_5
    iget-object v9, v0, Le4/p;->j:Lj4/f;

    invoke-interface {v9, v8}, Lj4/f;->j(I)Lj4/f;

    iget-object v8, v0, Le4/p;->j:Lj4/f;

    .line 20
    iget-object v9, v1, Le4/s;->b:[I

    aget v9, v9, v7

    .line 21
    invoke-interface {v8, v9}, Lj4/f;->l(I)Lj4/f;

    :goto_6
    add-int/lit8 v7, v7, 0x1

    goto :goto_3

    :cond_8
    iget-object v1, v0, Le4/p;->j:Lj4/f;

    invoke-interface {v1}, Lj4/f;->flush()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    monitor-exit v0

    .line 22
    iget-object v0, p1, Le4/f;->x:Le4/s;

    invoke-virtual {v0}, Le4/s;->a()I

    move-result v0

    const v1, 0xffff

    if-eq v0, v1, :cond_9

    iget-object v2, p1, Le4/f;->E:Le4/p;

    sub-int/2addr v0, v1

    int-to-long v0, v0

    invoke-virtual {v2, v3, v0, v1}, Le4/p;->F(IJ)V

    :cond_9
    invoke-virtual {v5}, La4/d;->f()La4/c;

    move-result-object v0

    iget-object v5, p1, Le4/f;->i:Ljava/lang/String;

    iget-object v2, p1, Le4/f;->F:Le4/f$d;

    const-wide/16 v7, 0x0

    const/4 v6, 0x1

    new-instance p1, La4/b;

    move-object v1, p1

    move-object v3, v5

    move v4, v6

    invoke-direct/range {v1 .. v6}, La4/b;-><init>(Lr3/a;Ljava/lang/String;ZLjava/lang/String;Z)V

    invoke-virtual {v0, p1, v7, v8}, La4/c;->c(La4/a;J)V

    return-void

    .line 23
    :cond_a
    :try_start_2
    new-instance p1, Ljava/io/IOException;

    const-string v1, "closed"

    invoke-direct {p1, v1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw p1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    :catchall_0
    move-exception p1

    monitor-exit v0

    throw p1

    .line 24
    :cond_b
    :try_start_3
    new-instance p1, Ljava/io/IOException;

    const-string v1, "closed"

    invoke-direct {p1, v1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw p1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    :catchall_1
    move-exception p1

    monitor-exit v0

    throw p1
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    const-string v0, "Connection{"

    invoke-static {v0}, Landroidx/activity/result/a;->l(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    iget-object v1, p0, Lb4/i;->q:Lx3/b0;

    .line 1
    iget-object v1, v1, Lx3/b0;->a:Lx3/a;

    .line 2
    iget-object v1, v1, Lx3/a;->a:Lx3/s;

    .line 3
    iget-object v1, v1, Lx3/s;->e:Ljava/lang/String;

    .line 4
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 v1, 0x3a

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lb4/i;->q:Lx3/b0;

    .line 5
    iget-object v1, v1, Lx3/b0;->a:Lx3/a;

    .line 6
    iget-object v1, v1, Lx3/a;->a:Lx3/s;

    .line 7
    iget v1, v1, Lx3/s;->f:I

    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const/16 v1, 0x2c

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    const-string v1, " proxy="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lb4/i;->q:Lx3/b0;

    .line 9
    iget-object v1, v1, Lx3/b0;->b:Ljava/net/Proxy;

    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, " hostAddress="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lb4/i;->q:Lx3/b0;

    .line 11
    iget-object v1, v1, Lx3/b0;->c:Ljava/net/InetSocketAddress;

    .line 12
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, " cipherSuite="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lb4/i;->d:Lx3/q;

    if-eqz v1, :cond_0

    .line 13
    iget-object v1, v1, Lx3/q;->c:Lx3/h;

    if-eqz v1, :cond_0

    goto :goto_0

    :cond_0
    const-string v1, "none"

    .line 14
    :goto_0
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, " protocol="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lb4/i;->e:Lx3/w;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const/16 v1, 0x7d

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
