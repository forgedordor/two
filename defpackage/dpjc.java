package defpackage;

import android.app.Activity;
import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import android.view.inputmethod.InputMethodManager;
import com.google.android.apps.messaging.R;
import j$.util.Optional;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dpjc implements dpir, dpje {
    static final /* synthetic */ fdeh[] a;
    public static final /* synthetic */ int k = 0;
    public final Activity b;
    public final dpkv c;
    public final fdjx d;
    public WeakReference e;
    public fdlr f;
    public final Set g;
    public boolean h;
    public int i;
    public int j;
    private final dpji l;
    private final dngc m;
    private final InputMethodManager n;
    private WeakReference o;
    private final fdcz p;
    private final fdcz q;
    private final dngn r;
    private int s;
    private final fctc t;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        fdbv fdbvVar = new fdbv(dpjc.class, "detectionState", "getDetectionState()Lcom/google/android/libraries/compose/ui/keyboard/KeyboardManagerImpl$Companion$DetectionState;", 0);
        int i = fdcj.a;
        a = new fdeh[]{fdbvVar, new fdbv(dpjc.class, "keyboardState", "getKeyboardState()Lcom/google/android/libraries/compose/ui/keyboard/KeyboardState;", 0)};
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dpjc(Activity activity, dpji dpjiVar, dpkv dpkvVar, dngc dngcVar, fdjx fdjxVar, final Optional optional) {
        activity.getClass();
        dngcVar.getClass();
        fdjxVar.getClass();
        this.b = activity;
        this.l = dpjiVar;
        this.c = dpkvVar;
        this.m = dngcVar;
        this.d = fdjxVar;
        Object systemService = activity.getSystemService("input_method");
        systemService.getClass();
        this.n = (InputMethodManager) systemService;
        this.g = new LinkedHashSet();
        this.p = new dpja(dpiw.a, this);
        this.q = new dpjb(dpjd.d, this);
        this.r = new dngn(new dpiz(activity), new fdap() { // from class: dpit
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj) {
                ((Integer) obj).intValue();
                return Integer.valueOf(this.a.n());
            }
        });
        this.s = n();
        this.i = -1;
        this.j = -1;
        this.t = fctd.a(new fdae() { // from class: dpiu
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() {
                int i = dpjc.k;
                Boolean bool = (Boolean) fdct.a(optional, false);
                bool.booleanValue();
                return bool;
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static /* synthetic */ void p(dpjc dpjcVar, dpjd dpjdVar, int i, int i2) {
        if ((i2 & 1) != 0) {
            dpjdVar = dpjcVar.q();
        }
        if ((i2 & 2) != 0) {
            i = dpjcVar.s;
        }
        if (dpjdVar == dpjd.a && i >= 0) {
            if (dpgx.f(dpjcVar.b)) {
                dpjcVar.i = i;
            } else {
                dpjcVar.j = i;
            }
        }
        if (dpjdVar != dpjd.d) {
            dpjcVar.h = true;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final dpjd q() {
        return (dpjd) this.q.c(a[1]);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void r(dpix dpixVar) {
        this.p.d(a[0], dpixVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dpje
    public final void a(int i) {
        o(i);
        p(this, null, i, 1);
        this.c.a(i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dpje
    public final void b(dpjd dpjdVar) {
        dpjdVar.getClass();
        this.q.d(a[1], dpjdVar);
        p(this, dpjdVar, 0, 2);
        this.c.b(dpjdVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dpir
    public final int c() {
        Integer numValueOf = Integer.valueOf(dpgx.f(this.b) ? this.i : this.j);
        if (numValueOf.intValue() < 0) {
            numValueOf = null;
        }
        return numValueOf != null ? numValueOf.intValue() : ((Number) this.r.a()).intValue();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dpir
    public final int d() {
        return e(q());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dpir
    public final int e(dpjd dpjdVar) {
        dpjdVar.getClass();
        int iOrdinal = dpjdVar.ordinal();
        if (iOrdinal == 0 || iOrdinal == 1 || iOrdinal == 2) {
            return this.s;
        }
        if (iOrdinal == 3) {
            return 0;
        }
        throw new fctg();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dpir
    public final dpjd f() {
        return q();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0042  */
    @Override // defpackage.dpir
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g(View view, boolean z) {
        view.getClass();
        if (Build.VERSION.SDK_INT >= 30) {
            Activity activity = this.b;
            if (Build.VERSION.SDK_INT != 30 ? Build.VERSION.SDK_INT < 31 || !activity.isLaunchedFromBubble() : dpgx.d(activity).getDisplayId() <= 0) {
                WindowInsetsController windowInsetsController = view.getWindowInsetsController();
                if (windowInsetsController != null) {
                    windowInsetsController.hide(WindowInsets.Type.ime());
                    if (!((Boolean) this.t.a()).booleanValue()) {
                        return;
                    }
                } else {
                    this.n.hideSoftInputFromWindow(view.getWindowToken(), 0);
                }
            }
        }
        if (z && view.hasFocus()) {
            view.clearFocus();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dpir
    public final void h(View view, boolean z) {
        view.getClass();
        this.e = z ? new WeakReference(view) : null;
        if (!view.hasFocus()) {
            view.requestFocus();
        }
        if (Build.VERSION.SDK_INT >= 30) {
            if (Build.VERSION.SDK_INT <= 32) {
                this.n.isActive(view);
            }
            WindowInsetsController windowInsetsController = view.getWindowInsetsController();
            if (windowInsetsController != null) {
                windowInsetsController.show(WindowInsets.Type.ime());
                return;
            }
        }
        this.n.showSoftInput(view, 0);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dpir
    public final void i() {
        c();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dpir
    public final void j() {
        Activity activity = this.b;
        View currentFocus = activity.getCurrentFocus();
        if (currentFocus != null) {
            this.o = new WeakReference(currentFocus);
        } else {
            currentFocus = activity.getWindow().getDecorView().getRootView();
        }
        this.n.hideSoftInputFromWindow(currentFocus.getWindowToken(), 0);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dpir
    public final void k() {
        View rootView;
        WeakReference weakReference = this.o;
        if (weakReference == null || (rootView = (View) weakReference.get()) == null) {
            rootView = this.b.getWindow().getDecorView().getRootView();
        }
        this.o = null;
        this.n.showSoftInput(rootView, 0);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dpir
    public final void l(dpje dpjeVar) {
        dpjeVar.getClass();
        Set set = this.g;
        if (set.isEmpty()) {
            this.h = false;
            this.m.d("KeyboardManagerImpl#attach", new fdae() { // from class: dpis
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdae
                public final Object invoke() {
                    dpjc dpjcVar = this.a;
                    dpjcVar.f = fdil.d(dpjcVar.d, null, null, new dpiy(dpjcVar, null), 3);
                    return fctx.a;
                }
            });
            r(new dpiv(this.l));
        }
        set.add(dpjeVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dpir
    public final void m(dpje dpjeVar) {
        dpjeVar.getClass();
        Set set = this.g;
        if (set.remove(dpjeVar) && set.isEmpty()) {
            fdlr fdlrVar = this.f;
            if (fdlrVar != null) {
                fdlrVar.t(null);
            }
            this.f = null;
            r(dpiw.a);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int n() {
        return this.b.getResources().getDimensionPixelSize(R.dimen.keyboard_height_fallback);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void o(int i) {
        if (this.s != i) {
            this.s = i;
            Iterator it = this.g.iterator();
            while (it.hasNext()) {
                ((dpje) it.next()).a(i);
            }
        }
    }
}
