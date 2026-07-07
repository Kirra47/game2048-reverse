.class public Lz/d$a;
.super Lv2/e;
.source ""


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lz/d;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "a"
.end annotation


# instance fields
.field public T:Ly/e$a;


# direct methods
.method public constructor <init>(Ly/e$a;)V
    .locals 0

    invoke-direct {p0}, Lv2/e;-><init>()V

    iput-object p1, p0, Lz/d$a;->T:Ly/e$a;

    return-void
.end method
