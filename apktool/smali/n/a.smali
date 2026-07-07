.class public Ln/a;
.super Ln/g;
.source ""

# interfaces
.implements Ljava/util/Map;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<K:",
        "Ljava/lang/Object;",
        "V:",
        "Ljava/lang/Object;",
        ">",
        "Ln/g<",
        "TK;TV;>;",
        "Ljava/util/Map<",
        "TK;TV;>;"
    }
.end annotation


# instance fields
.field public m:Ln/f;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ln/f<",
            "TK;TV;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ln/g;-><init>()V

    return-void
.end method

.method public constructor <init>(I)V
    .locals 0

    invoke-direct {p0, p1}, Ln/g;-><init>(I)V

    return-void
.end method

.method public constructor <init>(Ln/g;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ln/g;-><init>()V

    if-eqz p1, :cond_0

    invoke-virtual {p0, p1}, Ln/g;->i(Ln/g;)V

    :cond_0
    return-void
.end method


# virtual methods
.method public entrySet()Ljava/util/Set;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Set<",
            "Ljava/util/Map$Entry<",
            "TK;TV;>;>;"
        }
    .end annotation

    invoke-virtual {p0}, Ln/a;->m()Ln/f;

    move-result-object v0

    .line 1
    iget-object v1, v0, Ln/f;->a:Ln/f$b;

    if-nez v1, :cond_0

    new-instance v1, Ln/f$b;

    invoke-direct {v1, v0}, Ln/f$b;-><init>(Ln/f;)V

    iput-object v1, v0, Ln/f;->a:Ln/f$b;

    :cond_0
    iget-object v0, v0, Ln/f;->a:Ln/f$b;

    return-object v0
.end method

.method public keySet()Ljava/util/Set;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Set<",
            "TK;>;"
        }
    .end annotation

    invoke-virtual {p0}, Ln/a;->m()Ln/f;

    move-result-object v0

    .line 1
    iget-object v1, v0, Ln/f;->b:Ln/f$c;

    if-nez v1, :cond_0

    new-instance v1, Ln/f$c;

    invoke-direct {v1, v0}, Ln/f$c;-><init>(Ln/f;)V

    iput-object v1, v0, Ln/f;->b:Ln/f$c;

    :cond_0
    iget-object v0, v0, Ln/f;->b:Ln/f$c;

    return-object v0
.end method

.method public final m()Ln/f;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ln/f<",
            "TK;TV;>;"
        }
    .end annotation

    iget-object v0, p0, Ln/a;->m:Ln/f;

    if-nez v0, :cond_0

    new-instance v0, Ln/a$a;

    invoke-direct {v0, p0}, Ln/a$a;-><init>(Ln/a;)V

    iput-object v0, p0, Ln/a;->m:Ln/f;

    :cond_0
    iget-object v0, p0, Ln/a;->m:Ln/f;

    return-object v0
.end method

.method public putAll(Ljava/util/Map;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "+TK;+TV;>;)V"
        }
    .end annotation

    iget v0, p0, Ln/g;->h:I

    invoke-interface {p1}, Ljava/util/Map;->size()I

    move-result v1

    add-int/2addr v1, v0

    invoke-virtual {p0, v1}, Ln/g;->b(I)V

    invoke-interface {p1}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object p1

    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/Map$Entry;

    invoke-interface {v0}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v1

    invoke-interface {v0}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v0

    invoke-virtual {p0, v1, v0}, Ln/g;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_0

    :cond_0
    return-void
.end method

.method public values()Ljava/util/Collection;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Collection<",
            "TV;>;"
        }
    .end annotation

    invoke-virtual {p0}, Ln/a;->m()Ln/f;

    move-result-object v0

    .line 1
    iget-object v1, v0, Ln/f;->c:Ln/f$e;

    if-nez v1, :cond_0

    new-instance v1, Ln/f$e;

    invoke-direct {v1, v0}, Ln/f$e;-><init>(Ln/f;)V

    iput-object v1, v0, Ln/f;->c:Ln/f$e;

    :cond_0
    iget-object v0, v0, Ln/f;->c:Ln/f$e;

    return-object v0
.end method
