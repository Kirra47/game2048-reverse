.class public final Lg3/b;
.super Ljava/lang/Object;
.source ""


# instance fields
.field public a:Z

.field public b:Lg3/a;

.field public c:Z

.field public d:Lg3/a;


# direct methods
.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 1
    new-instance v0, Lg3/a;

    invoke-direct {v0}, Lg3/a;-><init>()V

    invoke-virtual {v0}, Lg3/a;->a()V

    .line 2
    iput-object v0, p0, Lg3/b;->b:Lg3/a;

    .line 3
    new-instance v0, Lg3/a;

    invoke-direct {v0}, Lg3/a;-><init>()V

    invoke-virtual {v0}, Lg3/a;->a()V

    .line 4
    iput-object v0, p0, Lg3/b;->d:Lg3/a;

    return-void
.end method


# virtual methods
.method public final a()Lg3/b;
    .locals 2

    const/4 v0, 0x0

    iput-boolean v0, p0, Lg3/b;->a:Z

    iget-object v1, p0, Lg3/b;->b:Lg3/a;

    .line 1
    iput v0, v1, Lg3/a;->a:I

    const/4 v0, -0x1

    iput v0, v1, Lg3/a;->b:I

    iput v0, v1, Lg3/a;->c:I

    return-object p0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 4

    instance-of v0, p1, Lg3/b;

    const/4 v1, 0x0

    if-nez v0, :cond_0

    return v1

    :cond_0
    const/4 v0, 0x1

    if-ne p0, p1, :cond_1

    return v0

    :cond_1
    iget-boolean v2, p0, Lg3/b;->c:Z

    check-cast p1, Lg3/b;

    iget-boolean v3, p1, Lg3/b;->c:Z

    if-ne v2, v3, :cond_2

    iget-object v2, p0, Lg3/b;->b:Lg3/a;

    iget-object v3, p1, Lg3/b;->b:Lg3/a;

    invoke-static {v2, v3}, Ls/d;->q(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_2

    iget-object v2, p0, Lg3/b;->d:Lg3/a;

    iget-object v3, p1, Lg3/b;->d:Lg3/a;

    invoke-static {v2, v3}, Ls/d;->q(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_2

    iget-boolean v2, p0, Lg3/b;->a:Z

    iget-boolean p1, p1, Lg3/b;->a:Z

    if-ne v2, p1, :cond_2

    const/4 v1, 0x1

    :cond_2
    return v1
.end method

.method public hashCode()I
    .locals 3

    const/4 v0, 0x4

    new-array v0, v0, [Ljava/lang/Object;

    const/4 v1, 0x0

    iget-boolean v2, p0, Lg3/b;->c:Z

    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v2

    aput-object v2, v0, v1

    const/4 v1, 0x1

    iget-boolean v2, p0, Lg3/b;->a:Z

    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v2

    aput-object v2, v0, v1

    const/4 v1, 0x2

    iget-object v2, p0, Lg3/b;->b:Lg3/a;

    aput-object v2, v0, v1

    const/4 v1, 0x3

    iget-object v2, p0, Lg3/b;->d:Lg3/a;

    aput-object v2, v0, v1

    invoke-static {v0}, Ljava/util/Objects;->hash([Ljava/lang/Object;)I

    move-result v0

    return v0
.end method
