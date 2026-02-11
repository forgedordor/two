package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dpfe implements dnjn {
    static final /* synthetic */ fdeh[] a;
    public static final ekrg b;
    private final fdcz d = new dpfd(this);
    public final fcuq c = new fcuq();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        fdbv fdbvVar = new fdbv(dpfe.class, "delegate", "getDelegate()Lcom/google/android/libraries/compose/draft/text/ObservableEmojiDraftTextController;", 0);
        int i = fdcj.a;
        a = new fdeh[]{fdbvVar};
        b = ekrg.c("com/google/android/libraries/compose/ui/composable/text/DelegatingEmojiDraftTextController");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void r(fdap fdapVar) {
        dnjn dnjnVarP = p();
        if (dnjnVarP != null) {
            fdapVar.invoke(dnjnVarP);
        } else {
            this.c.addLast(fdapVar);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dnih
    public final dnjo a() {
        dnjn dnjnVarP = p();
        return dnjnVarP != null ? dnjnVarP.a() : new dnjo(0, 0);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dnih
    public final CharSequence b(boolean z) {
        CharSequence charSequenceB;
        dnjn dnjnVarP = p();
        return (dnjnVarP == null || (charSequenceB = dnjnVarP.b(z)) == null) ? "" : charSequenceB;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dnih
    public final void c(final CharSequence charSequence) {
        r(new fdap() { // from class: dpfa
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj) {
                dnjn dnjnVar = (dnjn) obj;
                ekrg ekrgVar = dpfe.b;
                dnjnVar.getClass();
                dnjnVar.c(charSequence);
                return fctx.a;
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dnih
    public final void d() {
        r(new fdap() { // from class: dpeq
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj) {
                dnjn dnjnVar = (dnjn) obj;
                ekrg ekrgVar = dpfe.b;
                dnjnVar.getClass();
                dnjnVar.d();
                return fctx.a;
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dnih
    public final void e() {
        r(new fdap() { // from class: dpez
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj) {
                dnjn dnjnVar = (dnjn) obj;
                ekrg ekrgVar = dpfe.b;
                dnjnVar.getClass();
                dnjnVar.e();
                return fctx.a;
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dnih
    public final void f(final dnnp dnnpVar) {
        r(new fdap() { // from class: dpey
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj) {
                dnjn dnjnVar = (dnjn) obj;
                ekrg ekrgVar = dpfe.b;
                dnjnVar.getClass();
                dnjnVar.f(dnnpVar);
                return fctx.a;
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dnih
    public final void g(final CharSequence charSequence) {
        r(new fdap() { // from class: dpev
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj) {
                dnjn dnjnVar = (dnjn) obj;
                ekrg ekrgVar = dpfe.b;
                dnjnVar.getClass();
                dnjnVar.g(charSequence);
                return fctx.a;
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dnih
    public final void h() {
        r(new fdap() { // from class: dpeu
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj) {
                dnjn dnjnVar = (dnjn) obj;
                ekrg ekrgVar = dpfe.b;
                dnjnVar.getClass();
                dnjnVar.h();
                return fctx.a;
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dnih
    public final void i(final fddq fddqVar, final CharSequence charSequence) {
        r(new fdap() { // from class: dpfb
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj) {
                dnjn dnjnVar = (dnjn) obj;
                ekrg ekrgVar = dpfe.b;
                dnjnVar.getClass();
                dnjnVar.i(fddqVar, charSequence);
                return fctx.a;
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dnih
    public final void j(final dnjo dnjoVar) {
        r(new fdap() { // from class: dpex
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj) {
                dnjn dnjnVar = (dnjn) obj;
                ekrg ekrgVar = dpfe.b;
                dnjnVar.getClass();
                dnjnVar.j(dnjoVar);
                return fctx.a;
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dnih
    public final void k(final CharSequence charSequence) {
        r(new fdap() { // from class: dpew
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj) {
                dnjn dnjnVar = (dnjn) obj;
                ekrg ekrgVar = dpfe.b;
                dnjnVar.getClass();
                dnjnVar.k(charSequence);
                return fctx.a;
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dnjm
    public final void l(final dnjl dnjlVar) {
        dnjlVar.getClass();
        r(new fdap() { // from class: dpep
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj) {
                dnjn dnjnVar = (dnjn) obj;
                ekrg ekrgVar = dpfe.b;
                dnjnVar.getClass();
                dnjnVar.l(dnjlVar);
                return fctx.a;
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dniq
    public final void m(final dnhm dnhmVar) {
        r(new fdap() { // from class: dpet
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj) {
                dnjn dnjnVar = (dnjn) obj;
                ekrg ekrgVar = dpfe.b;
                dnjnVar.getClass();
                dnjnVar.m(dnhmVar);
                return fctx.a;
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dnjm
    public final void n(final dnjl dnjlVar) {
        dnjlVar.getClass();
        r(new fdap() { // from class: dpes
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj) {
                dnjn dnjnVar = (dnjn) obj;
                ekrg ekrgVar = dpfe.b;
                dnjnVar.getClass();
                dnjnVar.n(dnjlVar);
                return fctx.a;
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dniq
    public final void o(final dnhm dnhmVar) {
        r(new fdap() { // from class: dper
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj) {
                dnjn dnjnVar = (dnjn) obj;
                ekrg ekrgVar = dpfe.b;
                dnjnVar.getClass();
                dnjnVar.o(dnhmVar);
                return fctx.a;
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final dnjn p() {
        return (dnjn) this.d.c(a[0]);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void q(dnjn dnjnVar) {
        this.d.d(a[0], dnjnVar);
    }
}
