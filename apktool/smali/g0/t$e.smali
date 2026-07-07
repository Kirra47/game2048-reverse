.class public Lg0/t$e;
.super Ljava/lang/Object;
.source ""


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lg0/t;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "e"
.end annotation


# instance fields
.field public final a:Lg0/t;


# direct methods
.method public constructor <init>()V
    .locals 2

    new-instance v0, Lg0/t;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lg0/t;-><init>(Lg0/t;)V

    invoke-direct {p0, v0}, Lg0/t$e;-><init>(Lg0/t;)V

    return-void
.end method

.method public constructor <init>(Lg0/t;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lg0/t$e;->a:Lg0/t;

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 0

    return-void
.end method

.method public b()Lg0/t;
    .locals 0

    const/4 p0, 0x0

    throw p0
.end method

.method public c(Lz/b;)V
    .locals 0

    const/4 p0, 0x0

    throw p0
.end method

.method public d(Lz/b;)V
    .locals 0

    const/4 p0, 0x0

    throw p0
.end method
