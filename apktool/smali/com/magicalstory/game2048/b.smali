.class public Lcom/magicalstory/game2048/b;
.super Ljava/lang/Object;
.source ""


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/magicalstory/game2048/b$d;,
        Lcom/magicalstory/game2048/b$c;
    }
.end annotation


# static fields
.field public static final b:[B

.field public static c:Lcom/magicalstory/game2048/b;


# instance fields
.field public a:Lx3/v;


# direct methods
.method public static constructor <clinit>()V
    .locals 1

    const/4 v0, 0x0

    new-array v0, v0, [B

    sput-object v0, Lcom/magicalstory/game2048/b;->b:[B

    return-void
.end method

.method public constructor <init>()V
    .locals 8

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Lx3/v$a;

    invoke-direct {v0}, Lx3/v$a;-><init>()V

    sget-object v1, Lx3/w;->h:Lx3/w;

    invoke-static {v1}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v2

    const-string v3, "protocols"

    .line 1
    invoke-static {v2, v3}, Ls/d;->z(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3, v2}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 3
    sget-object v2, Lx3/w;->k:Lx3/w;

    invoke-virtual {v3, v2}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    move-result v4

    const/4 v5, 0x1

    const/4 v6, 0x0

    if-nez v4, :cond_1

    invoke-virtual {v3, v1}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_0

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    goto :goto_1

    :cond_1
    :goto_0
    const/4 v1, 0x1

    :goto_1
    if-eqz v1, :cond_9

    invoke-virtual {v3, v2}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_3

    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    move-result v1

    if-gt v1, v5, :cond_2

    goto :goto_2

    :cond_2
    const/4 v1, 0x0

    goto :goto_3

    :cond_3
    :goto_2
    const/4 v1, 0x1

    :goto_3
    if-eqz v1, :cond_8

    sget-object v1, Lx3/w;->g:Lx3/w;

    invoke-virtual {v3, v1}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    move-result v1

    xor-int/2addr v1, v5

    if-eqz v1, :cond_7

    const/4 v1, 0x0

    invoke-virtual {v3, v1}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    move-result v2

    xor-int/2addr v2, v5

    if-eqz v2, :cond_6

    sget-object v2, Lx3/w;->i:Lx3/w;

    invoke-virtual {v3, v2}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    iget-object v2, v0, Lx3/v$a;->q:Ljava/util/List;

    invoke-static {v3, v2}, Ls/d;->q(Ljava/lang/Object;Ljava/lang/Object;)Z

    invoke-static {v3}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    move-result-object v2

    const-string v3, "Collections.unmodifiableList(protocolsCopy)"

    invoke-static {v2, v3}, Ls/d;->y(Ljava/lang/Object;Ljava/lang/String;)V

    iput-object v2, v0, Lx3/v$a;->q:Ljava/util/List;

    const-wide/16 v2, 0x14

    .line 4
    sget-object v4, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    const-string v7, "unit"

    .line 5
    invoke-static {v4, v7}, Ls/d;->z(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v7, "timeout"

    invoke-static {v7, v2, v3, v4}, Ly3/c;->b(Ljava/lang/String;JLjava/util/concurrent/TimeUnit;)I

    move-result v2

    iput v2, v0, Lx3/v$a;->v:I

    const-wide/16 v2, 0x6

    .line 6
    invoke-static {v7, v2, v3, v4}, Ly3/c;->b(Ljava/lang/String;JLjava/util/concurrent/TimeUnit;)I

    move-result v2

    iput v2, v0, Lx3/v$a;->u:I

    const-wide/16 v2, 0x3c

    .line 7
    invoke-static {v7, v2, v3, v4}, Ly3/c;->b(Ljava/lang/String;JLjava/util/concurrent/TimeUnit;)I

    move-result v2

    iput v2, v0, Lx3/v$a;->w:I

    .line 8
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v3, 0x1d

    if-ge v2, v3, :cond_5

    :try_start_0
    const-string v2, "TLS"

    .line 9
    invoke-static {v2}, Ljavax/net/ssl/SSLContext;->getInstance(Ljava/lang/String;)Ljavax/net/ssl/SSLContext;

    move-result-object v2

    new-array v3, v5, [Ljavax/net/ssl/TrustManager;

    new-instance v4, Lcom/magicalstory/game2048/b$d;

    invoke-direct {v4, p0}, Lcom/magicalstory/game2048/b$d;-><init>(Lcom/magicalstory/game2048/b;)V

    aput-object v4, v3, v6

    new-instance v4, Ljava/security/SecureRandom;

    invoke-direct {v4}, Ljava/security/SecureRandom;-><init>()V

    invoke-virtual {v2, v1, v3, v4}, Ljavax/net/ssl/SSLContext;->init([Ljavax/net/ssl/KeyManager;[Ljavax/net/ssl/TrustManager;Ljava/security/SecureRandom;)V

    invoke-virtual {v2}, Ljavax/net/ssl/SSLContext;->getSocketFactory()Ljavax/net/ssl/SSLSocketFactory;

    move-result-object v1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_4

    :catch_0
    nop

    :goto_4
    const-string v2, "sslSocketFactory"

    .line 10
    invoke-static {v1, v2}, Ls/d;->z(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v2, v0, Lx3/v$a;->n:Ljavax/net/ssl/SSLSocketFactory;

    invoke-static {v1, v2}, Ls/d;->q(Ljava/lang/Object;Ljava/lang/Object;)Z

    iput-object v1, v0, Lx3/v$a;->n:Ljavax/net/ssl/SSLSocketFactory;

    sget-object v2, Lf4/h;->c:Lf4/h$a;

    .line 11
    sget-object v2, Lf4/h;->a:Lf4/h;

    .line 12
    invoke-virtual {v2, v1}, Lf4/h;->o(Ljavax/net/ssl/SSLSocketFactory;)Ljavax/net/ssl/X509TrustManager;

    move-result-object v2

    if-eqz v2, :cond_4

    iput-object v2, v0, Lx3/v$a;->o:Ljavax/net/ssl/X509TrustManager;

    .line 13
    sget-object v1, Lf4/h;->a:Lf4/h;

    .line 14
    iget-object v2, v0, Lx3/v$a;->o:Ljavax/net/ssl/X509TrustManager;

    invoke-static {v2}, Ls/d;->x(Ljava/lang/Object;)V

    invoke-virtual {v1, v2}, Lf4/h;->b(Ljavax/net/ssl/X509TrustManager;)Landroidx/activity/result/d;

    move-result-object v1

    iput-object v1, v0, Lx3/v$a;->t:Landroidx/activity/result/d;

    goto :goto_5

    :cond_4
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v2, "Unable to extract the trust manager on "

    invoke-static {v2}, Landroidx/activity/result/a;->l(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    .line 15
    sget-object v3, Lf4/h;->a:Lf4/h;

    .line 16
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v3, ", "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v3, "sslSocketFactory is "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v1

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    .line 17
    :cond_5
    :goto_5
    new-instance v1, Lcom/magicalstory/game2048/b$a;

    invoke-direct {v1, p0}, Lcom/magicalstory/game2048/b$a;-><init>(Lcom/magicalstory/game2048/b;)V

    .line 18
    iget-object v2, v0, Lx3/v$a;->r:Ljavax/net/ssl/HostnameVerifier;

    invoke-static {v1, v2}, Ls/d;->q(Ljava/lang/Object;Ljava/lang/Object;)Z

    iput-object v1, v0, Lx3/v$a;->r:Ljavax/net/ssl/HostnameVerifier;

    .line 19
    new-instance v1, Lx3/v;

    invoke-direct {v1, v0}, Lx3/v;-><init>(Lx3/v$a;)V

    .line 20
    iput-object v1, p0, Lcom/magicalstory/game2048/b;->a:Lx3/v;

    return-void

    .line 21
    :cond_6
    new-instance v0, Ljava/lang/IllegalArgumentException;

    const-string v1, "protocols must not contain null"

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_7
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "protocols must not contain http/1.0: "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    new-instance v1, Ljava/lang/IllegalArgumentException;

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {v1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_8
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "protocols containing h2_prior_knowledge cannot use other protocols: "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    new-instance v1, Ljava/lang/IllegalArgumentException;

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {v1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_9
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "protocols must contain h2_prior_knowledge or http/1.1: "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    new-instance v1, Ljava/lang/IllegalArgumentException;

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {v1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v1
.end method

.method public static b()Lcom/magicalstory/game2048/b;
    .locals 2

    sget-object v0, Lcom/magicalstory/game2048/b;->c:Lcom/magicalstory/game2048/b;

    if-nez v0, :cond_1

    sget-object v0, Lcom/magicalstory/game2048/b;->b:[B

    monitor-enter v0

    :try_start_0
    sget-object v1, Lcom/magicalstory/game2048/b;->c:Lcom/magicalstory/game2048/b;

    if-nez v1, :cond_0

    new-instance v1, Lcom/magicalstory/game2048/b;

    invoke-direct {v1}, Lcom/magicalstory/game2048/b;-><init>()V

    sput-object v1, Lcom/magicalstory/game2048/b;->c:Lcom/magicalstory/game2048/b;

    :cond_0
    monitor-exit v0

    goto :goto_0

    :catchall_0
    move-exception v1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v1

    :cond_1
    :goto_0
    sget-object v0, Lcom/magicalstory/game2048/b;->c:Lcom/magicalstory/game2048/b;

    return-object v0
.end method


# virtual methods
.method public a(Ljava/lang/String;Lcom/magicalstory/game2048/b$c;)V
    .locals 6

    new-instance v0, Lx3/x$a;

    invoke-direct {v0}, Lx3/x$a;-><init>()V

    const-string v1, "GET"

    const/4 v2, 0x0

    .line 1
    invoke-virtual {v0, v1, v2}, Lx3/x$a;->c(Ljava/lang/String;Landroidx/activity/result/d;)Lx3/x$a;

    const-string v1, "ws:"

    const/4 v3, 0x1

    .line 2
    invoke-static {p1, v1, v3}, Lw3/g;->t0(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result v1

    const-string v4, "(this as java.lang.String).substring(startIndex)"

    if-eqz v1, :cond_0

    const-string v1, "http:"

    invoke-static {v1}, Landroidx/activity/result/a;->l(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    const/4 v5, 0x3

    goto :goto_0

    :cond_0
    const-string v1, "wss:"

    invoke-static {p1, v1, v3}, Lw3/g;->t0(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result v1

    if-eqz v1, :cond_1

    const-string v1, "https:"

    invoke-static {v1}, Landroidx/activity/result/a;->l(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    const/4 v5, 0x4

    :goto_0
    invoke-virtual {p1, v5}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object p1

    invoke-static {p1, v4}, Ls/d;->y(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    :cond_1
    const-string v1, "$this$toHttpUrl"

    .line 3
    invoke-static {p1, v1}, Ls/d;->z(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v1, Lx3/s$a;

    invoke-direct {v1}, Lx3/s$a;-><init>()V

    invoke-virtual {v1, v2, p1}, Lx3/s$a;->d(Lx3/s;Ljava/lang/String;)Lx3/s$a;

    invoke-virtual {v1}, Lx3/s$a;->a()Lx3/s;

    move-result-object p1

    .line 4
    invoke-virtual {v0, p1}, Lx3/x$a;->d(Lx3/s;)Lx3/x$a;

    .line 5
    invoke-virtual {v0}, Lx3/x$a;->a()Lx3/x;

    move-result-object p1

    iget-object v0, p0, Lcom/magicalstory/game2048/b;->a:Lx3/v;

    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    new-instance v1, Lb4/e;

    const/4 v4, 0x0

    invoke-direct {v1, v0, p1, v4}, Lb4/e;-><init>(Lx3/v;Lx3/x;Z)V

    .line 7
    new-instance p1, Lcom/magicalstory/game2048/b$b;

    invoke-direct {p1, p0, p2}, Lcom/magicalstory/game2048/b$b;-><init>(Lcom/magicalstory/game2048/b;Lcom/magicalstory/game2048/b$c;)V

    .line 8
    iget-object p2, v1, Lb4/e;->i:Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {p2, v4, v3}, Ljava/util/concurrent/atomic/AtomicBoolean;->compareAndSet(ZZ)Z

    move-result p2

    if-eqz p2, :cond_7

    .line 9
    sget-object p2, Lf4/h;->c:Lf4/h$a;

    .line 10
    sget-object p2, Lf4/h;->a:Lf4/h;

    const-string v0, "response.body().close()"

    .line 11
    invoke-virtual {p2, v0}, Lf4/h;->g(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p2

    iput-object p2, v1, Lb4/e;->j:Ljava/lang/Object;

    iget-object p2, v1, Lb4/e;->g:Lx3/o;

    invoke-static {p2}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    iget-object p2, v1, Lb4/e;->u:Lx3/v;

    .line 13
    iget-object p2, p2, Lx3/v;->f:Lx3/m;

    .line 14
    new-instance v0, Lb4/e$a;

    invoke-direct {v0, v1, p1}, Lb4/e$a;-><init>(Lb4/e;Lx3/e;)V

    invoke-static {p2}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 15
    monitor-enter p2

    :try_start_0
    iget-object p1, p2, Lx3/m;->b:Ljava/util/ArrayDeque;

    invoke-virtual {p1, v0}, Ljava/util/ArrayDeque;->add(Ljava/lang/Object;)Z

    .line 16
    iget-boolean p1, v1, Lb4/e;->w:Z

    if-nez p1, :cond_6

    .line 17
    invoke-virtual {v0}, Lb4/e$a;->a()Ljava/lang/String;

    move-result-object p1

    .line 18
    iget-object v1, p2, Lx3/m;->c:Ljava/util/ArrayDeque;

    invoke-virtual {v1}, Ljava/util/ArrayDeque;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_2
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_3

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lb4/e$a;

    invoke-virtual {v3}, Lb4/e$a;->a()Ljava/lang/String;

    move-result-object v4

    invoke-static {v4, p1}, Ls/d;->q(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_2

    :goto_1
    move-object v2, v3

    goto :goto_2

    :cond_3
    iget-object v1, p2, Lx3/m;->b:Ljava/util/ArrayDeque;

    invoke-virtual {v1}, Ljava/util/ArrayDeque;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_4
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_5

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lb4/e$a;

    invoke-virtual {v3}, Lb4/e$a;->a()Ljava/lang/String;

    move-result-object v4

    invoke-static {v4, p1}, Ls/d;->q(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_4

    goto :goto_1

    :cond_5
    :goto_2
    if-eqz v2, :cond_6

    .line 19
    iget-object p1, v2, Lb4/e$a;->f:Ljava/util/concurrent/atomic/AtomicInteger;

    iput-object p1, v0, Lb4/e$a;->f:Ljava/util/concurrent/atomic/AtomicInteger;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 20
    :cond_6
    monitor-exit p2

    invoke-virtual {p2}, Lx3/m;->b()Z

    return-void

    :catchall_0
    move-exception p1

    monitor-exit p2

    throw p1

    :cond_7
    const-string p1, "Already Executed"

    .line 21
    new-instance p2, Ljava/lang/IllegalStateException;

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p2
.end method
