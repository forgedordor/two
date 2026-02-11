package androidx.transition;

import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import defpackage.a;
import defpackage.gp;
import defpackage.lac;
import defpackage.plz;
import defpackage.pma;
import defpackage.pmb;
import defpackage.pmc;
import defpackage.pmd;
import defpackage.pme;
import defpackage.pmh;
import defpackage.pmo;
import defpackage.pmx;
import defpackage.pnb;
import defpackage.pnf;
import java.util.ArrayList;

/* compiled from: PG */
/* loaded from: classes.dex */
public class FragmentTransitionSupport extends gp {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static boolean A(pmx pmxVar) {
        return (x(pmxVar.d) && x(null) && x(null)) ? false : true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.gp
    public final Object a(Object obj) {
        if (obj != null) {
            return ((pmx) obj).clone();
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.gp
    public final Object b(Object obj) {
        if (obj == null) {
            return null;
        }
        pnf pnfVar = new pnf();
        pnfVar.O((pmx) obj);
        return pnfVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.gp
    public final void c(Object obj, View view) {
        ((pmx) obj).G(view);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.gp
    public final void d(Object obj, ArrayList arrayList) {
        pmx pmxVar = (pmx) obj;
        if (pmxVar == null) {
            return;
        }
        int i = 0;
        if (pmxVar instanceof pnf) {
            pnf pnfVar = (pnf) pmxVar;
            int iF = pnfVar.f();
            while (i < iF) {
                d(pnfVar.g(i), arrayList);
                i++;
            }
            return;
        }
        if (A(pmxVar) || !x(pmxVar.e)) {
            return;
        }
        int size = arrayList.size();
        while (i < size) {
            pmxVar.G((View) arrayList.get(i));
            i++;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.gp
    public final void e(ViewGroup viewGroup, Object obj) {
        pnb.b(viewGroup, (pmx) obj);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void f(Object obj, ArrayList arrayList, ArrayList arrayList2) {
        pmx pmxVar = (pmx) obj;
        int i = 0;
        if (pmxVar instanceof pnf) {
            pnf pnfVar = (pnf) pmxVar;
            int iF = pnfVar.f();
            while (i < iF) {
                f(pnfVar.g(i), arrayList, arrayList2);
                i++;
            }
            return;
        }
        if (A(pmxVar)) {
            return;
        }
        ArrayList arrayList3 = pmxVar.e;
        if (arrayList3.size() != arrayList.size() || !arrayList3.containsAll(arrayList)) {
            return;
        }
        int size = arrayList2 == null ? 0 : arrayList2.size();
        while (i < size) {
            pmxVar.G((View) arrayList2.get(i));
            i++;
        }
        int size2 = arrayList.size();
        while (true) {
            size2--;
            if (size2 < 0) {
                return;
            } else {
                pmxVar.J((View) arrayList.get(size2));
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.gp
    public final void g(Object obj, View view, ArrayList arrayList) {
        ((pmx) obj).F(new pmb(view, arrayList));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.gp
    public final void h(Object obj, Rect rect) {
        ((pmx) obj).z(new pme());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.gp
    public final void i(Object obj, View view) {
        if (view != null) {
            y(view, new Rect());
            ((pmx) obj).z(new pma());
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.gp
    public final void j(Object obj, View view, ArrayList arrayList) {
        pnf pnfVar = (pnf) obj;
        ArrayList arrayList2 = pnfVar.e;
        arrayList2.clear();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            v(arrayList2, (View) arrayList.get(i));
        }
        arrayList2.add(view);
        arrayList.add(view);
        d(pnfVar, arrayList);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.gp
    public final void k(Object obj, ArrayList arrayList, ArrayList arrayList2) {
        pnf pnfVar = (pnf) obj;
        if (pnfVar != null) {
            ArrayList arrayList3 = pnfVar.e;
            arrayList3.clear();
            arrayList3.addAll(arrayList2);
            f(pnfVar, arrayList, arrayList2);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.gp
    public final boolean l(Object obj) {
        return obj instanceof pmx;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.gp
    public final boolean m() {
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.gp
    public final boolean n(Object obj) {
        boolean zD = ((pmx) obj).d();
        if (!zD) {
            Log.v("FragmentManager", a.h(obj, "Predictive back not available for AndroidX Transition ", ". Please enable seeking support for the designated transition by overriding isSeekingSupported()."));
        }
        return zD;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.gp
    public final Object o(Object obj, Object obj2) {
        pnf pnfVar = new pnf();
        if (obj != null) {
            pnfVar.O((pmx) obj);
        }
        pnfVar.O((pmx) obj2);
        return pnfVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.gp
    public final void p(Object obj, Object obj2, ArrayList arrayList, Object obj3, ArrayList arrayList2) {
        ((pmx) obj).F(new pmc(this, obj2, arrayList, obj3, arrayList2));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.gp
    public final void q(Object obj, lac lacVar, Runnable runnable) {
        z(obj, lacVar, null, runnable);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.gp
    public final Object r(Object obj, Object obj2) {
        pmx pmxVar = (pmx) obj;
        pmx pmxVar2 = (pmx) obj2;
        if (pmxVar == null) {
            pmxVar = null;
        }
        if (pmxVar2 == null) {
            return pmxVar;
        }
        pnf pnfVar = new pnf();
        if (pmxVar != null) {
            pnfVar.O(pmxVar);
        }
        pnfVar.O(pmxVar2);
        return pnfVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.gp
    public final Object s(ViewGroup viewGroup, Object obj) {
        pmx pmxVar = (pmx) obj;
        ArrayList arrayList = pnb.a;
        if (arrayList.contains(viewGroup) || !viewGroup.isLaidOut() || Build.VERSION.SDK_INT < 34) {
            return null;
        }
        if (!pmxVar.d()) {
            throw new IllegalArgumentException("The Transition must support seeking.");
        }
        arrayList.add(viewGroup);
        pmx pmxVarClone = pmxVar.clone();
        pnf pnfVar = new pnf();
        pnfVar.O(pmxVarClone);
        pnb.d(viewGroup, pnfVar);
        pmh.a(viewGroup);
        pnb.c(viewGroup, pnfVar);
        viewGroup.invalidate();
        pnfVar.t = new pmo(pnfVar);
        pnfVar.F(pnfVar.t);
        return pnfVar.t;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.gp
    public final void t(Object obj) {
        ((pmo) obj).i();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.gp
    public final void u(Object obj, Runnable runnable) {
        ((pmo) obj).j(runnable);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0051  */
    @Override // defpackage.gp
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void w(Object obj, float f) {
        pmo pmoVar = (pmo) obj;
        if (pmoVar.b) {
            long jH = (long) (f * pmoVar.h());
            long j = 0;
            if (jH == 0) {
                jH = 1;
            }
            long j2 = -1;
            if (jH == pmoVar.h()) {
                jH = pmoVar.h() - 1;
            }
            if (pmoVar.e != null) {
                throw new IllegalStateException("setCurrentPlayTimeMillis() called after animation has been started");
            }
            long j3 = pmoVar.a;
            if (jH != j3) {
                if (!pmoVar.c) {
                    if (jH == 0) {
                        if (j3 <= 0) {
                        }
                        if (j2 != j3) {
                            pmoVar.h.y(j2, j3);
                            pmoVar.a = j2;
                        }
                        jH = j2;
                    } else {
                        j = jH;
                    }
                    long jH2 = pmoVar.h();
                    j2 = (j != jH2 || j3 >= jH2) ? j : jH2 + 1;
                    if (j2 != j3) {
                    }
                    jH = j2;
                }
                pmoVar.f.a(AnimationUtils.currentAnimationTimeMillis(), jH);
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.gp
    public final void z(Object obj, lac lacVar, Runnable runnable, Runnable runnable2) {
        pmx pmxVar = (pmx) obj;
        plz plzVar = new plz(runnable, pmxVar, runnable2);
        synchronized (lacVar) {
            while (lacVar.b) {
                try {
                    lacVar.wait();
                } catch (InterruptedException unused) {
                }
            }
            if (lacVar.c != plzVar) {
                lacVar.c = plzVar;
                if (lacVar.a) {
                    plzVar.a();
                }
            }
        }
        pmxVar.F(new pmd(runnable2));
    }
}
