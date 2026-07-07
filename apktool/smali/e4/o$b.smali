.class public final Le4/o$b;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lj4/y;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Le4/o;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "b"
.end annotation


# instance fields
.field public final f:Lj4/e;

.field public final g:Lj4/e;

.field public h:Z

.field public final i:J

.field public j:Z

.field public final synthetic k:Le4/o;


# direct methods
.method public constructor <init>(Le4/o;JZ)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(JZ)V"
        }
    .end annotation

    iput-object p1, p0, Le4/o$b;->k:Le4/o;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-wide p2, p0, Le4/o$b;->i:J

    iput-boolean p4, p0, Le4/o$b;->j:Z

    new-instance p1, Lj4/e;

    invoke-direct {p1}, Lj4/e;-><init>()V

    iput-object p1, p0, Le4/o$b;->f:Lj4/e;

    new-instance p1, Lj4/e;

    invoke-direct {p1}, Lj4/e;-><init>()V

    iput-object p1, p0, Le4/o$b;->g:Lj4/e;

    return-void
.end method


# virtual methods
.method public c()Lj4/z;
    .locals 1

    iget-object v0, p0, Le4/o$b;->k:Le4/o;

    .line 1
    iget-object v0, v0, Le4/o;->i:Le4/o$c;

    return-object v0
.end method

.method public close()V
    .locals 5

    iget-object v0, p0, Le4/o$b;->k:Le4/o;

    monitor-enter v0

    const/4 v1, 0x1

    :try_start_0
    iput-boolean v1, p0, Le4/o$b;->h:Z

    iget-object v1, p0, Le4/o$b;->g:Lj4/e;

    .line 1
    iget-wide v2, v1, Lj4/e;->g:J

    .line 2
    invoke-virtual {v1, v2, v3}, Lj4/e;->a(J)V

    .line 3
    iget-object v1, p0, Le4/o$b;->k:Le4/o;

    if-eqz v1, :cond_1

    invoke-virtual {v1}, Ljava/lang/Object;->notifyAll()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v0

    const-wide/16 v0, 0x0

    cmp-long v4, v2, v0

    if-lez v4, :cond_0

    invoke-virtual {p0, v2, v3}, Le4/o$b;->y(J)V

    :cond_0
    iget-object v0, p0, Le4/o$b;->k:Le4/o;

    invoke-virtual {v0}, Le4/o;->a()V

    return-void

    :cond_1
    :try_start_1
    new-instance v1, Ljava/lang/NullPointerException;

    const-string v2, "null cannot be cast to non-null type java.lang.Object"

    invoke-direct {v1, v2}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :catchall_0
    move-exception v1

    monitor-exit v0

    throw v1
.end method

