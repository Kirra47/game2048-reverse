.class public Lb3/q;
.super Lb3/e;
.source ""


# instance fields
.field public final c:I

.field public d:[Lb3/q;

.field public e:Z


# direct methods
.method public constructor <init>(III)V
    .locals 0

    invoke-direct {p0, p1, p2}, Lb3/e;-><init>(II)V

    const/4 p1, 0x0

    iput-object p1, p0, Lb3/q;->d:[Lb3/q;

    const/4 p1, 0x0

    iput-boolean p1, p0, Lb3/q;->e:Z

    iput p3, p0, Lb3/q;->c:I

    return-void
.end method

.method public constructor <init>(Lb3/e;I)V
    .locals 1

    .line 1
    iget v0, p1, Lb3/e;->a:I

    .line 2
    iget p1, p1, Lb3/e;->b:I

    .line 3
    invoke-direct {p0, v0, p1}, Lb3/e;-><init>(II)V

    const/4 p1, 0x0

    iput-object p1, p0, Lb3/q;->d:[Lb3/q;

    const/4 p1, 0x0

    iput-boolean p1, p0, Lb3/q;->e:Z

    iput p2, p0, Lb3/q;->c:I

    return-void
.end method
