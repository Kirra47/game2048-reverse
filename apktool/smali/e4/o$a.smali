.class public final Le4/o$a;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lj4/w;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Le4/o;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "a"
.end annotation


# instance fields
.field public final f:Lj4/e;

.field public g:Z

.field public h:Z

.field public final synthetic i:Le4/o;


# direct methods
.method public constructor <init>(Le4/o;Z)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z)V"
        }
    .end annotation

    iput-object p1, p0, Le4/o$a;->i:Le4/o;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-boolean p2, p0, Le4/o$a;->h:Z

    new-instance p1, Lj4/e;

    invoke-direct {p1}, Lj4/e;-><init>()V

    iput-object p1, p0, Le4/o$a;->f:Lj4/e;

    return-void
.end method


# virtual methods
.method public c()Lj4/z;
    .locals 1

    iget-object v0, p0, Le4/o$a;->i:Le4/o;

    .line 1
    iget-object v0, v0, Le4/o;->j:Le4/o$c;

    return-object v0
.end method

.method public close()V
    .locals 14

    iget-object v0, p0, Le4/o$a;->i:Le4/o;

    sget-object v1, Ly3/c;->a:[B

    monitor-enter v0

    :try_start_0
    iget-boolean v1, p0, Le4/o$a;->g:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    if-eqz v1, :cond_0

    monitor-exit v0

    return-void

    :cond_0
    :try_start_1
    iget-object v1, p0, Le4/o$a;->i:Le4/o;

    invoke-virtual {v1}, Le4/o;->f()Le4/b;

    move-result-object v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    const/4 v2, 0x0

    const/4 v3, 0x1

    if-nez v1, :cond_1

    const/4 v1, 0x1

    goto :goto_0

    :cond_1
    const/4 v1, 0x0

    :goto_0
    monitor-exit v0

    iget-object v0, p0, Le4/o$a;->i:Le4/o;

    .line 1
    iget-object v4, v0, Le4/o;->h:Le4/o$a;

    .line 2
    iget-boolean v4, v4, Le4/o$a;->h:Z

    if-nez v4, :cond_4

    iget-object v4, p0, Le4/o$a;->f:Lj4/e;

    .line 3
    iget-wide v4, v4, Lj4/e;->g:J

    const-wide/16 v6, 0x0

    cmp-long v8, v4, v6

    if-lez v8, :cond_2

    const/4 v2, 0x1

    :cond_2
    if-eqz v2, :cond_3

    .line 4
    :goto_1
    iget-object v0, p0, Le4/o$a;->f:Lj4/e;

    .line 5
    iget-wide v0, v0, Lj4/e;->g:J

    cmp-long v2, v0, v6

    if-lez v2, :cond_4

    .line 6
    invoke-virtual {p0, v3}, Le4/o$a;->y(Z)V

    goto :goto_1

    :cond_3
    if-eqz v1, :cond_4

    .line 7
    iget-object v8, v0, Le4/o;->n:Le4/f;

    .line 8
    iget v9, v0, Le4/o;->m:I

    const/4 v10, 0x1

    const/4 v11, 0x0

    const-wide/16 v12, 0x0

    .line 9
    invoke-virtual/range {v8 .. v13}, Le4/f;->E(IZLj4/e;J)V

    :cond_4
    iget-object v0, p0, Le4/o$a;->i:Le4/o;

    monitor-enter v0

    :try_start_2
    iput-boolean v3, p0, Le4/o$a;->g:Z
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    monitor-exit v0

    iget-object v0, p0, Le4/o$a;->i:Le4/o;

    .line 10
    iget-object v0, v0, Le4/o;->n:Le4/f;

    .line 11
    iget-object v0, v0, Le4/f;->E:Le4/p;

    invoke-virtual {v0}, Le4/p;->flush()V

    .line 12
    iget-object v0, p0, Le4/o$a;->i:Le4/o;

    invoke-virtual {v0}, Le4/o;->a()V

    return-void

    :catchall_0
    move-exception v1

    monitor-exit v0

    throw v1

    :catchall_1
    move-exception v1

    monitor-exit v0

    throw v1
.end method

.method public flush()V
    .locals 5

    iget-object v0, p0, Le4/o$a;->i:Le4/o;

    sget-object v1, Ly3/c;->a:[B

    monitor-enter v0

    :try_start_0
    iget-object v1, p0, Le4/o$a;->i:Le4/o;

    invoke-virtual {v1}, Le4/o;->b()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v0

    :goto_0
    iget-object v0, p0, Le4/o$a;->f:Lj4/e;

    .line 1
    iget-wide v0, v0, Lj4/e;->g:J

    const-wide/16 v2, 0x0

    cmp-long v4, v0, v2

    if-lez v4, :cond_0

    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0}, Le4/o$a;->y(Z)V

    iget-object v0, p0, Le4/o$a;->i:Le4/o;

    .line 3
    iget-object v0, v0, Le4/o;->n:Le4/f;

    .line 4
    iget-object v0, v0, Le4/f;->E:Le4/p;

    invoke-virtual {v0}, Le4/p;->flush()V

    goto :goto_0

    :cond_0
    return-void

    :catchall_0
    move-exception v1

    .line 5
    monitor-exit v0

    throw v1
.end method

.method public w(Lj4/e;J)V
    .locals 2

    const-string v0, "source"

    invoke-static {p1, v0}, Ls/d;->z(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, Ly3/c;->a:[B

    iget-object v0, p0, Le4/o$a;->f:Lj4/e;

    invoke-virtual {v0, p1, p2, p3}, Lj4/e;->w(Lj4/e;J)V

    :goto_0
    iget-object p1, p0, Le4/o$a;->f:Lj4/e;

    .line 1
    iget-wide p1, p1, Lj4/e;->g:J

    const-wide/16 v0, 0x4000

    cmp-long p3, p1, v0

    if-ltz p3, :cond_0

    const/4 p1, 0x0

    .line 2
    invoke-virtual {p0, p1}, Le4/o$a;->y(Z)V

    goto :goto_0

    :cond_0
    return-void
.end method

.method public final y(Z)V
    .locals 12

    iget-object v0, p0, Le4/o$a;->i:Le4/o;

    monitor-enter v0

    :try_start_0
    iget-object v1, p0, Le4/o$a;->i:Le4/o;

    .line 1
    iget-object v1, v1, Le4/o;->j:Le4/o$c;

    .line 2
    invoke-virtual {v1}, Lj4/b;->h()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    :goto_0
    :try_start_1
    iget-object v1, p0, Le4/o$a;->i:Le4/o;

    .line 3
    iget-wide v2, v1, Le4/o;->c:J

    .line 4
    iget-wide v4, v1, Le4/o;->d:J

    cmp-long v6, v2, v4

    if-ltz v6, :cond_0

    .line 5
    iget-boolean v2, p0, Le4/o$a;->h:Z

    if-nez v2, :cond_0

    iget-boolean v2, p0, Le4/o$a;->g:Z

    if-nez v2, :cond_0

    invoke-virtual {v1}, Le4/o;->f()Le4/b;

    move-result-object v1

    if-nez v1, :cond_0

    iget-object v1, p0, Le4/o$a;->i:Le4/o;

    invoke-virtual {v1}, Le4/o;->l()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto :goto_0

    :cond_0
    :try_start_2
    iget-object v1, p0, Le4/o$a;->i:Le4/o;

    .line 6
    iget-object v1, v1, Le4/o;->j:Le4/o$c;

    .line 7
    invoke-virtual {v1}, Le4/o$c;->l()V

    iget-object v1, p0, Le4/o$a;->i:Le4/o;

    invoke-virtual {v1}, Le4/o;->b()V

    iget-object v1, p0, Le4/o$a;->i:Le4/o;

    .line 8
    iget-wide v2, v1, Le4/o;->d:J

    .line 9
    iget-wide v4, v1, Le4/o;->c:J

    sub-long/2addr v2, v4

    .line 10
    iget-object v1, p0, Le4/o$a;->f:Lj4/e;

    .line 11
    iget-wide v4, v1, Lj4/e;->g:J

    .line 12
    invoke-static {v2, v3, v4, v5}, Ljava/lang/Math;->min(JJ)J

    move-result-wide v10

    iget-object v1, p0, Le4/o$a;->i:Le4/o;

    .line 13
    iget-wide v2, v1, Le4/o;->c:J

    add-long/2addr v2, v10

    .line 14
    iput-wide v2, v1, Le4/o;->c:J

    if-eqz p1, :cond_1

    .line 15
    iget-object p1, p0, Le4/o$a;->f:Lj4/e;

    .line 16
    iget-wide v2, p1, Lj4/e;->g:J

    cmp-long p1, v10, v2

    if-nez p1, :cond_1

    .line 17
    invoke-virtual {v1}, Le4/o;->f()Le4/b;

    move-result-object p1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    if-nez p1, :cond_1

    const/4 p1, 0x1

    const/4 v8, 0x1

    goto :goto_1

    :cond_1
    const/4 p1, 0x0

    const/4 v8, 0x0

    :goto_1
    monitor-exit v0

    iget-object p1, p0, Le4/o$a;->i:Le4/o;

    .line 18
    iget-object p1, p1, Le4/o;->j:Le4/o$c;

    .line 19
    invoke-virtual {p1}, Lj4/b;->h()V

    :try_start_3
    iget-object p1, p0, Le4/o$a;->i:Le4/o;

    .line 20
    iget-object v6, p1, Le4/o;->n:Le4/f;

    .line 21
    iget v7, p1, Le4/o;->m:I

    .line 22
    iget-object v9, p0, Le4/o$a;->f:Lj4/e;

    invoke-virtual/range {v6 .. v11}, Le4/f;->E(IZLj4/e;J)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    iget-object p1, p0, Le4/o$a;->i:Le4/o;

    .line 23
    iget-object p1, p1, Le4/o;->j:Le4/o$c;

    .line 24
    invoke-virtual {p1}, Le4/o$c;->l()V

    return-void

    :catchall_0
    move-exception p1

    iget-object v0, p0, Le4/o$a;->i:Le4/o;

    .line 25
    iget-object v0, v0, Le4/o;->j:Le4/o$c;

    .line 26
    invoke-virtual {v0}, Le4/o$c;->l()V

    throw p1

    :catchall_1
    move-exception p1

    :try_start_4
    iget-object v1, p0, Le4/o$a;->i:Le4/o;

    .line 27
    iget-object v1, v1, Le4/o;->j:Le4/o$c;

    .line 28
    invoke-virtual {v1}, Le4/o$c;->l()V

    throw p1
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    :catchall_2
    move-exception p1

    monitor-exit v0

    throw p1
.end method
