.class public Lt0/a;
.super Lt0/l;
.source ""


# direct methods
.method public constructor <init>()V
    .locals 3

    invoke-direct {p0}, Lt0/l;-><init>()V

    const/4 v0, 0x1

    .line 1
    invoke-virtual {p0, v0}, Lt0/l;->J(I)Lt0/l;

    new-instance v1, Lt0/c;

    const/4 v2, 0x2

    invoke-direct {v1, v2}, Lt0/c;-><init>(I)V

    invoke-virtual {p0, v1}, Lt0/l;->H(Lt0/g;)Lt0/l;

    new-instance v1, Lt0/b;

    invoke-direct {v1}, Lt0/b;-><init>()V

    invoke-virtual {p0, v1}, Lt0/l;->H(Lt0/g;)Lt0/l;

    new-instance v1, Lt0/c;

    invoke-direct {v1, v0}, Lt0/c;-><init>(I)V

    invoke-virtual {p0, v1}, Lt0/l;->H(Lt0/g;)Lt0/l;

    return-void
.end method
