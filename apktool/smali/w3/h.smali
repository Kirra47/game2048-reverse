.class public final Lw3/h;
.super Ls3/c;
.source ""

# interfaces
.implements Lr3/c;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ls3/c;",
        "Lr3/c<",
        "Ljava/lang/CharSequence;",
        "Ljava/lang/Integer;",
        "Lm3/c<",
        "+",
        "Ljava/lang/Integer;",
        "+",
        "Ljava/lang/Integer;",
        ">;>;"
    }
.end annotation


# instance fields
.field public final synthetic g:[C

.field public final synthetic h:Z


# direct methods
.method public constructor <init>([CZ)V
    .locals 0

    iput-object p1, p0, Lw3/h;->g:[C

    iput-boolean p2, p0, Lw3/h;->h:Z

    const/4 p1, 0x2

    invoke-direct {p0, p1}, Ls3/c;-><init>(I)V

    return-void
.end method


# virtual methods
.method public i(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    check-cast p1, Ljava/lang/CharSequence;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    move-result p2

    const-string v0, "$receiver"

    .line 1
    invoke-static {p1, v0}, Ls/d;->z(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lw3/h;->g:[C

    iget-boolean v1, p0, Lw3/h;->h:Z

    invoke-static {p1, v0, p2, v1}, Lw3/j;->E0(Ljava/lang/CharSequence;[CIZ)I

    move-result p1

    if-gez p1, :cond_0

    const/4 p1, 0x0

    goto :goto_0

    :cond_0
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    const/4 p2, 0x1

    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p2

    .line 2
    new-instance v0, Lm3/c;

    invoke-direct {v0, p1, p2}, Lm3/c;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    move-object p1, v0

    :goto_0
    return-object p1
.end method
