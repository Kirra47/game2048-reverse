.class public final Lb3/y;
.super Ljava/lang/Object;
.source "HistorySnapshot.java"


# instance fields
.field public final a:[[Lb3/q;

.field public final b:J

.field public final c:I

.field public final d:I

.field public final e:I

.field public final f:I


# direct methods
.method public constructor <init>([[Lb3/q;JIIII)V
    .locals 8

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-wide p2, p0, Lb3/y;->b:J

    iput p4, p0, Lb3/y;->c:I

    iput p5, p0, Lb3/y;->d:I

    iput p6, p0, Lb3/y;->e:I

    iput p7, p0, Lb3/y;->f:I

    array-length v0, p1

    new-array v1, v0, [[Lb3/q;

    iput-object v1, p0, Lb3/y;->a:[[Lb3/q;

    const/4 v2, 0x0

    :goto_0
    if-ge v2, v0, :cond_2

    aget-object v3, p1, v2

    array-length v4, v3

    new-array v5, v4, [Lb3/q;

    aput-object v5, v1, v2

    const/4 v6, 0x0

    :goto_1
    if-ge v6, v4, :cond_1

    aget-object v7, v3, v6

    if-eqz v7, :cond_0

    new-instance p2, Lb3/q;

    iget p3, v7, Lb3/q;->c:I

    invoke-direct {p2, v2, v6, p3}, Lb3/q;-><init>(III)V

    iget-boolean p3, v7, Lb3/q;->e:Z

    iput-boolean p3, p2, Lb3/q;->e:Z

    aput-object p2, v5, v6

    :cond_0
    add-int/lit8 v6, v6, 0x1

    goto :goto_1

    :cond_1
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_2
    return-void
.end method
