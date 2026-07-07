.class public Ld1/k$a;
.super Ljava/lang/Object;
.source ""


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ld1/k;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "a"
.end annotation


# instance fields
.field public final a:Ld1/h$d;

.field public final b:Lf0/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lf0/c<",
            "Ld1/h<",
            "*>;>;"
        }
    .end annotation
.end field

.field public c:I


# direct methods
.method public constructor <init>(Ld1/h$d;)V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ld1/k$a$a;

    invoke-direct {v0, p0}, Ld1/k$a$a;-><init>(Ld1/k$a;)V

    const/16 v1, 0x96

    invoke-static {v1, v0}, Ly1/a;->a(ILy1/a$b;)Lf0/c;

    move-result-object v0

    iput-object v0, p0, Ld1/k$a;->b:Lf0/c;

    iput-object p1, p0, Ld1/k$a;->a:Ld1/h$d;

    return-void
.end method
