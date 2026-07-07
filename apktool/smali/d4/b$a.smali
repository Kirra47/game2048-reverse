.class public abstract Ld4/b$a;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lj4/y;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ld4/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x401
    name = "a"
.end annotation


# instance fields
.field public final f:Lj4/k;

.field public g:Z

.field public final synthetic h:Ld4/b;


# direct methods
.method public constructor <init>(Ld4/b;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    iput-object p1, p0, Ld4/b$a;->h:Ld4/b;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Lj4/k;

    .line 1
    iget-object p1, p1, Ld4/b;->f:Lj4/g;

    .line 2
    invoke-interface {p1}, Lj4/y;->c()Lj4/z;

    move-result-object p1

    invoke-direct {v0, p1}, Lj4/k;-><init>(Lj4/z;)V

    iput-object v0, p0, Ld4/b$a;->f:Lj4/k;

    return-void
.end method


# virtual methods
.method public c()Lj4/z;
    .locals 1

    iget-object v0, p0, Ld4/b$a;->f:Lj4/k;

    return-object v0
.end method

.method public g(Lj4/e;J)J
    .locals 1

    :try_start_0
    iget-object v0, p0, Ld4/b$a;->h:Ld4/b;

    .line 1
    iget-object v0, v0, Ld4/b;->f:Lj4/g;

    .line 2
    invoke-interface {v0, p1, p2, p3}, Lj4/y;->g(Lj4/e;J)J

    move-result-wide p1
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    return-wide p1

    :catch_0
    move-exception p1

    iget-object p2, p0, Ld4/b$a;->h:Ld4/b;

    .line 3
    iget-object p2, p2, Ld4/b;->e:Lb4/i;

    .line 4
    invoke-virtual {p2}, Lb4/i;->l()V

    invoke-virtual {p0}, Ld4/b$a;->y()V

    throw p1
.end method

.method public final y()V
    .locals 4

    iget-object v0, p0, Ld4/b$a;->h:Ld4/b;

    .line 1
    iget v1, v0, Ld4/b;->a:I

    const/4 v2, 0x6

    if-ne v1, v2, :cond_0

    return-void

    :cond_0
    const/4 v3, 0x5

    if-ne v1, v3, :cond_1

    .line 2
    iget-object v1, p0, Ld4/b$a;->f:Lj4/k;

    invoke-static {v0, v1}, Ld4/b;->i(Ld4/b;Lj4/k;)V

    iget-object v0, p0, Ld4/b$a;->h:Ld4/b;

    .line 3
    iput v2, v0, Ld4/b;->a:I

    return-void

    .line 4
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "state: "

    invoke-static {v1}, Landroidx/activity/result/a;->l(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    iget-object v2, p0, Ld4/b$a;->h:Ld4/b;

    .line 5
    iget v2, v2, Ld4/b;->a:I

    .line 6
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method
