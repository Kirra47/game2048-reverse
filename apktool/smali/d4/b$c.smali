.class public final Ld4/b$c;
.super Ld4/b$a;
.source ""


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ld4/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "c"
.end annotation


# instance fields
.field public i:J

.field public j:Z

.field public final k:Lx3/s;

.field public final synthetic l:Ld4/b;


# direct methods
.method public constructor <init>(Ld4/b;Lx3/s;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lx3/s;",
            ")V"
        }
    .end annotation

    const-string v0, "url"

    invoke-static {p2, v0}, Ls/d;->z(Ljava/lang/Object;Ljava/lang/String;)V

    iput-object p1, p0, Ld4/b$c;->l:Ld4/b;

    invoke-direct {p0, p1}, Ld4/b$a;-><init>(Ld4/b;)V

    iput-object p2, p0, Ld4/b$c;->k:Lx3/s;

    const-wide/16 p1, -0x1

    iput-wide p1, p0, Ld4/b$c;->i:J

    const/4 p1, 0x1

    iput-boolean p1, p0, Ld4/b$c;->j:Z

    return-void
.end method


# virtual methods
.method public close()V
    .locals 2

    .line 1
    iget-boolean v0, p0, Ld4/b$a;->g:Z

    if-eqz v0, :cond_0

    return-void

    .line 2
    :cond_0
    iget-boolean v0, p0, Ld4/b$c;->j:Z

    if-eqz v0, :cond_1

    const/16 v0, 0x64

    sget-object v1, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    invoke-static {p0, v0, v1}, Ly3/c;->h(Lj4/y;ILjava/util/concurrent/TimeUnit;)Z

    move-result v0

    if-nez v0, :cond_1

    iget-object v0, p0, Ld4/b$c;->l:Ld4/b;

    .line 3
    iget-object v0, v0, Ld4/b;->e:Lb4/i;

    .line 4
    invoke-virtual {v0}, Lb4/i;->l()V

    invoke-virtual {p0}, Ld4/b$a;->y()V

    :cond_1
    const/4 v0, 0x1

    .line 5
    iput-boolean v0, p0, Ld4/b$a;->g:Z

    return-void
.end method

