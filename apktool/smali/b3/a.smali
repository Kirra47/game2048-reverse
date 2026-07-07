.class public Lb3/a;
.super Lb3/e;
.source ""


# instance fields
.field public final c:[I

.field public final d:I

.field public final e:J

.field public final f:J

.field public g:J


# direct methods
.method public constructor <init>(IIIJJ[I)V
    .locals 0

    invoke-direct {p0, p1, p2}, Lb3/e;-><init>(II)V

    iput p3, p0, Lb3/a;->d:I

    iput-wide p4, p0, Lb3/a;->e:J

    iput-wide p6, p0, Lb3/a;->f:J

    iput-object p8, p0, Lb3/a;->c:[I

    return-void
.end method


# virtual methods
.method public a()D
    .locals 4

    iget-wide v0, p0, Lb3/a;->g:J

    iget-wide v2, p0, Lb3/a;->f:J

    sub-long/2addr v0, v2

    long-to-double v0, v0

    const-wide/high16 v2, 0x3ff0000000000000L    # 1.0

    mul-double v0, v0, v2

    iget-wide v2, p0, Lb3/a;->e:J

    long-to-double v2, v2

    div-double/2addr v0, v2

    const-wide/16 v2, 0x0

    invoke-static {v2, v3, v0, v1}, Ljava/lang/Math;->max(DD)D

    move-result-wide v0

    return-wide v0
.end method
