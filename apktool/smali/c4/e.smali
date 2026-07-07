.class public final Lc4/e;
.super Ljava/lang/Object;
.source ""


# static fields
.field public static final a:Lj4/h;

.field public static final b:Lj4/h;


# direct methods
.method public static constructor <clinit>()V
    .locals 2

    sget-object v0, Lj4/h;->j:Lj4/h$a;

    const-string v1, "\"\\"

    invoke-virtual {v0, v1}, Lj4/h$a;->b(Ljava/lang/String;)Lj4/h;

    move-result-object v1

    sput-object v1, Lc4/e;->a:Lj4/h;

    const-string v1, "\t ,="

    invoke-virtual {v0, v1}, Lj4/h$a;->b(Ljava/lang/String;)Lj4/h;

    move-result-object v0

    sput-object v0, Lc4/e;->b:Lj4/h;

    return-void
.end method

.method public static final a(Lx3/y;)Z
    .locals 8

    .line 1
    iget-object v0, p0, Lx3/y;->f:Lx3/x;

    .line 2
    iget-object v0, v0, Lx3/x;->c:Ljava/lang/String;

    const-string v1, "HEAD"

    .line 3
    invoke-static {v0, v1}, Ls/d;->q(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    return v1

    .line 4
    :cond_0
    iget v0, p0, Lx3/y;->i:I

    const/16 v2, 0x64

    const/4 v3, 0x1

    if-lt v0, v2, :cond_1

    const/16 v2, 0xc8

    if-lt v0, v2, :cond_2

    :cond_1
    const/16 v2, 0xcc

    if-eq v0, v2, :cond_2

    const/16 v2, 0x130

    if-eq v0, v2, :cond_2

    return v3

    .line 5
    :cond_2
    invoke-static {p0}, Ly3/c;->k(Lx3/y;)J

    move-result-wide v4

    const-wide/16 v6, -0x1

    cmp-long v0, v4, v6

    if-nez v0, :cond_4

    const/4 v0, 0x0

    const/4 v2, 0x2

    const-string v4, "Transfer-Encoding"

    invoke-static {p0, v4, v0, v2}, Lx3/y;->y(Lx3/y;Ljava/lang/String;Ljava/lang/String;I)Ljava/lang/String;

    move-result-object p0

    const-string v0, "chunked"

    invoke-static {v0, p0, v3}, Lw3/g;->o0(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result p0

    if-eqz p0, :cond_3

    goto :goto_0

    :cond_3
    return v1

    :cond_4
    :goto_0
    return v3
.end method

.method public static final b(Lx3/l;Lx3/s;Lx3/r;)V
    .locals 32

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move-object/from16 v0, p2

    const-string v3, "$this$receiveHeaders"

    invoke-static {v1, v3}, Ls/d;->z(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v3, "url"

    invoke-static {v2, v3}, Ls/d;->z(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v3, "headers"

    invoke-static {v0, v3}, Ls/d;->z(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v3, Lx3/l;->d:Lx3/l;

    if-ne v1, v3, :cond_0

    return-void

    :cond_0
    sget-object v3, Lx3/k;->n:Lx3/k;

    .line 1
    invoke-virtual/range {p2 .. p2}, Lx3/r;->size()I

    move-result v3

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    :goto_0
    const/4 v7, 0x2

    const/4 v8, 0x1

    if-ge v5, v3, :cond_3

    invoke-virtual {v0, v5}, Lx3/r;->b(I)Ljava/lang/String;

    move-result-object v9

    const-string v10, "Set-Cookie"

    invoke-static {v10, v9, v8}, Lw3/g;->o0(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result v8

    if-eqz v8, :cond_2

    if-nez v6, :cond_1

    new-instance v6, Ljava/util/ArrayList;

    invoke-direct {v6, v7}, Ljava/util/ArrayList;-><init>(I)V

    :cond_1
    invoke-virtual {v0, v5}, Lx3/r;->d(I)Ljava/lang/String;

    move-result-object v7

    invoke-interface {v6, v7}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    :cond_2
    add-int/lit8 v5, v5, 0x1

    goto :goto_0

    :cond_3
    if-eqz v6, :cond_4

    invoke-static {v6}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    move-result-object v0

    const-string v3, "Collections.unmodifiableList(result)"

    invoke-static {v0, v3}, Ls/d;->y(Ljava/lang/Object;Ljava/lang/String;)V

    goto :goto_1

    :cond_4
    sget-object v0, Ln3/j;->f:Ln3/j;

    :goto_1
    move-object v3, v0

    .line 2
    invoke-interface {v3}, Ljava/util/List;->size()I

    move-result v5

    const/4 v0, 0x0

    const/4 v6, 0x0

    const/4 v0, 0x0

    const/4 v4, 0x0

    :goto_2
    if-ge v4, v5, :cond_26

    invoke-interface {v3, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/lang/String;

    const-string v8, "setCookie"

    .line 3
    invoke-static {v7, v8}, Ls/d;->z(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v8

    .line 4
    sget-object v10, Ly3/c;->a:[B

    .line 5
    invoke-virtual {v7}, Ljava/lang/String;->length()I

    move-result v10

    const/16 v11, 0x3b

    invoke-static {v7, v11, v0, v10}, Ly3/c;->f(Ljava/lang/String;CII)I

    move-result v10

    const/16 v12, 0x3d

    invoke-static {v7, v12, v0, v10}, Ly3/c;->f(Ljava/lang/String;CII)I

    move-result v13

    if-ne v13, v10, :cond_5

    goto :goto_4

    .line 6
    :cond_5
    invoke-static {v7, v0, v13}, Ly3/c;->z(Ljava/lang/String;II)Ljava/lang/String;

    move-result-object v15

    .line 7
    invoke-virtual {v15}, Ljava/lang/String;->length()I

    move-result v0

    if-nez v0, :cond_6

    const/4 v0, 0x1

    goto :goto_3

    :cond_6
    const/4 v0, 0x0

    :goto_3
    if-nez v0, :cond_23

    invoke-static {v15}, Ly3/c;->m(Ljava/lang/String;)I

    move-result v0

    const/4 v14, -0x1

    if-eq v0, v14, :cond_7

    goto/16 :goto_10

    :cond_7
    add-int/lit8 v13, v13, 0x1

    invoke-static {v7, v13, v10}, Ly3/c;->z(Ljava/lang/String;II)Ljava/lang/String;

    move-result-object v16

    invoke-static/range {v16 .. v16}, Ly3/c;->m(Ljava/lang/String;)I

    move-result v0

    if-eq v0, v14, :cond_8

    :goto_4
    const/4 v0, 0x0

    move-object/from16 p2, v3

    move/from16 v31, v5

    goto/16 :goto_12

    :cond_8
    add-int/lit8 v10, v10, 0x1

    invoke-virtual {v7}, Ljava/lang/String;->length()I

    move-result v13

    const-wide v17, 0xe677d21fdbffL

    const-wide/16 v19, -0x1

    const/4 v0, 0x0

    const/4 v14, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x1

    const/16 v23, 0x0

    const/16 v24, 0x0

    move-object/from16 p2, v3

    move-wide/from16 v25, v17

    move-object/from16 v14, v23

    move-object/from16 v3, v24

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x1

    :goto_5
    const-wide v27, 0x7fffffffffffffffL

    const-wide/high16 v29, -0x8000000000000000L

    if-ge v10, v13, :cond_15

    invoke-static {v7, v11, v10, v13}, Ly3/c;->f(Ljava/lang/String;CII)I

    move-result v11

    invoke-static {v7, v12, v10, v11}, Ly3/c;->f(Ljava/lang/String;CII)I

    move-result v0

    invoke-static {v7, v10, v0}, Ly3/c;->z(Ljava/lang/String;II)Ljava/lang/String;

    move-result-object v10

    if-ge v0, v11, :cond_9

    add-int/lit8 v0, v0, 0x1

    invoke-static {v7, v0, v11}, Ly3/c;->z(Ljava/lang/String;II)Ljava/lang/String;

    move-result-object v0

    goto :goto_6

    :cond_9
    const-string v0, ""

    :goto_6
    move-object v12, v0

    const-string v0, "expires"

    move/from16 v31, v5

    const/4 v5, 0x1

    invoke-static {v10, v0, v5}, Lw3/g;->o0(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result v0

    if-eqz v0, :cond_a

    :try_start_0
    invoke-virtual {v12}, Ljava/lang/String;->length()I

    move-result v0

    const/4 v5, 0x0

    invoke-static {v12, v5, v0}, Lx3/k;->b(Ljava/lang/String;II)J

    move-result-wide v25
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_1

    goto :goto_8

    :cond_a
    const-string v0, "max-age"

    const/4 v5, 0x1

    invoke-static {v10, v0, v5}, Lw3/g;->o0(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result v0

    if-eqz v0, :cond_e

    .line 8
    :try_start_1
    invoke-static {v12}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    move-result-wide v19
    :try_end_1
    .catch Ljava/lang/NumberFormatException; {:try_start_1 .. :try_end_1} :catch_0

    const-wide/16 v27, 0x0

    cmp-long v0, v19, v27

    if-gtz v0, :cond_c

    :goto_7
    move-wide/from16 v19, v29

    goto :goto_8

    :catch_0
    move-exception v0

    move-object v5, v0

    :try_start_2
    const-string v0, "-?\\d+"

    .line 9
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    move-result-object v0

    const-string v10, "Pattern.compile(pattern)"

    invoke-static {v0, v10}, Ls/d;->y(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    invoke-virtual {v0, v12}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    move-result-object v0

    invoke-virtual {v0}, Ljava/util/regex/Matcher;->matches()Z

    move-result v0

    if-eqz v0, :cond_d

    const-string v0, "-"

    const/4 v5, 0x2

    const/4 v10, 0x0

    .line 11
    invoke-static {v12, v0, v10, v5}, Lw3/g;->v0(Ljava/lang/String;Ljava/lang/String;ZI)Z

    move-result v0

    if-eqz v0, :cond_b

    goto :goto_7

    :cond_b
    move-wide/from16 v19, v27

    :cond_c
    :goto_8
    const/16 v23, 0x1

    goto :goto_9

    :cond_d
    throw v5
    :try_end_2
    .catch Ljava/lang/NumberFormatException; {:try_start_2 .. :try_end_2} :catch_1

    :cond_e
    const-string v0, "domain"

    const/4 v5, 0x1

    .line 12
    invoke-static {v10, v0, v5}, Lw3/g;->o0(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result v0

    if-eqz v0, :cond_11

    :try_start_3
    const-string v0, "."

    const/4 v5, 0x2

    const/4 v10, 0x0

    .line 13
    invoke-static {v12, v0, v10, v5}, Lw3/g;->n0(Ljava/lang/String;Ljava/lang/String;ZI)Z

    move-result v5

    xor-int/lit8 v5, v5, 0x1

    if-eqz v5, :cond_10

    invoke-static {v12, v0}, Lw3/j;->H0(Ljava/lang/String;Ljava/lang/CharSequence;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lv2/e;->Y(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_f

    const/16 v24, 0x0

    move-object v14, v0

    goto :goto_9

    :cond_f
    new-instance v0, Ljava/lang/IllegalArgumentException;

    invoke-direct {v0}, Ljava/lang/IllegalArgumentException;-><init>()V

    throw v0

    :cond_10
    new-instance v0, Ljava/lang/IllegalArgumentException;

    const-string v5, "Failed requirement."

    invoke-virtual {v5}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-direct {v0, v5}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0
    :try_end_3
    .catch Ljava/lang/IllegalArgumentException; {:try_start_3 .. :try_end_3} :catch_1

    :cond_11
    const-string v0, "path"

    const/4 v5, 0x1

    .line 14
    invoke-static {v10, v0, v5}, Lw3/g;->o0(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result v0

    if-eqz v0, :cond_12

    move-object v3, v12

    goto :goto_9

    :cond_12
    const-string v0, "secure"

    invoke-static {v10, v0, v5}, Lw3/g;->o0(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result v0

    if-eqz v0, :cond_13

    const/16 v21, 0x1

    goto :goto_9

    :cond_13
    const-string v0, "httponly"

    invoke-static {v10, v0, v5}, Lw3/g;->o0(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result v0

    if-eqz v0, :cond_14

    const/16 v22, 0x1

    :catch_1
    :cond_14
    :goto_9
    add-int/lit8 v10, v11, 0x1

    const/16 v12, 0x3d

    const/16 v11, 0x3b

    move/from16 v5, v31

    goto/16 :goto_5

    :cond_15
    move/from16 v31, v5

    cmp-long v0, v19, v29

    if-nez v0, :cond_16

    move-wide/from16 v17, v29

    goto :goto_a

    :cond_16
    const-wide/16 v10, -0x1

    cmp-long v0, v19, v10

    if-eqz v0, :cond_19

    const-wide v10, 0x20c49ba5e353f7L

    cmp-long v0, v19, v10

    if-gtz v0, :cond_17

    const/16 v0, 0x3e8

    int-to-long v10, v0

    mul-long v27, v19, v10

    :cond_17
    add-long v27, v8, v27

    cmp-long v0, v27, v8

    if-ltz v0, :cond_1a

    cmp-long v0, v27, v17

    if-lez v0, :cond_18

    goto :goto_a

    :cond_18
    move-wide/from16 v17, v27

    goto :goto_a

    :cond_19
    move-wide/from16 v17, v25

    .line 15
    :cond_1a
    :goto_a
    iget-object v0, v2, Lx3/s;->e:Ljava/lang/String;

    if-nez v14, :cond_1b

    move-object v5, v0

    goto :goto_d

    .line 16
    :cond_1b
    invoke-static {v0, v14}, Ls/d;->q(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_1c

    goto :goto_b

    :cond_1c
    const/4 v5, 0x2

    const/4 v7, 0x0

    invoke-static {v0, v14, v7, v5}, Lw3/g;->n0(Ljava/lang/String;Ljava/lang/String;ZI)Z

    move-result v5

    if-eqz v5, :cond_1d

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v5

    invoke-virtual {v14}, Ljava/lang/String;->length()I

    move-result v7

    sub-int/2addr v5, v7

    add-int/lit8 v5, v5, -0x1

    invoke-virtual {v0, v5}, Ljava/lang/String;->charAt(I)C

    move-result v5

    const/16 v7, 0x2e

    if-ne v5, v7, :cond_1d

    sget-object v5, Ly3/c;->a:[B

    .line 17
    sget-object v5, Ly3/c;->f:Lw3/c;

    invoke-virtual {v5, v0}, Lw3/c;->a(Ljava/lang/CharSequence;)Z

    move-result v5

    if-nez v5, :cond_1d

    :goto_b
    const/4 v5, 0x1

    goto :goto_c

    :cond_1d
    const/4 v5, 0x0

    :goto_c
    if-nez v5, :cond_1e

    goto :goto_11

    :cond_1e
    move-object v5, v14

    .line 18
    :goto_d
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v0

    invoke-virtual {v5}, Ljava/lang/String;->length()I

    move-result v7

    if-eq v0, v7, :cond_1f

    sget-object v0, Lokhttp3/internal/publicsuffix/PublicSuffixDatabase;->h:Lokhttp3/internal/publicsuffix/PublicSuffixDatabase$a;

    .line 19
    sget-object v0, Lokhttp3/internal/publicsuffix/PublicSuffixDatabase;->g:Lokhttp3/internal/publicsuffix/PublicSuffixDatabase;

    .line 20
    invoke-virtual {v0, v5}, Lokhttp3/internal/publicsuffix/PublicSuffixDatabase;->a(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_1f

    goto :goto_11

    :cond_1f
    const-string v0, "/"

    const/4 v7, 0x2

    const/4 v8, 0x0

    if-eqz v3, :cond_21

    invoke-static {v3, v0, v8, v7}, Lw3/g;->v0(Ljava/lang/String;Ljava/lang/String;ZI)Z

    move-result v7

    if-nez v7, :cond_20

    goto :goto_e

    :cond_20
    move-object/from16 v20, v3

    goto :goto_f

    :cond_21
    :goto_e
    invoke-virtual/range {p1 .. p1}, Lx3/s;->b()Ljava/lang/String;

    move-result-object v3

    const/16 v7, 0x2f

    const/4 v9, 0x6

    invoke-static {v3, v7, v8, v8, v9}, Lw3/j;->F0(Ljava/lang/CharSequence;CIZI)I

    move-result v7

    if-eqz v7, :cond_22

    invoke-virtual {v3, v8, v7}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v0

    const-string v3, "(this as java.lang.Strin\u2026ing(startIndex, endIndex)"

    invoke-static {v0, v3}, Ls/d;->y(Ljava/lang/Object;Ljava/lang/String;)V

    :cond_22
    move-object/from16 v20, v0

    :goto_f
    new-instance v0, Lx3/k;

    const/16 v25, 0x0

    move-object v14, v0

    move-object/from16 v19, v5

    invoke-direct/range {v14 .. v25}, Lx3/k;-><init>(Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;ZZZZLv2/e;)V

    goto :goto_12

    :cond_23
    :goto_10
    move-object/from16 p2, v3

    move/from16 v31, v5

    :goto_11
    const/4 v0, 0x0

    :goto_12
    if-eqz v0, :cond_25

    if-nez v6, :cond_24

    .line 21
    new-instance v6, Ljava/util/ArrayList;

    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    :cond_24
    invoke-interface {v6, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    :cond_25
    add-int/lit8 v4, v4, 0x1

    const/4 v0, 0x0

    move-object/from16 v3, p2

    move/from16 v5, v31

    goto/16 :goto_2

    :cond_26
    if-eqz v6, :cond_27

    invoke-static {v6}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    move-result-object v0

    const-string v3, "Collections.unmodifiableList(cookies)"

    invoke-static {v0, v3}, Ls/d;->y(Ljava/lang/Object;Ljava/lang/String;)V

    goto :goto_13

    :cond_27
    sget-object v0, Ln3/j;->f:Ln3/j;

    .line 22
    :goto_13
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v3

    if-eqz v3, :cond_28

    return-void

    :cond_28
    invoke-interface {v1, v2, v0}, Lx3/l;->n(Lx3/s;Ljava/util/List;)V

    return-void
.end method
