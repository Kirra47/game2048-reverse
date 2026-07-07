.class public final Ld4/a;
.super Ljava/lang/Object;
.source ""


# instance fields
.field public a:J

.field public final b:Lj4/g;


# direct methods
.method public constructor <init>(Lj4/g;)V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Ld4/a;->b:Lj4/g;

    const/high16 p1, 0x40000

    int-to-long v0, p1

    iput-wide v0, p0, Ld4/a;->a:J

    return-void
.end method


# virtual methods
.method public final a()Lx3/r;
    .locals 8

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    const/16 v1, 0x14

    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 2
    :goto_0
    invoke-virtual {p0}, Ld4/a;->b()Ljava/lang/String;

    move-result-object v1

    invoke-interface {v1}, Ljava/lang/CharSequence;->length()I

    move-result v2

    const/4 v3, 0x1

    const/4 v4, 0x0

    if-nez v2, :cond_0

    const/4 v2, 0x1

    goto :goto_1

    :cond_0
    const/4 v2, 0x0

    :goto_1
    if-eqz v2, :cond_1

    .line 3
    new-instance v1, Lx3/r;

    new-array v2, v4, [Ljava/lang/String;

    invoke-interface {v0, v2}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object v0

    const-string v2, "null cannot be cast to non-null type kotlin.Array<T>"

    invoke-static {v0, v2}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    check-cast v0, [Ljava/lang/String;

    const/4 v2, 0x0

    invoke-direct {v1, v0, v2}, Lx3/r;-><init>([Ljava/lang/String;Lv2/e;)V

    return-object v1

    :cond_1
    const/16 v2, 0x3a

    const/4 v5, 0x4

    .line 4
    invoke-static {v1, v2, v3, v4, v5}, Lw3/j;->C0(Ljava/lang/CharSequence;CIZI)I

    move-result v5

    const-string v6, "(this as java.lang.String).substring(startIndex)"

    const/4 v7, -0x1

    if-eq v5, v7, :cond_2

    invoke-virtual {v1, v4, v5}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v2

    const-string v3, "(this as java.lang.Strin\u2026ing(startIndex, endIndex)"

    invoke-static {v2, v3}, Ls/d;->y(Ljava/lang/Object;Ljava/lang/String;)V

    add-int/lit8 v5, v5, 0x1

    invoke-virtual {v1, v5}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v1

    invoke-static {v1, v6}, Ls/d;->y(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    invoke-interface {v0, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    :goto_2
    invoke-static {v1}, Lw3/j;->K0(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_0

    .line 6
    :cond_2
    invoke-virtual {v1, v4}, Ljava/lang/String;->charAt(I)C

    move-result v4

    const-string v5, ""

    if-ne v4, v2, :cond_3

    invoke-virtual {v1, v3}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v1

    invoke-static {v1, v6}, Ls/d;->y(Ljava/lang/Object;Ljava/lang/String;)V

    .line 7
    :cond_3
    invoke-interface {v0, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_2
.end method

.method public final b()Ljava/lang/String;
    .locals 5

    iget-object v0, p0, Ld4/a;->b:Lj4/g;

    iget-wide v1, p0, Ld4/a;->a:J

    invoke-interface {v0, v1, v2}, Lj4/g;->h(J)Ljava/lang/String;

    move-result-object v0

    iget-wide v1, p0, Ld4/a;->a:J

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v3

    int-to-long v3, v3

    sub-long/2addr v1, v3

    iput-wide v1, p0, Ld4/a;->a:J

    return-object v0
.end method
