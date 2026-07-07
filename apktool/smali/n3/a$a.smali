.class public final Ln3/a$a;
.super Ls3/c;
.source ""

# interfaces
.implements Lr3/b;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ln3/a;->toString()Ljava/lang/String;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ls3/c;",
        "Lr3/b<",
        "TE;",
        "Ljava/lang/CharSequence;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic g:Ln3/a;


# direct methods
.method public constructor <init>(Ln3/a;)V
    .locals 0

    iput-object p1, p0, Ln3/a$a;->g:Ln3/a;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, Ls3/c;-><init>(I)V

    return-void
.end method


# virtual methods
.method public m(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Ln3/a$a;->g:Ln3/a;

    if-ne p1, v0, :cond_0

    const-string p1, "(this Collection)"

    goto :goto_0

    :cond_0
    invoke-static {p1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    :goto_0
    return-object p1
.end method
