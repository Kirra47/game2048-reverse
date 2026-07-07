.class public final Lcom/zackratos/ultimatebarx/ultimatebarx/UltimateBarXInitializer;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lr0/b;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lr0/b<",
        "Lm3/g;",
        ">;"
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/Class<",
            "+",
            "Lr0/b<",
            "*>;>;>;"
        }
    .end annotation

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    return-object v0
.end method

.method public b(Landroid/content/Context;)Ljava/lang/Object;
    .locals 1

    const-string v0, "context"

    .line 1
    invoke-static {p1, v0}, Ls/d;->A(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    sget-object v0, Lf3/b$a;->b:Lf3/b$a;

    .line 3
    sget-object v0, Lf3/b$a;->a:Lf3/b;

    .line 4
    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 5
    iput-object p1, v0, Lf3/b;->b:Landroid/content/Context;

    .line 6
    sget-object p1, Lm3/g;->a:Lm3/g;

    return-object p1
.end method
