.class public final Lx3/z;
.super Lx3/a0;
.source ""


# instance fields
.field public final synthetic f:Lj4/g;

.field public final synthetic g:Lx3/u;

.field public final synthetic h:J


# direct methods
.method public constructor <init>(Lj4/g;Lx3/u;J)V
    .locals 0

    iput-object p1, p0, Lx3/z;->f:Lj4/g;

    iput-object p2, p0, Lx3/z;->g:Lx3/u;

    iput-wide p3, p0, Lx3/z;->h:J

    invoke-direct {p0}, Lx3/a0;-><init>()V

    return-void
.end method


# virtual methods
.method public A()Lx3/u;
    .locals 1

    iget-object v0, p0, Lx3/z;->g:Lx3/u;

    return-object v0
.end method

.method public B()Lj4/g;
    .locals 1

    iget-object v0, p0, Lx3/z;->f:Lj4/g;

    return-object v0
.end method

.method public z()J
    .locals 2

    iget-wide v0, p0, Lx3/z;->h:J

    return-wide v0
.end method
