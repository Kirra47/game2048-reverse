.class public Lx3/x$a;
.super Ljava/lang/Object;
.source ""


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lx3/x;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "a"
.end annotation


# instance fields
.field public a:Lx3/s;

.field public b:Ljava/lang/String;

.field public c:Lx3/r$a;

.field public d:Landroidx/activity/result/d;

.field public e:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/Class<",
            "*>;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ljava/util/LinkedHashMap;

    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    iput-object v0, p0, Lx3/x$a;->e:Ljava/util/Map;

    const-string v0, "GET"

    iput-object v0, p0, Lx3/x$a;->b:Ljava/lang/String;

    new-instance v0, Lx3/r$a;

    invoke-direct {v0}, Lx3/r$a;-><init>()V

    iput-object v0, p0, Lx3/x$a;->c:Lx3/r$a;

    return-void
.end method

.method public constructor <init>(Lx3/x;)V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ljava/util/LinkedHashMap;

    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    iput-object v0, p0, Lx3/x$a;->e:Ljava/util/Map;

    .line 1
    iget-object v0, p1, Lx3/x;->b:Lx3/s;

    .line 2
    iput-object v0, p0, Lx3/x$a;->a:Lx3/s;

    .line 3
    iget-object v0, p1, Lx3/x;->c:Ljava/lang/String;

    .line 4
    iput-object v0, p0, Lx3/x$a;->b:Ljava/lang/String;

    .line 5
    iget-object v0, p1, Lx3/x;->e:Landroidx/activity/result/d;

    .line 6
    iput-object v0, p0, Lx3/x$a;->d:Landroidx/activity/result/d;

    .line 7
    iget-object v0, p1, Lx3/x;->f:Ljava/util/Map;

    .line 8
    invoke-interface {v0}, Ljava/util/Map;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_0

    new-instance v0, Ljava/util/LinkedHashMap;

    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    goto :goto_0

    .line 9
    :cond_0
    iget-object v0, p1, Lx3/x;->f:Ljava/util/Map;

    const-string v1, "$this$toMutableMap"

    .line 10
    invoke-static {v0, v1}, Ls/d;->z(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v1, Ljava/util/LinkedHashMap;

    invoke-direct {v1, v0}, Ljava/util/LinkedHashMap;-><init>(Ljava/util/Map;)V

    move-object v0, v1

    .line 11
    :goto_0
    iput-object v0, p0, Lx3/x$a;->e:Ljava/util/Map;

    .line 12
    iget-object p1, p1, Lx3/x;->d:Lx3/r;

    .line 13
    invoke-virtual {p1}, Lx3/r;->c()Lx3/r$a;

    move-result-object p1

    iput-object p1, p0, Lx3/x$a;->c:Lx3/r$a;

    return-void
.end method


# virtual methods
.method public a()Lx3/x;
    .locals 7

    iget-object v1, p0, Lx3/x$a;->a:Lx3/s;

    if-eqz v1, :cond_1

    iget-object v2, p0, Lx3/x$a;->b:Ljava/lang/String;

    iget-object v0, p0, Lx3/x$a;->c:Lx3/r$a;

    invoke-virtual {v0}, Lx3/r$a;->b()Lx3/r;

    move-result-object v3

    iget-object v4, p0, Lx3/x$a;->d:Landroidx/activity/result/d;

    iget-object v0, p0, Lx3/x$a;->e:Ljava/util/Map;

    sget-object v5, Ly3/c;->a:[B

    const-string v5, "$this$toImmutableMap"

    .line 1
    invoke-static {v0, v5}, Ls/d;->z(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {v0}, Ljava/util/Map;->isEmpty()Z

    move-result v5

    if-eqz v5, :cond_0

    sget-object v0, Ln3/k;->f:Ln3/k;

    goto :goto_0

    :cond_0
    new-instance v5, Ljava/util/LinkedHashMap;

    invoke-direct {v5, v0}, Ljava/util/LinkedHashMap;-><init>(Ljava/util/Map;)V

    invoke-static {v5}, Ljava/util/Collections;->unmodifiableMap(Ljava/util/Map;)Ljava/util/Map;

    move-result-object v0

    const-string v5, "Collections.unmodifiableMap(LinkedHashMap(this))"

    invoke-static {v0, v5}, Ls/d;->y(Ljava/lang/Object;Ljava/lang/String;)V

    :goto_0
    move-object v5, v0

    .line 2
    new-instance v6, Lx3/x;

    move-object v0, v6

    invoke-direct/range {v0 .. v5}, Lx3/x;-><init>(Lx3/s;Ljava/lang/String;Lx3/r;Landroidx/activity/result/d;Ljava/util/Map;)V

    return-object v6

    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "url == null"

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public b(Ljava/lang/String;Ljava/lang/String;)Lx3/x$a;
    .locals 2

    const-string v0, "value"

    invoke-static {p2, v0}, Ls/d;->z(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lx3/x$a;->c:Lx3/r$a;

    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1
    sget-object v1, Lx3/r;->g:Lx3/r$b;

    .line 2
    invoke-virtual {v1, p1}, Lx3/r$b;->a(Ljava/lang/String;)V

    .line 3
    invoke-virtual {v1, p2, p1}, Lx3/r$b;->b(Ljava/lang/String;Ljava/lang/String;)V

    .line 4
    invoke-virtual {v0, p1}, Lx3/r$a;->c(Ljava/lang/String;)Lx3/r$a;

    invoke-virtual {v0, p1, p2}, Lx3/r$a;->a(Ljava/lang/String;Ljava/lang/String;)Lx3/r$a;

    return-object p0
.end method

.method public c(Ljava/lang/String;Landroidx/activity/result/d;)Lx3/x$a;
    .locals 3

    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v0

    const/4 v1, 0x0

    if-lez v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    if-eqz v0, :cond_6

    const-string v0, "method "

    if-nez p2, :cond_4

    const-string v2, "POST"

    .line 1
    invoke-static {p1, v2}, Ls/d;->q(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_1

    const-string v2, "PUT"

    invoke-static {p1, v2}, Ls/d;->q(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_1

    const-string v2, "PATCH"

    invoke-static {p1, v2}, Ls/d;->q(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_1

    const-string v2, "PROPPATCH"

    invoke-static {p1, v2}, Ls/d;->q(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_1

    const-string v2, "REPORT"

    invoke-static {p1, v2}, Ls/d;->q(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_2

    :cond_1
    const/4 v1, 0x1

    :cond_2
    xor-int/lit8 v1, v1, 0x1

    if-eqz v1, :cond_3

    goto :goto_1

    :cond_3
    const-string p2, " must have a request body."

    .line 2
    invoke-static {v0, p1, p2}, Landroidx/activity/result/a;->j(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    new-instance p2, Ljava/lang/IllegalArgumentException;

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p2

    :cond_4
    invoke-static {p1}, Ls/d;->X(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_5

    :goto_1
    iput-object p1, p0, Lx3/x$a;->b:Ljava/lang/String;

    iput-object p2, p0, Lx3/x$a;->d:Landroidx/activity/result/d;

    return-object p0

    :cond_5
    const-string p2, " must not have a request body."

    invoke-static {v0, p1, p2}, Landroidx/activity/result/a;->j(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    new-instance p2, Ljava/lang/IllegalArgumentException;

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p2

    :cond_6
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "method.isEmpty() == true"

    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public d(Lx3/s;)Lx3/x$a;
    .locals 1

    const-string v0, "url"

    invoke-static {p1, v0}, Ls/d;->z(Ljava/lang/Object;Ljava/lang/String;)V

    iput-object p1, p0, Lx3/x$a;->a:Lx3/s;

    return-object p0
.end method
