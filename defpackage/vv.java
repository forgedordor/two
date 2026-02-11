package defpackage;

import android.support.v7.widget.RecyclerView;
import android.view.View;
import java.util.ArrayList;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes.dex */
public abstract class vv {
    public vw j = null;
    private final ArrayList a = new ArrayList();
    public long h = 120;
    public long i = 120;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final vu s(wv wvVar) {
        vu vuVar = new vu();
        vuVar.a(wvVar);
        return vuVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void t(wv wvVar) {
        int i = wvVar.j;
        if (!wvVar.t() && (i & 4) == 0) {
            int i2 = wvVar.d;
            wvVar.fs();
        }
    }

    public abstract void b(wv wvVar);

    public abstract void c();

    public abstract void d();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public boolean h(wv wvVar, List list) {
        throw null;
    }

    public abstract boolean i();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0066  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void l(wv wvVar) {
        vw vwVar = this.j;
        if (vwVar != null) {
            boolean z = true;
            wvVar.n(true);
            if (wvVar.h != null && wvVar.i == null) {
                wvVar.h = null;
            }
            wvVar.i = null;
            if ((wvVar.j & 16) != 0) {
                return;
            }
            View view = wvVar.a;
            RecyclerView recyclerView = vwVar.a;
            recyclerView.au();
            sm smVar = recyclerView.h;
            int i = smVar.c;
            if (i != 1) {
                if (i == 2) {
                    throw new IllegalStateException("Cannot call removeViewIfHidden within removeViewIfHidden");
                }
                try {
                    smVar.c = 2;
                    vm vmVar = smVar.e;
                    int iB = vmVar.b(view);
                    if (iB == -1) {
                        smVar.l(view);
                    } else {
                        sl slVar = smVar.a;
                        if (slVar.f(iB)) {
                            slVar.g(iB);
                            smVar.l(view);
                            vmVar.e(iB);
                        }
                    }
                    if (z) {
                        wv wvVarK = RecyclerView.k(view);
                        wj wjVar = recyclerView.e;
                        wjVar.o(wvVarK);
                        wjVar.m(wvVarK);
                    }
                    recyclerView.av(!z);
                    if (z && wvVar.x()) {
                        vwVar.a.removeDetachedView(wvVar.a, false);
                        return;
                    }
                } finally {
                    smVar.c = 0;
                }
            }
            if (smVar.d != view) {
                throw new IllegalStateException("Cannot call removeViewIfHidden within removeView(At) for a different view");
            }
            z = false;
            if (z) {
            }
            recyclerView.av(!z);
            if (z) {
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void m() {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((vt) arrayList.get(i)).a();
        }
        arrayList.clear();
    }

    public abstract boolean n(wv wvVar, vu vuVar, vu vuVar2);

    public abstract boolean o(wv wvVar, wv wvVar2, vu vuVar, vu vuVar2);

    public abstract boolean p(wv wvVar, vu vuVar, vu vuVar2);

    public abstract boolean q(wv wvVar, vu vuVar, vu vuVar2);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public boolean r(wv wvVar) {
        throw null;
    }
}
