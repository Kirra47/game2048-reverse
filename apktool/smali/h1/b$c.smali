.class public Lh1/b$c;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lb1/c;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lh1/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "c"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<Data:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Lb1/c<",
        "TData;>;"
    }
.end annotation


# instance fields
.field public final f:[B

.field public final g:Lh1/b$b;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lh1/b$b<",
            "TData;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>([BLh1/b$b;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([B",
            "Lh1/b$b<",
            "TData;>;)V"
        }
    .end annotation

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lh1/b$c;->f:[B

    iput-object p2, p0, Lh1/b$c;->g:Lh1/b$b;

    return-void
.end method


# virtual methods
.method public a()Ljava/lang/Class;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/lang/Class<",
            "TData;>;"
        }
    .end annotation

    iget-object v0, p0, Lh1/b$c;->g:Lh1/b$b;

    invoke-interface {v0}, Lh1/b$b;->a()Ljava/lang/Class;

    move-result-object v0

    return-object v0
.end method

.method public b()V
    .locals 0

    return-void
.end method

.method public c(Lx0/f;Lb1/c$a;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lx0/f;",
            "Lb1/c$a<",
            "-TData;>;)V"
        }
    .end annotation

    iget-object p1, p0, Lh1/b$c;->g:Lh1/b$b;

    iget-object v0, p0, Lh1/b$c;->f:[B

    invoke-interface {p1, v0}, Lh1/b$b;->b([B)Ljava/lang/Object;

    move-result-object p1

    invoke-interface {p2, p1}, Lb1/c$a;->f(Ljava/lang/Object;)V

    return-void
.end method

.method public cancel()V
    .locals 0

    return-void
.end method

.method public d()La1/a;
    .locals 1

    sget-object v0, La1/a;->f:La1/a;

    return-object v0
.end method
