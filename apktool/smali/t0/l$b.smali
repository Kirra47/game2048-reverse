.class public Lt0/l$b;
.super Lt0/j;
.source ""


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lt0/l;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "b"
.end annotation


# instance fields
.field public a:Lt0/l;


# direct methods
.method public constructor <init>(Lt0/l;)V
    .locals 0

    invoke-direct {p0}, Lt0/j;-><init>()V

    iput-object p1, p0, Lt0/l$b;->a:Lt0/l;

    return-void
.end method


# virtual methods
.method public b(Lt0/g;)V
    .locals 2

    iget-object v0, p0, Lt0/l$b;->a:Lt0/l;

    iget v1, v0, Lt0/l;->E:I

    add-int/lit8 v1, v1, -0x1

    iput v1, v0, Lt0/l;->E:I

    if-nez v1, :cond_0

    const/4 v1, 0x0

    iput-boolean v1, v0, Lt0/l;->F:Z

    invoke-virtual {v0}, Lt0/g;->m()V

    :cond_0
    invoke-virtual {p1, p0}, Lt0/g;->v(Lt0/g$d;)Lt0/g;

    return-void
.end method

.method public e(Lt0/g;)V
    .locals 1

    iget-object p1, p0, Lt0/l$b;->a:Lt0/l;

    iget-boolean v0, p1, Lt0/l;->F:Z

    if-nez v0, :cond_0

    invoke-virtual {p1}, Lt0/g;->F()V

    iget-object p1, p0, Lt0/l$b;->a:Lt0/l;

    const/4 v0, 0x1

    iput-boolean v0, p1, Lt0/l;->F:Z

    :cond_0
    return-void
.end method
