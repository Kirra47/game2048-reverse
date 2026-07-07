.class public Lx0/i$b;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lx0/i;->l(Lu1/f;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic f:Lu1/f;

.field public final synthetic g:Lx0/i;


# direct methods
.method public constructor <init>(Lx0/i;Lu1/f;)V
    .locals 0

    iput-object p1, p0, Lx0/i$b;->g:Lx0/i;

    iput-object p2, p0, Lx0/i$b;->f:Lu1/f;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 2

    iget-object v0, p0, Lx0/i$b;->g:Lx0/i;

    iget-object v1, p0, Lx0/i$b;->f:Lu1/f;

    invoke-virtual {v0, v1}, Lx0/i;->l(Lu1/f;)V

    return-void
.end method
