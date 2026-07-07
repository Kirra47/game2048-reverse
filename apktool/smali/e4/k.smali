.class public final Le4/k;
.super La4/a;
.source ""


# instance fields
.field public final synthetic e:Le4/f;

.field public final synthetic f:I

.field public final synthetic g:Le4/b;


# direct methods
.method public constructor <init>(Ljava/lang/String;ZLjava/lang/String;ZLe4/f;ILe4/b;)V
    .locals 0

    iput-object p5, p0, Le4/k;->e:Le4/f;

    iput p6, p0, Le4/k;->f:I

    iput-object p7, p0, Le4/k;->g:Le4/b;

    invoke-direct {p0, p3, p4}, La4/a;-><init>(Ljava/lang/String;Z)V

    return-void
.end method


# virtual methods
.method public a()J
    .locals 3

    iget-object v0, p0, Le4/k;->e:Le4/f;

    .line 1
    iget-object v0, v0, Le4/f;->q:Le4/r;

    .line 2
    iget v1, p0, Le4/k;->f:I

    iget-object v2, p0, Le4/k;->g:Le4/b;

    invoke-interface {v0, v1, v2}, Le4/r;->j(ILe4/b;)V

    iget-object v0, p0, Le4/k;->e:Le4/f;

    monitor-enter v0

    :try_start_0
    iget-object v1, p0, Le4/k;->e:Le4/f;

    .line 3
    iget-object v1, v1, Le4/f;->G:Ljava/util/Set;

    .line 4
    iget v2, p0, Le4/k;->f:I

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-interface {v1, v2}, Ljava/util/Set;->remove(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v0

    const-wide/16 v0, -0x1

    return-wide v0

    :catchall_0
    move-exception v1

    monitor-exit v0

    throw v1
.end method