.method public g(Lj4/e;J)J
    .locals 10

    const-string v0, "sink"

    invoke-static {p1, v0}, Ls/d;->z(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x1

    const/4 v1, 0x0

    const-wide/16 v2, 0x0

    cmp-long v4, p2, v2

    if-ltz v4, :cond_0

    const/4 v4, 0x1

    goto :goto_0

    :cond_0
    const/4 v4, 0x0

    :goto_0
    if-eqz v4, :cond_c

    .line 1
    iget-boolean v4, p0, Ld4/b$a;->g:Z

    xor-int/2addr v4, v0

    if-eqz v4, :cond_b

    .line 2
    iget-boolean v4, p0, Ld4/b$c;->j:Z

    const-wide/16 v5, -0x1

    if-nez v4, :cond_1

    return-wide v5

    :cond_1
    iget-wide v7, p0, Ld4/b$c;->i:J

    cmp-long v4, v7, v2

    if-eqz v4, :cond_2

    cmp-long v4, v7, v5

    if-nez v4, :cond_7

    :cond_2
    cmp-long v4, v7, v5

    if-eqz v4, :cond_3

    .line 3
    iget-object v4, p0, Ld4/b$c;->l:Ld4/b;

    .line 4
    iget-object v4, v4, Ld4/b;->f:Lj4/g;

    .line 5
    invoke-interface {v4}, Lj4/g;->o()Ljava/lang/String;

    :cond_3
    :try_start_0
    iget-object v4, p0, Ld4/b$c;->l:Ld4/b;

    .line 6
    iget-object v4, v4, Ld4/b;->f:Lj4/g;

    .line 7
    invoke-interface {v4}, Lj4/g;->u()J

    move-result-wide v7

    iput-wide v7, p0, Ld4/b$c;->i:J

    iget-object v4, p0, Ld4/b$c;->l:Ld4/b;

    .line 8
    iget-object v4, v4, Ld4/b;->f:Lj4/g;

    .line 9
    invoke-interface {v4}, Lj4/g;->o()Ljava/lang/String;

    move-result-object v4

    if-eqz v4, :cond_a

    invoke-static {v4}, Lw3/j;->K0(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v4

    iget-wide v7, p0, Ld4/b$c;->i:J

    cmp-long v9, v7, v2

    if-ltz v9, :cond_9

    invoke-virtual {v4}, Ljava/lang/String;->length()I

    move-result v7

    if-lez v7, :cond_4

    goto :goto_1

    :cond_4
    const/4 v0, 0x0

    :goto_1
    if-eqz v0, :cond_5

    const-string v0, ";"

    const/4 v7, 0x2

    invoke-static {v4, v0, v1, v7}, Lw3/g;->v0(Ljava/lang/String;Ljava/lang/String;ZI)Z

    move-result v0
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    if-eqz v0, :cond_9

    :cond_5
    iget-wide v7, p0, Ld4/b$c;->i:J

    cmp-long v0, v7, v2

    if-nez v0, :cond_6

    iput-boolean v1, p0, Ld4/b$c;->j:Z

    iget-object v0, p0, Ld4/b$c;->l:Ld4/b;

    .line 10
    iget-object v1, v0, Ld4/b;->b:Ld4/a;

    .line 11
    invoke-virtual {v1}, Ld4/a;->a()Lx3/r;

    move-result-object v1

    .line 12
    iput-object v1, v0, Ld4/b;->c:Lx3/r;

    .line 13
    iget-object v0, p0, Ld4/b$c;->l:Ld4/b;

    .line 14
    iget-object v0, v0, Ld4/b;->d:Lx3/v;

    .line 15
    invoke-static {v0}, Ls/d;->x(Ljava/lang/Object;)V

    .line 16
    iget-object v0, v0, Lx3/v;->o:Lx3/l;

    .line 17
    iget-object v1, p0, Ld4/b$c;->k:Lx3/s;

    iget-object v2, p0, Ld4/b$c;->l:Ld4/b;

    .line 18
    iget-object v2, v2, Ld4/b;->c:Lx3/r;

    .line 19
    invoke-static {v2}, Ls/d;->x(Ljava/lang/Object;)V

    invoke-static {v0, v1, v2}, Lc4/e;->b(Lx3/l;Lx3/s;Lx3/r;)V

    invoke-virtual {p0}, Ld4/b$a;->y()V

    .line 20
    :cond_6
    iget-boolean v0, p0, Ld4/b$c;->j:Z

    if-nez v0, :cond_7

    return-wide v5

    :cond_7
    iget-wide v0, p0, Ld4/b$c;->i:J

    invoke-static {p2, p3, v0, v1}, Ljava/lang/Math;->min(JJ)J

    move-result-wide p2

    invoke-super {p0, p1, p2, p3}, Ld4/b$a;->g(Lj4/e;J)J

    move-result-wide p1

    cmp-long p3, p1, v5

    if-eqz p3, :cond_8

    iget-wide v0, p0, Ld4/b$c;->i:J

    sub-long/2addr v0, p1

    iput-wide v0, p0, Ld4/b$c;->i:J

    return-wide p1

    :cond_8
    iget-object p1, p0, Ld4/b$c;->l:Ld4/b;

    .line 21
    iget-object p1, p1, Ld4/b;->e:Lb4/i;

    .line 22
    invoke-virtual {p1}, Lb4/i;->l()V

    new-instance p1, Ljava/net/ProtocolException;

    const-string p2, "unexpected end of stream"

    invoke-direct {p1, p2}, Ljava/net/ProtocolException;-><init>(Ljava/lang/String;)V

    invoke-virtual {p0}, Ld4/b$a;->y()V

    throw p1

    .line 23
    :cond_9
    :try_start_1
    new-instance p1, Ljava/net/ProtocolException;

    new-instance p2, Ljava/lang/StringBuilder;

    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    const-string p3, "expected chunk size and optional extensions"

    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p3, " but was \""

    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-wide v0, p0, Ld4/b$c;->i:J

    invoke-virtual {p2, v0, v1}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {p2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 p3, 0x22

    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/net/ProtocolException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_a
    new-instance p1, Ljava/lang/NullPointerException;

    const-string p2, "null cannot be cast to non-null type kotlin.CharSequence"

    invoke-direct {p1, p2}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw p1
    :try_end_1
    .catch Ljava/lang/NumberFormatException; {:try_start_1 .. :try_end_1} :catch_0

    :catch_0
    move-exception p1

    new-instance p2, Ljava/net/ProtocolException;

    invoke-virtual {p1}, Ljava/lang/NumberFormatException;->getMessage()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Ljava/net/ProtocolException;-><init>(Ljava/lang/String;)V

    throw p2

    .line 24
    :cond_b
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "closed"

    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_c
    const-string p1, "byteCount < 0: "

    invoke-static {p1, p2, p3}, Landroidx/activity/result/a;->g(Ljava/lang/String;J)Ljava/lang/String;

    move-result-object p1

    new-instance p2, Ljava/lang/IllegalArgumentException;

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p2
.end method
