.class public final Lb4/a;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lx3/t;


# static fields
.field public static final a:Lb4/a;


# direct methods
.method public static constructor <clinit>()V
    .locals 1

    new-instance v0, Lb4/a;

    invoke-direct {v0}, Lb4/a;-><init>()V

    sput-object v0, Lb4/a;->a:Lb4/a;

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a(Lx3/t$a;)Lx3/y;
    .locals 11

    check-cast p1, Lc4/f;

    .line 1
    iget-object v0, p1, Lc4/f;->b:Lb4/e;

    .line 2
    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 3
    monitor-enter v0

    :try_start_0
    iget-boolean v1, v0, Lb4/e;->q:Z

    if-eqz v1, :cond_3

    iget-boolean v1, v0, Lb4/e;->p:Z

    const/4 v2, 0x1

    xor-int/2addr v1, v2

    if-eqz v1, :cond_2

    iget-boolean v1, v0, Lb4/e;->o:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    xor-int/2addr v1, v2

    if-eqz v1, :cond_1

    monitor-exit v0

    iget-object v1, v0, Lb4/e;->k:Lb4/d;

    invoke-static {v1}, Ls/d;->x(Ljava/lang/Object;)V

    iget-object v10, v0, Lb4/e;->u:Lx3/v;

    const-string v3, "client"

    .line 4
    invoke-static {v10, v3}, Ls/d;->z(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    :try_start_1
    iget v4, p1, Lc4/f;->g:I

    .line 6
    iget v5, p1, Lc4/f;->h:I

    .line 7
    iget v6, p1, Lc4/f;->i:I

    const/4 v7, 0x0

    .line 8
    iget-boolean v8, v10, Lx3/v;->k:Z

    .line 9
    iget-object v3, p1, Lc4/f;->f:Lx3/x;

    .line 10
    iget-object v3, v3, Lx3/x;->c:Ljava/lang/String;

    const-string v9, "GET"

    .line 11
    invoke-static {v3, v9}, Ls/d;->q(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    xor-int/lit8 v9, v3, 0x1

    move-object v3, v1

    invoke-virtual/range {v3 .. v9}, Lb4/d;->a(IIIIZZ)Lb4/i;

    move-result-object v3

    invoke-virtual {v3, v10, p1}, Lb4/i;->k(Lx3/v;Lc4/f;)Lc4/d;

    move-result-object v3
    :try_end_1
    .catch Lb4/l; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_0

    .line 12
    new-instance v4, Lb4/c;

    iget-object v5, v0, Lb4/e;->g:Lx3/o;

    invoke-direct {v4, v0, v5, v1, v3}, Lb4/c;-><init>(Lb4/e;Lx3/o;Lb4/d;Lc4/d;)V

    iput-object v4, v0, Lb4/e;->n:Lb4/c;

    iput-object v4, v0, Lb4/e;->s:Lb4/c;

    monitor-enter v0

    :try_start_2
    iput-boolean v2, v0, Lb4/e;->o:Z

    iput-boolean v2, v0, Lb4/e;->p:Z
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    monitor-exit v0

    iget-boolean v0, v0, Lb4/e;->r:Z

    if-nez v0, :cond_0

    const/4 v1, 0x0

    const/4 v3, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/16 v8, 0x3d

    move-object v0, p1

    move-object v2, v4

    move v4, v5

    move v5, v6

    move v6, v7

    move v7, v8

    .line 13
    invoke-static/range {v0 .. v7}, Lc4/f;->a(Lc4/f;ILb4/c;Lx3/x;IIII)Lc4/f;

    move-result-object v0

    .line 14
    iget-object p1, p1, Lc4/f;->f:Lx3/x;

    .line 15
    invoke-virtual {v0, p1}, Lc4/f;->b(Lx3/x;)Lx3/y;

    move-result-object p1

    return-object p1

    .line 16
    :cond_0
    new-instance p1, Ljava/io/IOException;

    const-string v0, "Canceled"

    invoke-direct {p1, v0}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw p1

    :catchall_0
    move-exception p1

    monitor-exit v0

    throw p1

    :catch_0
    move-exception p1

    .line 17
    invoke-virtual {v1, p1}, Lb4/d;->c(Ljava/io/IOException;)V

    new-instance v0, Lb4/l;

    invoke-direct {v0, p1}, Lb4/l;-><init>(Ljava/io/IOException;)V

    throw v0

    :catch_1
    move-exception p1

    .line 18
    iget-object v0, p1, Lb4/l;->f:Ljava/io/IOException;

    .line 19
    invoke-virtual {v1, v0}, Lb4/d;->c(Ljava/io/IOException;)V

    throw p1

    :cond_1
    :try_start_3
    const-string p1, "Check failed."

    .line 20
    new-instance v1, Ljava/lang/IllegalStateException;

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v1, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_2
    const-string p1, "Check failed."

    new-instance v1, Ljava/lang/IllegalStateException;

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v1, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_3
    const-string p1, "released"

    new-instance v1, Ljava/lang/IllegalStateException;

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v1, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    :catchall_1
    move-exception p1

    monitor-exit v0

    throw p1
.end method