.method public g(Lj4/e;J)J
    .locals 11

    const-string v0, "sink"

    invoke-static {p1, v0}, Ls/d;->z(Ljava/lang/Object;Ljava/lang/String;)V

    const-wide/16 v0, 0x0

    cmp-long v2, p2, v0

    if-ltz v2, :cond_0

    const/4 v2, 0x1

    goto :goto_0

    :cond_0
    const/4 v2, 0x0

    :goto_0
    if-eqz v2, :cond_a

    :goto_1
    const/4 v2, 0x0

    iget-object v3, p0, Le4/o$b;->k:Le4/o;

    monitor-enter v3

    :try_start_0
    iget-object v4, p0, Le4/o$b;->k:Le4/o;

    .line 1
    iget-object v4, v4, Le4/o;->i:Le4/o$c;

    .line 2
    invoke-virtual {v4}, Lj4/b;->h()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    :try_start_1
    iget-object v4, p0, Le4/o$b;->k:Le4/o;

    invoke-virtual {v4}, Le4/o;->f()Le4/b;

    move-result-object v4

    if-eqz v4, :cond_2

    iget-object v2, p0, Le4/o$b;->k:Le4/o;

    .line 3
    iget-object v2, v2, Le4/o;->l:Ljava/io/IOException;

    if-eqz v2, :cond_1

    goto :goto_2

    .line 4
    :cond_1
    new-instance v2, Le4/t;

    iget-object v4, p0, Le4/o$b;->k:Le4/o;

    invoke-virtual {v4}, Le4/o;->f()Le4/b;

    move-result-object v4

    invoke-static {v4}, Ls/d;->x(Ljava/lang/Object;)V

    invoke-direct {v2, v4}, Le4/t;-><init>(Le4/b;)V

    :cond_2
    :goto_2
    iget-boolean v4, p0, Le4/o$b;->h:Z

    if-nez v4, :cond_9

    iget-object v4, p0, Le4/o$b;->g:Lj4/e;

    .line 5
    iget-wide v5, v4, Lj4/e;->g:J

    const-wide/16 v7, -0x1

    cmp-long v9, v5, v0

    if-lez v9, :cond_3

    .line 6
    invoke-static {p2, p3, v5, v6}, Ljava/lang/Math;->min(JJ)J

    move-result-wide v0

    invoke-virtual {v4, p1, v0, v1}, Lj4/e;->g(Lj4/e;J)J

    move-result-wide v0

    iget-object v4, p0, Le4/o$b;->k:Le4/o;

    .line 7
    iget-wide v5, v4, Le4/o;->a:J

    add-long/2addr v5, v0

    .line 8
    iput-wide v5, v4, Le4/o;->a:J

    .line 9
    iget-wide v9, v4, Le4/o;->b:J

    sub-long/2addr v5, v9

    if-nez v2, :cond_5

    .line 10
    iget-object v4, v4, Le4/o;->n:Le4/f;

    .line 11
    iget-object v4, v4, Le4/f;->x:Le4/s;

    .line 12
    invoke-virtual {v4}, Le4/s;->a()I

    move-result v4

    div-int/lit8 v4, v4, 0x2

    int-to-long v9, v4

    cmp-long v4, v5, v9

    if-ltz v4, :cond_5

    iget-object v4, p0, Le4/o$b;->k:Le4/o;

    .line 13
    iget-object v9, v4, Le4/o;->n:Le4/f;

    .line 14
    iget v4, v4, Le4/o;->m:I

    .line 15
    invoke-virtual {v9, v4, v5, v6}, Le4/f;->H(IJ)V

    iget-object v4, p0, Le4/o$b;->k:Le4/o;

    .line 16
    iget-wide v5, v4, Le4/o;->a:J

    .line 17
    iput-wide v5, v4, Le4/o;->b:J

    goto :goto_3

    .line 18
    :cond_3
    iget-boolean v0, p0, Le4/o$b;->j:Z

    if-nez v0, :cond_4

    if-nez v2, :cond_4

    iget-object v0, p0, Le4/o$b;->k:Le4/o;

    invoke-virtual {v0}, Le4/o;->l()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    const/4 v0, 0x1

    move-wide v4, v7

    goto :goto_4

    :cond_4
    move-wide v0, v7

    :cond_5
    :goto_3
    const/4 v4, 0x0

    move-wide v4, v0

    const/4 v0, 0x0

    :goto_4
    :try_start_2
    iget-object v1, p0, Le4/o$b;->k:Le4/o;

    .line 19
    iget-object v1, v1, Le4/o;->i:Le4/o$c;

    .line 20
    invoke-virtual {v1}, Le4/o$c;->l()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    monitor-exit v3

    if-eqz v0, :cond_6

    const-wide/16 v0, 0x0

    goto/16 :goto_1

    :cond_6
    cmp-long p1, v4, v7

    if-eqz p1, :cond_7

    invoke-virtual {p0, v4, v5}, Le4/o$b;->y(J)V

    return-wide v4

    :cond_7
    if-nez v2, :cond_8

    return-wide v7

    :cond_8
    throw v2

    :cond_9
    :try_start_3
    new-instance p1, Ljava/io/IOException;

    const-string p2, "stream closed"

    invoke-direct {p1, p2}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw p1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    :catchall_0
    move-exception p1

    :try_start_4
    iget-object p2, p0, Le4/o$b;->k:Le4/o;

    .line 21
    iget-object p2, p2, Le4/o;->i:Le4/o$c;

    .line 22
    invoke-virtual {p2}, Le4/o$c;->l()V

    throw p1
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    :catchall_1
    move-exception p1

    monitor-exit v3

    throw p1

    :cond_a
    const-string p1, "byteCount < 0: "

    invoke-static {p1, p2, p3}, Landroidx/activity/result/a;->g(Ljava/lang/String;J)Ljava/lang/String;

    move-result-object p1

    new-instance p2, Ljava/lang/IllegalArgumentException;

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p2
.end method

.method public final y(J)V
    .locals 2

    iget-object v0, p0, Le4/o$b;->k:Le4/o;

    sget-object v1, Ly3/c;->a:[B

    .line 1
    iget-object v0, v0, Le4/o;->n:Le4/f;

    .line 2
    invoke-virtual {v0, p1, p2}, Le4/f;->D(J)V

    return-void
.end method
