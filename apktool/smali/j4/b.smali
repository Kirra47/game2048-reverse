.class public Lj4/b;
.super Lj4/z;
.source ""


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lj4/b$b;,
        Lj4/b$a;
    }
.end annotation


# static fields
.field public static final h:J

.field public static final i:J

.field public static j:Lj4/b;

.field public static final k:Lj4/b$a;


# instance fields
.field public e:Z

.field public f:Lj4/b;

.field public g:J


# direct methods
.method public static constructor <clinit>()V
    .locals 3

    new-instance v0, Lj4/b$a;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lj4/b$a;-><init>(Lv2/e;)V

    sput-object v0, Lj4/b;->k:Lj4/b$a;

    sget-object v0, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    const-wide/16 v1, 0x3c

    invoke-virtual {v0, v1, v2}, Ljava/util/concurrent/TimeUnit;->toMillis(J)J

    move-result-wide v0

    sput-wide v0, Lj4/b;->h:J

    sget-object v2, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    invoke-virtual {v2, v0, v1}, Ljava/util/concurrent/TimeUnit;->toNanos(J)J

    move-result-wide v0

    sput-wide v0, Lj4/b;->i:J

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Lj4/z;-><init>()V

    return-void
.end method


# virtual methods
.method public final h()V
    .locals 10

    iget-boolean v0, p0, Lj4/b;->e:Z

    const/4 v1, 0x1

    xor-int/2addr v0, v1

    if-eqz v0, :cond_8

    .line 1
    iget-wide v2, p0, Lj4/z;->c:J

    .line 2
    iget-boolean v0, p0, Lj4/z;->a:Z

    const-wide/16 v4, 0x0

    cmp-long v6, v2, v4

    if-nez v6, :cond_0

    if-nez v0, :cond_0

    return-void

    .line 3
    :cond_0
    iput-boolean v1, p0, Lj4/b;->e:Z

    .line 4
    const-class v1, Lj4/b;

    monitor-enter v1

    .line 5
    :try_start_0
    sget-object v4, Lj4/b;->j:Lj4/b;

    if-nez v4, :cond_1

    .line 6
    new-instance v4, Lj4/b;

    invoke-direct {v4}, Lj4/b;-><init>()V

    .line 7
    sput-object v4, Lj4/b;->j:Lj4/b;

    .line 8
    new-instance v4, Lj4/b$b;

    invoke-direct {v4}, Lj4/b$b;-><init>()V

    invoke-virtual {v4}, Ljava/lang/Thread;->start()V

    :cond_1
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    move-result-wide v4

    if-eqz v6, :cond_2

    if-eqz v0, :cond_2

    invoke-virtual {p0}, Lj4/z;->c()J

    move-result-wide v6

    sub-long/2addr v6, v4

    invoke-static {v2, v3, v6, v7}, Ljava/lang/Math;->min(JJ)J

    move-result-wide v2

    goto :goto_0

    :cond_2
    if-eqz v6, :cond_3

    :goto_0
    add-long/2addr v2, v4

    goto :goto_1

    :cond_3
    if-eqz v0, :cond_7

    invoke-virtual {p0}, Lj4/z;->c()J

    move-result-wide v2

    .line 9
    :goto_1
    iput-wide v2, p0, Lj4/b;->g:J

    sub-long/2addr v2, v4

    .line 10
    sget-object v0, Lj4/b;->j:Lj4/b;

    .line 11
    :goto_2
    invoke-static {v0}, Ls/d;->x(Ljava/lang/Object;)V

    .line 12
    iget-object v6, v0, Lj4/b;->f:Lj4/b;

    if-eqz v6, :cond_5

    .line 13
    iget-wide v7, v6, Lj4/b;->g:J

    sub-long/2addr v7, v4

    cmp-long v9, v2, v7

    if-gez v9, :cond_4

    goto :goto_3

    :cond_4
    move-object v0, v6

    goto :goto_2

    .line 14
    :cond_5
    :goto_3
    iput-object v6, p0, Lj4/b;->f:Lj4/b;

    iput-object p0, v0, Lj4/b;->f:Lj4/b;

    .line 15
    sget-object v2, Lj4/b;->j:Lj4/b;

    if-ne v0, v2, :cond_6

    .line 16
    invoke-virtual {v1}, Ljava/lang/Object;->notify()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :cond_6
    monitor-exit v1

    return-void

    :cond_7
    :try_start_1
    new-instance v0, Ljava/lang/AssertionError;

    invoke-direct {v0}, Ljava/lang/AssertionError;-><init>()V

    throw v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :catchall_0
    move-exception v0

    monitor-exit v1

    throw v0

    :cond_8
    const-string v0, "Unbalanced enter/exit"

    .line 17
    new-instance v1, Ljava/lang/IllegalStateException;

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {v1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v1
.end method

.method public final i()Z
    .locals 4

    iget-boolean v0, p0, Lj4/b;->e:Z

    const/4 v1, 0x0

    if-nez v0, :cond_0

    return v1

    :cond_0
    iput-boolean v1, p0, Lj4/b;->e:Z

    .line 1
    const-class v0, Lj4/b;

    monitor-enter v0

    .line 2
    :try_start_0
    sget-object v2, Lj4/b;->j:Lj4/b;

    :goto_0
    if-eqz v2, :cond_2

    .line 3
    iget-object v3, v2, Lj4/b;->f:Lj4/b;

    if-ne v3, p0, :cond_1

    iget-object v3, p0, Lj4/b;->f:Lj4/b;

    .line 4
    iput-object v3, v2, Lj4/b;->f:Lj4/b;

    const/4 v2, 0x0

    iput-object v2, p0, Lj4/b;->f:Lj4/b;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_1

    :cond_1
    move-object v2, v3

    goto :goto_0

    :cond_2
    const/4 v1, 0x1

    .line 5
    :goto_1
    monitor-exit v0

    return v1

    :catchall_0
    move-exception v1

    monitor-exit v0

    throw v1
.end method

.method public j(Ljava/io/IOException;)Ljava/io/IOException;
    .locals 2

    new-instance v0, Ljava/io/InterruptedIOException;

    const-string v1, "timeout"

    invoke-direct {v0, v1}, Ljava/io/InterruptedIOException;-><init>(Ljava/lang/String;)V

    if-eqz p1, :cond_0

    invoke-virtual {v0, p1}, Ljava/io/InterruptedIOException;->initCause(Ljava/lang/Throwable;)Ljava/lang/Throwable;

    :cond_0
    return-object v0
.end method

.method public k()V
    .locals 0

    return-void
.end method
