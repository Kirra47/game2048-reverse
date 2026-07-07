.class public final Lx3/s$b;
.super Ljava/lang/Object;
.source ""


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lx3/s;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation


# direct methods
.method public constructor <init>(Lv2/e;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static a(Lx3/s$b;Ljava/lang/String;IILjava/lang/String;ZZZZLjava/nio/charset/Charset;I)Ljava/lang/String;
    .locals 17

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-object/from16 v2, p4

    and-int/lit8 v3, p10, 0x1

    const/4 v4, 0x0

    if-eqz v3, :cond_0

    const/4 v3, 0x0

    goto :goto_0

    :cond_0
    move/from16 v3, p2

    :goto_0
    and-int/lit8 v5, p10, 0x2

    if-eqz v5, :cond_1

    invoke-virtual/range {p1 .. p1}, Ljava/lang/String;->length()I

    move-result v5

    goto :goto_1

    :cond_1
    move/from16 v5, p3

    :goto_1
    and-int/lit8 v6, p10, 0x8

    if-eqz v6, :cond_2

    const/4 v6, 0x0

    goto :goto_2

    :cond_2
    move/from16 v6, p5

    :goto_2
    and-int/lit8 v7, p10, 0x10

    if-eqz v7, :cond_3

    const/4 v7, 0x0

    goto :goto_3

    :cond_3
    move/from16 v7, p6

    :goto_3
    and-int/lit8 v8, p10, 0x20

    if-eqz v8, :cond_4

    const/4 v8, 0x0

    goto :goto_4

    :cond_4
    move/from16 v8, p7

    :goto_4
    and-int/lit8 v9, p10, 0x40

    if-eqz v9, :cond_5

    const/4 v9, 0x0

    goto :goto_5

    :cond_5
    move/from16 v9, p8

    :goto_5
    const-string v10, "$this$canonicalize"

    .line 1
    invoke-static {v1, v10}, Ls/d;->z(Ljava/lang/Object;Ljava/lang/String;)V

    move v10, v3

    :goto_6
    if-ge v10, v5, :cond_13

    invoke-virtual {v1, v10}, Ljava/lang/String;->codePointAt(I)I

    move-result v11

    const/16 v12, 0x80

    const/16 v13, 0x7f

    const/16 v14, 0x20

    const/4 v15, 0x2

    if-lt v11, v14, :cond_9

    if-eq v11, v13, :cond_9

    if-lt v11, v12, :cond_6

    if-eqz v9, :cond_9

    :cond_6
    int-to-char v12, v11

    invoke-static {v2, v12, v4, v15}, Lw3/j;->w0(Ljava/lang/CharSequence;CZI)Z

    move-result v12

    if-nez v12, :cond_9

    const/16 v12, 0x25

    if-ne v11, v12, :cond_7

    if-eqz v6, :cond_9

    if-eqz v7, :cond_7

    invoke-virtual {v0, v1, v10, v5}, Lx3/s$b;->c(Ljava/lang/String;II)Z

    move-result v12

    if-eqz v12, :cond_9

    :cond_7
    const/16 v12, 0x2b

    if-ne v11, v12, :cond_8

    if-eqz v8, :cond_8

    goto :goto_7

    :cond_8
    invoke-static {v11}, Ljava/lang/Character;->charCount(I)I

    move-result v11

    add-int/2addr v10, v11

    goto :goto_6

    :cond_9
    :goto_7
    new-instance v4, Lj4/e;

    invoke-direct {v4}, Lj4/e;-><init>()V

    invoke-virtual {v4, v1, v3, v10}, Lj4/e;->R(Ljava/lang/String;II)Lj4/e;

    const/4 v3, 0x0

    :goto_8
    if-ge v10, v5, :cond_12

    .line 2
    invoke-virtual {v1, v10}, Ljava/lang/String;->codePointAt(I)I

    move-result v11

    if-eqz v6, :cond_a

    const/16 v12, 0x9

    if-eq v11, v12, :cond_11

    const/16 v12, 0xa

    if-eq v11, v12, :cond_11

    const/16 v12, 0xc

    if-eq v11, v12, :cond_11

    const/16 v12, 0xd

    if-eq v11, v12, :cond_11

    :cond_a
    const/16 v12, 0x2b

    if-ne v11, v12, :cond_c

    if-eqz v8, :cond_c

    if-eqz v6, :cond_b

    const-string v12, "+"

    goto :goto_9

    :cond_b
    const-string v12, "%2B"

    :goto_9
    invoke-virtual {v4, v12}, Lj4/e;->Q(Ljava/lang/String;)Lj4/e;

    goto :goto_c

    :cond_c
    if-lt v11, v14, :cond_f

    if-eq v11, v13, :cond_f

    const/16 v12, 0x80

    if-lt v11, v12, :cond_d

    if-eqz v9, :cond_f

    :cond_d
    int-to-char v12, v11

    const/4 v14, 0x0

    invoke-static {v2, v12, v14, v15}, Lw3/j;->w0(Ljava/lang/CharSequence;CZI)Z

    move-result v12

    if-nez v12, :cond_f

    const/16 v12, 0x25

    if-ne v11, v12, :cond_e

    if-eqz v6, :cond_f

    if-eqz v7, :cond_e

    invoke-virtual {v0, v1, v10, v5}, Lx3/s$b;->c(Ljava/lang/String;II)Z

    move-result v12

    if-nez v12, :cond_e

    goto :goto_a

    :cond_e
    invoke-virtual {v4, v11}, Lj4/e;->S(I)Lj4/e;

    goto :goto_c

    :cond_f
    :goto_a
    if-nez v3, :cond_10

    new-instance v3, Lj4/e;

    invoke-direct {v3}, Lj4/e;-><init>()V

    :cond_10
    invoke-virtual {v3, v11}, Lj4/e;->S(I)Lj4/e;

    :goto_b
    invoke-virtual {v3}, Lj4/e;->r()Z

    move-result v12

    if-nez v12, :cond_11

    invoke-virtual {v3}, Lj4/e;->x()B

    move-result v12

    and-int/lit16 v12, v12, 0xff

    const/16 v14, 0x25

    invoke-virtual {v4, v14}, Lj4/e;->M(I)Lj4/e;

    sget-object v14, Lx3/s;->j:[C

    shr-int/lit8 v16, v12, 0x4

    and-int/lit8 v16, v16, 0xf

    aget-char v13, v14, v16

    invoke-virtual {v4, v13}, Lj4/e;->M(I)Lj4/e;

    and-int/lit8 v12, v12, 0xf

    aget-char v12, v14, v12

    invoke-virtual {v4, v12}, Lj4/e;->M(I)Lj4/e;

    const/16 v13, 0x7f

    goto :goto_b

    :cond_11
    :goto_c
    invoke-static {v11}, Ljava/lang/Character;->charCount(I)I

    move-result v11

    add-int/2addr v10, v11

    const/16 v14, 0x20

    const/16 v13, 0x7f

    goto/16 :goto_8

    .line 3
    :cond_12
    invoke-virtual {v4}, Lj4/e;->E()Ljava/lang/String;

    move-result-object v0

    goto :goto_d

    :cond_13
    invoke-virtual {v1, v3, v5}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v0

    const-string v1, "(this as java.lang.Strin\u2026ing(startIndex, endIndex)"

    invoke-static {v0, v1}, Ls/d;->y(Ljava/lang/Object;Ljava/lang/String;)V

    :goto_d
    return-object v0
.end method

.method public static d(Lx3/s$b;Ljava/lang/String;IIZI)Ljava/lang/String;
    .locals 6

    and-int/lit8 p0, p5, 0x1

    const/4 v0, 0x0

    if-eqz p0, :cond_0

    const/4 p2, 0x0

    :cond_0
    and-int/lit8 p0, p5, 0x2

    if-eqz p0, :cond_1

    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result p3

    :cond_1
    and-int/lit8 p0, p5, 0x4

    if-eqz p0, :cond_2

    const/4 p4, 0x0

    :cond_2
    const-string p0, "$this$percentDecode"

    .line 1
    invoke-static {p1, p0}, Ls/d;->z(Ljava/lang/Object;Ljava/lang/String;)V

    move p0, p2

    :goto_0
    if-ge p0, p3, :cond_8

    invoke-virtual {p1, p0}, Ljava/lang/String;->charAt(I)C

    move-result p5

    const/16 v0, 0x2b

    const/16 v1, 0x25

    if-eq p5, v1, :cond_4

    if-ne p5, v0, :cond_3

    if-eqz p4, :cond_3

    goto :goto_1

    :cond_3
    add-int/lit8 p0, p0, 0x1

    goto :goto_0

    :cond_4
    :goto_1
    new-instance p5, Lj4/e;

    invoke-direct {p5}, Lj4/e;-><init>()V

    invoke-virtual {p5, p1, p2, p0}, Lj4/e;->R(Ljava/lang/String;II)Lj4/e;

    :goto_2
    if-ge p0, p3, :cond_7

    .line 2
    invoke-virtual {p1, p0}, Ljava/lang/String;->codePointAt(I)I

    move-result p2

    if-ne p2, v1, :cond_5

    add-int/lit8 v2, p0, 0x2

    if-ge v2, p3, :cond_5

    add-int/lit8 v3, p0, 0x1

    invoke-virtual {p1, v3}, Ljava/lang/String;->charAt(I)C

    move-result v3

    invoke-static {v3}, Ly3/c;->q(C)I

    move-result v3

    invoke-virtual {p1, v2}, Ljava/lang/String;->charAt(I)C

    move-result v4

    invoke-static {v4}, Ly3/c;->q(C)I

    move-result v4

    const/4 v5, -0x1

    if-eq v3, v5, :cond_6

    if-eq v4, v5, :cond_6

    shl-int/lit8 p0, v3, 0x4

    add-int/2addr p0, v4

    invoke-virtual {p5, p0}, Lj4/e;->M(I)Lj4/e;

    invoke-static {p2}, Ljava/lang/Character;->charCount(I)I

    move-result p0

    add-int/2addr p0, v2

    goto :goto_2

    :cond_5
    if-ne p2, v0, :cond_6

    if-eqz p4, :cond_6

    const/16 p2, 0x20

    invoke-virtual {p5, p2}, Lj4/e;->M(I)Lj4/e;

    add-int/lit8 p0, p0, 0x1

    goto :goto_2

    :cond_6
    invoke-virtual {p5, p2}, Lj4/e;->S(I)Lj4/e;

    invoke-static {p2}, Ljava/lang/Character;->charCount(I)I

    move-result p2

    add-int/2addr p0, p2

    goto :goto_2

    .line 3
    :cond_7
    invoke-virtual {p5}, Lj4/e;->E()Ljava/lang/String;

    move-result-object p0

    goto :goto_3

    :cond_8
    invoke-virtual {p1, p2, p3}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object p0

    const-string p1, "(this as java.lang.Strin\u2026ing(startIndex, endIndex)"

    invoke-static {p0, p1}, Ls/d;->y(Ljava/lang/Object;Ljava/lang/String;)V

    :goto_3
    return-object p0
.end method


# virtual methods
.method public final b(Ljava/lang/String;)I
    .locals 2

    const-string v0, "scheme"

    invoke-static {p1, v0}, Ls/d;->z(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p1}, Ljava/lang/String;->hashCode()I

    move-result v0

    const v1, 0x310888    # 4.503E-39f

    if-eq v0, v1, :cond_1

    const v1, 0x5f008eb

    if-eq v0, v1, :cond_0

    goto :goto_0

    :cond_0
    const-string v0, "https"

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_2

    const/16 p1, 0x1bb

    goto :goto_1

    :cond_1
    const-string v0, "http"

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_2

    const/16 p1, 0x50

    goto :goto_1

    :cond_2
    :goto_0
    const/4 p1, -0x1

    :goto_1
    return p1
.end method

.method public final c(Ljava/lang/String;II)Z
    .locals 3

    add-int/lit8 v0, p2, 0x2

    const/4 v1, 0x1

    if-ge v0, p3, :cond_0

    invoke-virtual {p1, p2}, Ljava/lang/String;->charAt(I)C

    move-result p3

    const/16 v2, 0x25

    if-ne p3, v2, :cond_0

    add-int/2addr p2, v1

    invoke-virtual {p1, p2}, Ljava/lang/String;->charAt(I)C

    move-result p2

    invoke-static {p2}, Ly3/c;->q(C)I

    move-result p2

    const/4 p3, -0x1

    if-eq p2, p3, :cond_0

    invoke-virtual {p1, v0}, Ljava/lang/String;->charAt(I)C

    move-result p1

    invoke-static {p1}, Ly3/c;->q(C)I

    move-result p1

    if-eq p1, p3, :cond_0

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    :goto_0
    return v1
.end method

.method public final e(Ljava/lang/String;)Ljava/util/List;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    const/4 v1, 0x0

    const/4 v2, 0x0

    :goto_0
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v3

    if-gt v2, v3, :cond_3

    const/16 v3, 0x26

    const/4 v4, 0x4

    invoke-static {p1, v3, v2, v1, v4}, Lw3/j;->C0(Ljava/lang/CharSequence;CIZI)I

    move-result v3

    const/4 v5, -0x1

    if-ne v3, v5, :cond_0

    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v3

    :cond_0
    const/16 v6, 0x3d

    invoke-static {p1, v6, v2, v1, v4}, Lw3/j;->C0(Ljava/lang/CharSequence;CIZI)I

    move-result v4

    const-string v6, "(this as java.lang.Strin\u2026ing(startIndex, endIndex)"

    if-eq v4, v5, :cond_2

    if-le v4, v3, :cond_1

    goto :goto_1

    :cond_1
    invoke-virtual {p1, v2, v4}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v2

    invoke-static {v2, v6}, Ls/d;->y(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    add-int/lit8 v4, v4, 0x1

    invoke-virtual {p1, v4, v3}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v2

    invoke-static {v2, v6}, Ls/d;->y(Ljava/lang/Object;Ljava/lang/String;)V

    goto :goto_2

    :cond_2
    :goto_1
    invoke-virtual {p1, v2, v3}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v2

    invoke-static {v2, v6}, Ls/d;->y(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    const/4 v2, 0x0

    :goto_2
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    add-int/lit8 v2, v3, 0x1

    goto :goto_0

    :cond_3
    return-object v0
.end method
