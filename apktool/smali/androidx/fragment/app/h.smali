.class public Landroidx/fragment/app/h;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic f:Landroidx/fragment/app/y0$b;

.field public final synthetic g:Landroidx/fragment/app/y0$b;

.field public final synthetic h:Z

.field public final synthetic i:Ln/a;


# direct methods
.method public constructor <init>(Landroidx/fragment/app/c;Landroidx/fragment/app/y0$b;Landroidx/fragment/app/y0$b;ZLn/a;)V
    .locals 0

    iput-object p2, p0, Landroidx/fragment/app/h;->f:Landroidx/fragment/app/y0$b;

    iput-object p3, p0, Landroidx/fragment/app/h;->g:Landroidx/fragment/app/y0$b;

    iput-boolean p4, p0, Landroidx/fragment/app/h;->h:Z

    iput-object p5, p0, Landroidx/fragment/app/h;->i:Ln/a;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 5

    iget-object v0, p0, Landroidx/fragment/app/h;->f:Landroidx/fragment/app/y0$b;

    .line 1
    iget-object v0, v0, Landroidx/fragment/app/y0$b;->c:Landroidx/fragment/app/m;

    .line 2
    iget-object v1, p0, Landroidx/fragment/app/h;->g:Landroidx/fragment/app/y0$b;

    .line 3
    iget-object v1, v1, Landroidx/fragment/app/y0$b;->c:Landroidx/fragment/app/m;

    .line 4
    iget-boolean v2, p0, Landroidx/fragment/app/h;->h:Z

    iget-object v3, p0, Landroidx/fragment/app/h;->i:Ln/a;

    const/4 v4, 0x0

    invoke-static {v0, v1, v2, v3, v4}, Landroidx/fragment/app/p0;->c(Landroidx/fragment/app/m;Landroidx/fragment/app/m;ZLn/a;Z)V

    return-void
.end method
