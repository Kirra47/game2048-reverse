.class public Lr/i;
.super Ljava/lang/Object;
.source ""


# direct methods
.method public static a(Lq/d;ILjava/util/ArrayList;Lr/o;)Lr/o;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lq/d;",
            "I",
            "Ljava/util/ArrayList<",
            "Lr/o;",
            ">;",
            "Lr/o;",
            ")",
            "Lr/o;"
        }
    .end annotation

    if-nez p1, :cond_0

    iget v0, p0, Lq/d;->j0:I

    goto :goto_0

    :cond_0
    iget v0, p0, Lq/d;->k0:I

    :goto_0
    const/4 v1, 0x0

    const/4 v2, -0x1

    if-eq v0, v2, :cond_4

    if-eqz p3, :cond_1

    iget v3, p3, Lr/o;->b:I

    if-eq v0, v3, :cond_4

    :cond_1
    const/4 v3, 0x0

    :goto_1
    invoke-virtual {p2}, Ljava/util/ArrayList;->size()I

    move-result v4

    if-ge v3, v4, :cond_5

    invoke-virtual {p2, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lr/o;

    .line 1
    iget v5, v4, Lr/o;->b:I

    if-ne v5, v0, :cond_3

    if-eqz p3, :cond_2

    .line 2
    invoke-virtual {p3, p1, v4}, Lr/o;->d(ILr/o;)V

    invoke-virtual {p2, p3}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    :cond_2
    move-object p3, v4

    goto :goto_2

    :cond_3
    add-int/lit8 v3, v3, 0x1

    goto :goto_1

    :cond_4
    if-eq v0, v2, :cond_5

    return-object p3

    :cond_5
    :goto_2
    const/4 v0, 0x1

    if-nez p3, :cond_c

    instance-of v3, p0, Lq/h;

    if-eqz v3, :cond_a

    move-object v3, p0

    check-cast v3, Lq/h;

    const/4 v4, 0x0

    .line 3
    :goto_3
    iget v5, v3, Lq/h;->m0:I

    if-ge v4, v5, :cond_8

    iget-object v5, v3, Lq/h;->l0:[Lq/d;

    aget-object v5, v5, v4

    if-nez p1, :cond_6

    iget v6, v5, Lq/d;->j0:I

    if-eq v6, v2, :cond_6

    goto :goto_4

    :cond_6
    if-ne p1, v0, :cond_7

    iget v6, v5, Lq/d;->k0:I

    if-eq v6, v2, :cond_7

    goto :goto_4

    :cond_7
    add-int/lit8 v4, v4, 0x1

    goto :goto_3

    :cond_8
    const/4 v6, -0x1

    :goto_4
    if-eq v6, v2, :cond_a

    const/4 v2, 0x0

    .line 4
    :goto_5
    invoke-virtual {p2}, Ljava/util/ArrayList;->size()I

    move-result v3

    if-ge v2, v3, :cond_a

    invoke-virtual {p2, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lr/o;

    .line 5
    iget v4, v3, Lr/o;->b:I

    if-ne v4, v6, :cond_9

    move-object p3, v3

    goto :goto_6

    :cond_9
    add-int/lit8 v2, v2, 0x1

    goto :goto_5

    :cond_a
    :goto_6
    if-nez p3, :cond_b

    .line 6
    new-instance p3, Lr/o;

    invoke-direct {p3, p1}, Lr/o;-><init>(I)V

    :cond_b
    invoke-virtual {p2, p3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_c
    invoke-virtual {p3, p0}, Lr/o;->a(Lq/d;)Z

    move-result v2

    if-eqz v2, :cond_10

    instance-of v2, p0, Lq/f;

    if-eqz v2, :cond_e

    move-object v2, p0

    check-cast v2, Lq/f;

    .line 7
    iget-object v3, v2, Lq/f;->o0:Lq/c;

    .line 8
    iget v2, v2, Lq/f;->p0:I

    if-nez v2, :cond_d

    const/4 v1, 0x1

    .line 9
    :cond_d
    invoke-virtual {v3, v1, p2, p3}, Lq/c;->b(ILjava/util/ArrayList;Lr/o;)V

    :cond_e
    if-nez p1, :cond_f

    .line 10
    iget v0, p3, Lr/o;->b:I

    .line 11
    iput v0, p0, Lq/d;->j0:I

    iget-object v0, p0, Lq/d;->D:Lq/c;

    invoke-virtual {v0, p1, p2, p3}, Lq/c;->b(ILjava/util/ArrayList;Lr/o;)V

    iget-object v0, p0, Lq/d;->F:Lq/c;

    goto :goto_7

    .line 12
    :cond_f
    iget v0, p3, Lr/o;->b:I

    .line 13
    iput v0, p0, Lq/d;->k0:I

    iget-object v0, p0, Lq/d;->E:Lq/c;

    invoke-virtual {v0, p1, p2, p3}, Lq/c;->b(ILjava/util/ArrayList;Lr/o;)V

    iget-object v0, p0, Lq/d;->H:Lq/c;

    invoke-virtual {v0, p1, p2, p3}, Lq/c;->b(ILjava/util/ArrayList;Lr/o;)V

    iget-object v0, p0, Lq/d;->G:Lq/c;

    :goto_7
    invoke-virtual {v0, p1, p2, p3}, Lq/c;->b(ILjava/util/ArrayList;Lr/o;)V

    iget-object p0, p0, Lq/d;->K:Lq/c;

    invoke-virtual {p0, p1, p2, p3}, Lq/c;->b(ILjava/util/ArrayList;Lr/o;)V

    :cond_10
    return-object p3
.end method

.method public static b(Ljava/util/ArrayList;I)Lr/o;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/ArrayList<",
            "Lr/o;",
            ">;I)",
            "Lr/o;"
        }
    .end annotation

    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    move-result v0

    const/4 v1, 0x0

    :goto_0
    if-ge v1, v0, :cond_1

    invoke-virtual {p0, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lr/o;

    iget v3, v2, Lr/o;->b:I

    if-ne p1, v3, :cond_0

    return-object v2

    :cond_0
    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_1
    const/4 p0, 0x0

    return-object p0
.end method

.method public static c(IIII)Z
    .locals 4

    const/4 v0, 0x0

    const/4 v1, 0x1

    const/4 v2, 0x4

    const/4 v3, 0x2

    if-eq p2, v1, :cond_1

    if-eq p2, v3, :cond_1

    if-ne p2, v2, :cond_0

    if-eq p0, v3, :cond_0

    goto :goto_0

    :cond_0
    const/4 p0, 0x0

    goto :goto_1

    :cond_1
    :goto_0
    const/4 p0, 0x1

    :goto_1
    if-eq p3, v1, :cond_3

    if-eq p3, v3, :cond_3

    if-ne p3, v2, :cond_2

    if-eq p1, v3, :cond_2

    goto :goto_2

    :cond_2
    const/4 p1, 0x0

    goto :goto_3

    :cond_3
    :goto_2
    const/4 p1, 0x1

    :goto_3
    if-nez p0, :cond_5

    if-eqz p1, :cond_4

    goto :goto_4

    :cond_4
    return v0

    :cond_5
    :goto_4
    return v1
.end method
