package defpackage;

import android.view.ViewGroup;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class adfc {
    static final /* synthetic */ fdeh[] a;
    public final adfd b;
    public final ea c;
    public final abxm d;
    public final fcsu e;
    public final daog f;
    public final fdcz g;
    public final adge h;
    private final fdcz i;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        fdbv fdbvVar = new fdbv(adfc.class, "anchor", "getAnchor()Landroid/view/ViewGroup;", 0);
        int i = fdcj.a;
        a = new fdeh[]{fdbvVar, new fdbv(adfc.class, "state", "getState()Lcom/google/android/apps/messaging/hqmediasharing/onboarding/OnboardingState;", 0)};
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public adfc(adfd adfdVar, ea eaVar, abxm abxmVar, fcsu fcsuVar, daog daogVar, adge adgeVar) {
        fcsuVar.getClass();
        this.b = adfdVar;
        this.c = eaVar;
        this.d = abxmVar;
        this.e = fcsuVar;
        this.f = daogVar;
        this.h = adgeVar;
        this.i = new ader(this);
        this.g = new ades(this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final ViewGroup a() {
        return (ViewGroup) this.i.c(a[0]);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b() {
        auvw.k(lvk.a(this.c), null, null, new adeq(this, null), 3);
        d(null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void c(adel adelVar) {
        adelVar.d(adfr.a);
        b();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void d(adel adelVar) {
        this.g.d(a[1], adelVar);
    }
}
