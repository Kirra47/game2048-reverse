.class public Lj4/k;
.super Lj4/z;
.source ""


# instance fields
.field public e:Lj4/z;


# direct methods
.method public constructor <init>(Lj4/z;)V
    .locals 1

    const-string v0, "delegate"

    invoke-static {p1, v0}, Ls/d;->z(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Lj4/z;-><init>()V

    iput-object p1, p0, Lj4/k;->e:Lj4/z;

    return-void
.end method


# virtual methods
.method public a()Lj4/z;
    .locals 1

    iget-object v0, p0, Lj4/k;->e:Lj4/z;

    invoke-virtual {v0}, Lj4/z;->a()Lj4/z;

    move-result-object v0

    return-object v0
.end method

.method public b()Lj4/z;
    .locals 1

    iget-object v0, p0, Lj4/k;->e:Lj4/z;

    invoke-virtual {v0}, Lj4/z;->b()Lj4/z;

    move-result-object v0

    return-object v0
.end method

.method public c()J
    .locals 2

    iget-object v0, p0, Lj4/k;->e:Lj4/z;

    invoke-virtual {v0}, Lj4/z;->c()J

    move-result-wide v0

    return-wide v0
.end method

.method public d(J)Lj4/z;
    .locals 1

    iget-object v0, p0, Lj4/k;->e:Lj4/z;

    invoke-virtual {v0, p1, p2}, Lj4/z;->d(J)Lj4/z;

    move-result-object p1

    return-object p1
.end method

.method public e()Z
    .locals 1

    iget-object v0, p0, Lj4/k;->e:Lj4/z;

    invoke-virtual {v0}, Lj4/z;->e()Z

    move-result v0

    return v0
.end method

.method public f()V
    .locals 1

    iget-object v0, p0, Lj4/k;->e:Lj4/z;

    invoke-virtual {v0}, Lj4/z;->f()V

    return-void
.end method

.method public g(JLjava/util/concurrent/TimeUnit;)Lj4/z;
    .locals 1

    const-string v0, "unit"

    invoke-static {p3, v0}, Ls/d;->z(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lj4/k;->e:Lj4/z;

    invoke-virtual {v0, p1, p2, p3}, Lj4/z;->g(JLjava/util/concurrent/TimeUnit;)Lj4/z;

    move-result-object p1

    return-object p1
.end method
