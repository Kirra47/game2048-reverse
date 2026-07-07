.class public final Ld1/s;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ld1/t;
.implements Ly1/a$d;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<Z:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Ld1/t<",
        "TZ;>;",
        "Ly1/a$d;"
    }
.end annotation


# static fields
.field public static final j:Lf0/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lf0/c<",
            "Ld1/s<",
            "*>;>;"
        }
    .end annotation
.end field


# instance fields
.field public final f:Ly1/d;

.field public g:Ld1/t;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ld1/t<",
            "TZ;>;"
        }
    .end annotation
.end field

.field public h:Z

.field public i:Z


# direct methods
.method public static constructor <clinit>()V
    .locals 4

    new-instance v0, Ld1/s$a;

    invoke-direct {v0}, Ld1/s$a;-><init>()V

    .line 1
    new-instance v1, Lf0/d;

    const/16 v2, 0x14

    invoke-direct {v1, v2}, Lf0/d;-><init>(I)V

    .line 2
    sget-object v2, Ly1/a;->a:Ly1/a$e;

    .line 3
    new-instance v3, Ly1/a$c;

    invoke-direct {v3, v1, v0, v2}, Ly1/a$c;-><init>(Lf0/c;Ly1/a$b;Ly1/a$e;)V

    .line 4
    sput-object v3, Ld1/s;->j:Lf0/c;

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 1
    new-instance v0, Ly1/d$b;

    invoke-direct {v0}, Ly1/d$b;-><init>()V

    .line 2
    iput-object v0, p0, Ld1/s;->f:Ly1/d;

    return-void
.end method

.method public static b(Ld1/t;)Ld1/s;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<Z:",
            "Ljava/lang/Object;",
            ">(",
            "Ld1/t<",
            "TZ;>;)",
            "Ld1/s<",
            "TZ;>;"
        }
    .end annotation

    sget-object v0, Ld1/s;->j:Lf0/c;

    check-cast v0, Ly1/a$c;

    invoke-virtual {v0}, Ly1/a$c;->b()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ld1/s;

    const-string v1, "Argument must not be null"

    .line 1
    invoke-static {v0, v1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    const/4 v1, 0x0

    .line 2
    iput-boolean v1, v0, Ld1/s;->i:Z

    const/4 v1, 0x1

    iput-boolean v1, v0, Ld1/s;->h:Z

    iput-object p0, v0, Ld1/s;->g:Ld1/t;

    return-object v0
.end method


# virtual methods
.method public declared-synchronized a()V
    .locals 1

    monitor-enter p0

    :try_start_0
    iget-object v0, p0, Ld1/s;->f:Ly1/d;

    invoke-virtual {v0}, Ly1/d;->a()V

    const/4 v0, 0x1

    iput-boolean v0, p0, Ld1/s;->i:Z

    iget-boolean v0, p0, Ld1/s;->h:Z

    if-nez v0, :cond_0

    iget-object v0, p0, Ld1/s;->g:Ld1/t;

    invoke-interface {v0}, Ld1/t;->a()V

    const/4 v0, 0x0

    .line 1
    iput-object v0, p0, Ld1/s;->g:Ld1/t;

    sget-object v0, Ld1/s;->j:Lf0/c;

    check-cast v0, Ly1/a$c;

    invoke-virtual {v0, p0}, Ly1/a$c;->a(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 2
    :cond_0
    monitor-exit p0

    return-void

    :catchall_0
    move-exception v0

    monitor-exit p0

    throw v0
.end method

.method public c()Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TZ;"
        }
    .end annotation

    iget-object v0, p0, Ld1/s;->g:Ld1/t;

    invoke-interface {v0}, Ld1/t;->c()Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method

.method public d()I
    .locals 1

    iget-object v0, p0, Ld1/s;->g:Ld1/t;

    invoke-interface {v0}, Ld1/t;->d()I

    move-result v0

    return v0
.end method

.method public e()Ljava/lang/Class;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/lang/Class<",
            "TZ;>;"
        }
    .end annotation

    iget-object v0, p0, Ld1/s;->g:Ld1/t;

    invoke-interface {v0}, Ld1/t;->e()Ljava/lang/Class;

    move-result-object v0

    return-object v0
.end method

.method public declared-synchronized f()V
    .locals 2

    monitor-enter p0

    :try_start_0
    iget-object v0, p0, Ld1/s;->f:Ly1/d;

    invoke-virtual {v0}, Ly1/d;->a()V

    iget-boolean v0, p0, Ld1/s;->h:Z

    if-eqz v0, :cond_1

    const/4 v0, 0x0

    iput-boolean v0, p0, Ld1/s;->h:Z

    iget-boolean v0, p0, Ld1/s;->i:Z

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Ld1/s;->a()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :cond_0
    monitor-exit p0

    return-void

    :cond_1
    :try_start_1
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "Already unlocked"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :catchall_0
    move-exception v0

    monitor-exit p0

    throw v0
.end method

.method public g()Ly1/d;
    .locals 1

    iget-object v0, p0, Ld1/s;->f:Ly1/d;

    return-object v0
.end method
