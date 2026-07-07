.class public Ld1/k$a$a;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ly1/a$b;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ld1/k$a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ly1/a$b<",
        "Ld1/h<",
        "*>;>;"
    }
.end annotation


# instance fields
.field public final synthetic a:Ld1/k$a;


# direct methods
.method public constructor <init>(Ld1/k$a;)V
    .locals 0

    iput-object p1, p0, Ld1/k$a$a;->a:Ld1/k$a;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a()Ljava/lang/Object;
    .locals 3

    .line 1
    new-instance v0, Ld1/h;

    iget-object v1, p0, Ld1/k$a$a;->a:Ld1/k$a;

    iget-object v2, v1, Ld1/k$a;->a:Ld1/h$d;

    iget-object v1, v1, Ld1/k$a;->b:Lf0/c;

    invoke-direct {v0, v2, v1}, Ld1/h;-><init>(Ld1/h$d;Lf0/c;)V

    return-object v0
.end method
