.class public final Le4/i;
.super La4/a;
.source ""


# instance fields
.field public final synthetic e:Le4/f;

.field public final synthetic f:I

.field public final synthetic g:Ljava/util/List;

.field public final synthetic h:Z


# direct methods
.method public constructor <init>(Ljava/lang/String;ZLjava/lang/String;ZLe4/f;ILjava/util/List;Z)V
    .locals 0

    iput-object p5, p0, Le4/i;->e:Le4/f;

    iput p6, p0, Le4/i;->f:I

    iput-object p7, p0, Le4/i;->g:Ljava/util/List;

    iput-boolean p8, p0, Le4/i;->h:Z

    invoke-direct {p0, p3, p4}, La4/a;-><init>(Ljava/lang/String;Z)V

    return-void
.end method


# virtual methods
.method public a()J
    .locals 4

    iget-object v0, p0, Le4/i;->e:Le4/f;

    .line 1
    iget-object v0, v0, Le4/f;->q:Le4/r;

    .line 2
    iget v1, p0, Le4/i;->f:I

    iget-object v2, p0, Le4/i;->g:Ljava/util/List;

    iget-boolean v3, p0, Le4/i;->h:Z

    invoke-interface {v0, v1, v2, v3}, Le4/r;->c(ILjava/util/List;Z)Z

    move-result v0

    if-eqz v0, :cond_0

    :try_start_0
    iget-object v1, p0, Le4/i;->e:Le4/f;

    .line 3
    iget-object v1, v1, Le4/f;->E:Le4/p;

    .line 4
    iget v2, p0, Le4/i;->f:I

    sget-object v3, Le4/b;->l:Le4/b;

    invoke-virtual {v1, v2, v3}, Le4/p;->E(ILe4/b;)V

    :cond_0
    if-nez v0, :cond_1

    iget-boolean v0, p0, Le4/i;->h:Z

    if-eqz v0, :cond_2

    :cond_1
    iget-object v0, p0, Le4/i;->e:Le4/f;

    monitor-enter v0
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    :try_start_1
    iget-object v1, p0, Le4/i;->e:Le4/f;

    .line 5
    iget-object v1, v1, Le4/f;->G:Ljava/util/Set;

    .line 6
    iget v2, p0, Le4/i;->f:I

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-interface {v1, v2}, Ljava/util/Set;->remove(Ljava/lang/Object;)Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :try_start_2
    monitor-exit v0

    goto :goto_0

    :catchall_0
    move-exception v1

    monitor-exit v0

    throw v1
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_0

    :catch_0
    :cond_2
    :goto_0
    const-wide/16 v0, -0x1

    return-wide v0
.end method
