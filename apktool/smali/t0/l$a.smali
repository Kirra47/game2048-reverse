.class public Lt0/l$a;
.super Lt0/j;
.source ""


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lt0/l;->y()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lt0/g;


# direct methods
.method public constructor <init>(Lt0/l;Lt0/g;)V
    .locals 0

    iput-object p2, p0, Lt0/l$a;->a:Lt0/g;

    invoke-direct {p0}, Lt0/j;-><init>()V

    return-void
.end method


# virtual methods
.method public b(Lt0/g;)V
    .locals 1

    iget-object v0, p0, Lt0/l$a;->a:Lt0/g;

    invoke-virtual {v0}, Lt0/g;->y()V

    invoke-virtual {p1, p0}, Lt0/g;->v(Lt0/g$d;)Lt0/g;

    return-void
.end method
