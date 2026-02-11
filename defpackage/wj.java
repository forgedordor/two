package defpackage;

import android.support.v7.widget.RecyclerView;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import j$.util.DesugarCollections;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Set;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class wj {
    public final ArrayList a;
    public ArrayList b;
    public final ArrayList c;
    public final List d;
    public int e;
    int f;
    public wi g;
    public final /* synthetic */ RecyclerView h;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public wj(RecyclerView recyclerView) {
        this.h = recyclerView;
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        this.b = null;
        this.c = new ArrayList();
        this.d = DesugarCollections.unmodifiableList(arrayList);
        this.e = 2;
        this.f = 2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int a(int i) {
        if (i >= 0) {
            RecyclerView recyclerView = this.h;
            ws wsVar = recyclerView.N;
            if (i < wsVar.a()) {
                return !wsVar.g ? i : recyclerView.g.a(i);
            }
        }
        StringBuilder sb = new StringBuilder("invalid position ");
        sb.append(i);
        sb.append(". State item count is ");
        RecyclerView recyclerView2 = this.h;
        sb.append(recyclerView2.N.a());
        sb.append(recyclerView2.o());
        throw new IndexOutOfBoundsException(sb.toString());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final wi b() {
        if (this.g == null) {
            this.g = new wi();
            f();
        }
        return this.g;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final View c(int i) {
        return q(i, Long.MAX_VALUE).a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final void d(wv wvVar, boolean z) {
        RecyclerView.A(wvVar);
        RecyclerView recyclerView = this.h;
        View view = wvVar.a;
        wx wxVar = recyclerView.R;
        if (wxVar != null) {
            lcl lclVarJ = wxVar.j();
            ley.p(view, lclVarJ instanceof ww ? (lcl) ((ww) lclVarJ).b.remove(view) : null);
        }
        if (z) {
            List list = recyclerView.p;
            int size = list.size();
            for (int i = 0; i < size; i++) {
                ((wk) list.get(i)).a();
            }
            vo voVar = recyclerView.n;
            if (voVar != null) {
                voVar.k(wvVar);
            }
            if (recyclerView.N != null) {
                recyclerView.i.h(wvVar);
            }
        }
        wvVar.r = null;
        wvVar.q = null;
        b().e(wvVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void e() {
        this.a.clear();
        j();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void f() {
        RecyclerView recyclerView;
        vo voVar;
        wi wiVar = this.g;
        if (wiVar == null || (voVar = (recyclerView = this.h).n) == null || !recyclerView.r) {
            return;
        }
        wiVar.c.add(voVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void g(vo voVar) {
        h(voVar, false);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void h(vo voVar, boolean z) {
        wi wiVar = this.g;
        if (wiVar == null) {
            return;
        }
        Set set = wiVar.c;
        set.remove(voVar);
        if (set.size() != 0 || z) {
            return;
        }
        int i = 0;
        while (true) {
            SparseArray sparseArray = wiVar.a;
            if (i >= sparseArray.size()) {
                return;
            }
            ArrayList arrayList = ((wh) sparseArray.get(sparseArray.keyAt(i))).a;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                ljc.b(((wv) arrayList.get(i2)).a);
            }
            i++;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final void i(View view) {
        wv wvVarK = RecyclerView.k(view);
        wvVarK.m = null;
        wvVarK.n = false;
        wvVarK.i();
        m(wvVarK);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void j() {
        ArrayList arrayList = this.c;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            } else {
                k(size);
            }
        }
        arrayList.clear();
        if (RecyclerView.b) {
            this.h.M.b();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void k(int i) {
        int i2 = RecyclerView.aa;
        ArrayList arrayList = this.c;
        d((wv) arrayList.get(i), true);
        arrayList.remove(i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void l(View view) {
        wv wvVarK = RecyclerView.k(view);
        if (wvVarK.x()) {
            this.h.removeDetachedView(view, false);
        }
        if (wvVarK.w()) {
            wvVarK.p();
        } else if (wvVarK.B()) {
            wvVarK.i();
        }
        m(wvVarK);
        RecyclerView recyclerView = this.h;
        if (recyclerView.E == null || wvVarK.u()) {
            return;
        }
        recyclerView.E.b(wvVarK);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:16:0x002e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    final void m(wv wvVar) {
        boolean z;
        boolean z2;
        boolean z3 = false;
        if (!wvVar.w()) {
            View view = wvVar.a;
            if (view.getParent() == null) {
                if (wvVar.x()) {
                    throw new IllegalArgumentException("Tmp detached view should be removed from RecyclerView before it can be recycled: " + wvVar + this.h.o());
                }
                if (wvVar.A()) {
                    throw new IllegalArgumentException("Trying to recycle an ignored view holder. You should first call stopIgnoringView(view) before calling recycle.".concat(this.h.o()));
                }
                if ((wvVar.j & 16) == 0) {
                    int[] iArr = ley.a;
                    z = view.hasTransientState();
                }
                RecyclerView recyclerView = this.h;
                vo voVar = recyclerView.n;
                if (voVar != null && z) {
                    voVar.m(wvVar);
                }
                if (wvVar.u()) {
                    if (this.f <= 0 || wvVar.q(526)) {
                        z2 = false;
                    } else {
                        ArrayList arrayList = this.c;
                        int size = arrayList.size();
                        if (size >= this.f && size > 0) {
                            k(0);
                            size--;
                        }
                        if (RecyclerView.b && size > 0 && !recyclerView.M.d(wvVar.c)) {
                            do {
                                size--;
                                if (size < 0) {
                                    break;
                                }
                            } while (recyclerView.M.d(((wv) arrayList.get(size)).c));
                            size++;
                        }
                        arrayList.add(size, wvVar);
                        z2 = true;
                    }
                    if (z2) {
                        z = false;
                    } else {
                        d(wvVar, true);
                    }
                    z3 = z2;
                } else {
                    z = false;
                }
                recyclerView.i.h(wvVar);
                if (z3 || z || !z) {
                    return;
                }
                ljc.b(view);
                wvVar.r = null;
                wvVar.q = null;
                return;
            }
        }
        StringBuilder sb = new StringBuilder("Scrapped or attached views may not be recycled. isScrap:");
        sb.append(wvVar.w());
        sb.append(" isAttached:");
        sb.append(wvVar.a.getParent() != null);
        sb.append(this.h.o());
        throw new IllegalArgumentException(sb.toString());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final void n(View view) {
        vv vvVar;
        wv wvVarK = RecyclerView.k(view);
        if (!wvVarK.q(12) && wvVarK.y() && (vvVar = this.h.E) != null && !vvVar.h(wvVarK, wvVarK.gm())) {
            if (this.b == null) {
                this.b = new ArrayList();
            }
            wvVarK.o(this, true);
            this.b.add(wvVarK);
            return;
        }
        if (wvVarK.t() && !wvVarK.v()) {
            RecyclerView recyclerView = this.h;
            if (!recyclerView.n.b) {
                throw new IllegalArgumentException("Called scrap view with an invalid view. Invalid views cannot be reused from scrap, they should rebound from recycler pool.".concat(recyclerView.o()));
            }
        }
        wvVarK.o(this, false);
        this.a.add(wvVarK);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void o(wv wvVar) {
        if (wvVar.n) {
            this.b.remove(wvVar);
        } else {
            this.a.remove(wvVar);
        }
        wvVar.m = null;
        wvVar.n = false;
        wvVar.i();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void p() {
        wb wbVar = this.h.o;
        this.f = this.e + (wbVar != null ? wbVar.D : 0);
        ArrayList arrayList = this.c;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0 || arrayList.size() <= this.f) {
                return;
            } else {
                k(size);
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:156:0x02ad */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:164:0x02cb */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:114:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x01da  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x0432  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x043a  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x0455  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0196  */
    /* JADX WARN: Type inference failed for: r14v0 */
    /* JADX WARN: Type inference failed for: r14v1, types: [vo] */
    /* JADX WARN: Type inference failed for: r14v16 */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v3, types: [wv] */
    /* JADX WARN: Type inference failed for: r14v4 */
    /* JADX WARN: Type inference failed for: r14v5 */
    /* JADX WARN: Type inference failed for: r14v6 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    final wv q(int i, long j) {
        boolean z;
        wv wvVarN;
        ?? r14;
        long j2;
        long j3;
        boolean z2;
        boolean z3;
        boolean z4;
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParamsGenerateLayoutParams;
        RecyclerView recyclerViewL;
        int i2;
        View view;
        int size;
        int iA;
        if (i >= 0) {
            RecyclerView recyclerView = this.h;
            ws wsVar = recyclerView.N;
            if (i < wsVar.a()) {
                if (wsVar.g) {
                    ArrayList arrayList = this.b;
                    if (arrayList == null || (size = arrayList.size()) == 0) {
                        wvVarN = null;
                        z = wvVarN == null;
                    } else {
                        int i3 = 0;
                        while (true) {
                            if (i3 < size) {
                                wvVarN = (wv) this.b.get(i3);
                                if (!wvVarN.B() && wvVarN.gl() == i) {
                                    wvVarN.f(32);
                                    break;
                                }
                                i3++;
                            } else if (recyclerView.n.b && (iA = recyclerView.g.a(i)) > 0 && iA < recyclerView.n.a()) {
                                long jGH = recyclerView.n.gH(iA);
                                for (int i4 = 0; i4 < size; i4++) {
                                    wv wvVar = (wv) this.b.get(i4);
                                    if (!wvVar.B() && wvVar.e == jGH) {
                                        wvVar.f(32);
                                        wvVarN = wvVar;
                                        break;
                                    }
                                }
                            }
                        }
                        wvVarN = null;
                        if (wvVarN == null) {
                        }
                    }
                } else {
                    z = false;
                    wvVarN = null;
                }
                if (wvVarN == null) {
                    ArrayList arrayList2 = this.a;
                    int size2 = arrayList2.size();
                    for (int i5 = 0; i5 < size2; i5++) {
                        wv wvVar2 = (wv) arrayList2.get(i5);
                        if (!wvVar2.B() && wvVar2.gl() == i && !wvVar2.t() && (wsVar.g || !wvVar2.v())) {
                            wvVar2.f(32);
                            wvVarN = wvVar2;
                            break;
                        }
                    }
                    sm smVar = recyclerView.h;
                    List list = smVar.b;
                    int size3 = list.size();
                    int i6 = 0;
                    while (true) {
                        if (i6 >= size3) {
                            view = null;
                            break;
                        }
                        view = (View) list.get(i6);
                        vm vmVar = smVar.e;
                        wv wvVarK = RecyclerView.k(view);
                        if (wvVarK.gl() == i && !wvVarK.t() && !wvVarK.v()) {
                            break;
                        }
                        i6++;
                    }
                    if (view == null) {
                        ArrayList arrayList3 = this.c;
                        int size4 = arrayList3.size();
                        int i7 = 0;
                        while (true) {
                            if (i7 >= size4) {
                                wvVarN = null;
                                break;
                            }
                            wv wvVar3 = (wv) arrayList3.get(i7);
                            if (!wvVar3.t() && wvVar3.gl() == i && !wvVar3.r()) {
                                arrayList3.remove(i7);
                                wvVarN = wvVar3;
                                break;
                            }
                            i7++;
                        }
                    } else {
                        wv wvVarK2 = RecyclerView.k(view);
                        sm smVar2 = recyclerView.h;
                        int iB = smVar2.e.b(view);
                        if (iB < 0) {
                            Objects.toString(view);
                            throw new IllegalArgumentException("view is not a child, cannot hide ".concat(view.toString()));
                        }
                        sl slVar = smVar2.a;
                        if (!slVar.f(iB)) {
                            Objects.toString(view);
                            throw new RuntimeException("trying to unhide a view that was not hidden".concat(view.toString()));
                        }
                        slVar.b(iB);
                        smVar2.l(view);
                        int iC = recyclerView.h.c(view);
                        if (iC == -1) {
                            throw new IllegalStateException("layout index should not be -1 after unhiding a view:" + wvVarK2 + recyclerView.o());
                        }
                        recyclerView.h.h(iC);
                        n(view);
                        wvVarK2.f(8224);
                        wvVarN = wvVarK2;
                    }
                    if (wvVarN != null) {
                        if (!wvVarN.v()) {
                            int i8 = wvVarN.c;
                            if (i8 < 0 || i8 >= recyclerView.n.a()) {
                                throw new IndexOutOfBoundsException("Inconsistency detected. Invalid view holder adapter position" + wvVarN + recyclerView.o());
                            }
                            if (wsVar.g || recyclerView.n.dF(wvVarN.c) == wvVarN.f) {
                                vo voVar = recyclerView.n;
                                if (!voVar.b || wvVarN.e == voVar.gH(wvVarN.c)) {
                                }
                            }
                            wvVarN.f(4);
                            if (!wvVarN.w()) {
                            }
                            m(wvVarN);
                            wvVarN = null;
                        } else if (wsVar.g) {
                            z = true;
                        } else {
                            wvVarN.f(4);
                            if (!wvVarN.w()) {
                                recyclerView.removeDetachedView(wvVarN.a, false);
                                wvVarN.p();
                            } else if (wvVarN.B()) {
                                wvVarN.i();
                            }
                            m(wvVarN);
                            wvVarN = null;
                        }
                    }
                }
                if (wvVarN == null) {
                    int iA2 = recyclerView.g.a(i);
                    if (iA2 < 0 || iA2 >= recyclerView.n.a()) {
                        throw new IndexOutOfBoundsException("Inconsistency detected. Invalid item position " + i + "(offset:" + iA2 + ").state:" + wsVar.a() + recyclerView.o());
                    }
                    int iDF = recyclerView.n.dF(iA2);
                    vo voVar2 = recyclerView.n;
                    j2 = 0;
                    if (voVar2.b) {
                        long jGH2 = voVar2.gH(iA2);
                        ArrayList arrayList4 = this.a;
                        int size5 = arrayList4.size() - 1;
                        while (true) {
                            if (size5 >= 0) {
                                j3 = Long.MAX_VALUE;
                                wv wvVar4 = (wv) arrayList4.get(size5);
                                i2 = iA2;
                                r14 = 0;
                                if (wvVar4.e == jGH2 && !wvVar4.B()) {
                                    if (iDF == wvVar4.f) {
                                        wvVar4.f(32);
                                        if (wvVar4.v() && !wsVar.g) {
                                            wvVar4.m(2, 14);
                                        }
                                        wvVarN = wvVar4;
                                    } else {
                                        arrayList4.remove(size5);
                                        View view2 = wvVar4.a;
                                        recyclerView.removeDetachedView(view2, false);
                                        i(view2);
                                    }
                                }
                                size5--;
                                iA2 = i2;
                            } else {
                                i2 = iA2;
                                r14 = 0;
                                r14 = 0;
                                j3 = Long.MAX_VALUE;
                                ArrayList arrayList5 = this.c;
                                int size6 = arrayList5.size() - 1;
                                while (true) {
                                    if (size6 < 0) {
                                        break;
                                    }
                                    wv wvVar5 = (wv) arrayList5.get(size6);
                                    if (wvVar5.e != jGH2 || wvVar5.r()) {
                                        size6--;
                                    } else if (iDF == wvVar5.f) {
                                        arrayList5.remove(size6);
                                        wvVarN = wvVar5;
                                    } else {
                                        k(size6);
                                    }
                                }
                                wvVarN = null;
                            }
                        }
                        if (wvVarN != null) {
                            wvVarN.c = i2;
                            z = true;
                        }
                    } else {
                        r14 = 0;
                        j3 = Long.MAX_VALUE;
                    }
                    if (wvVarN == null) {
                        wv wvVarB = b().b(iDF);
                        if (wvVarB != null) {
                            wvVarB.l();
                        }
                        wvVarN = wvVarB;
                    }
                    if (wvVarN == null) {
                        long jAH = RecyclerView.aH();
                        if (j != j3) {
                            long j4 = this.g.a(iDF).c;
                            if (j4 != 0 && j4 + jAH >= j) {
                                return r14;
                            }
                        }
                        wvVarN = recyclerView.n.n(recyclerView, iDF);
                        if (RecyclerView.b && (recyclerViewL = RecyclerView.l(wvVarN.a)) != null) {
                            wvVarN.b = new WeakReference(recyclerViewL);
                        }
                        long jAH2 = RecyclerView.aH() - jAH;
                        wh whVarA = this.g.a(iDF);
                        whVarA.c = wi.g(whVarA.c, jAH2);
                    }
                } else {
                    r14 = 0;
                    j2 = 0;
                    j3 = Long.MAX_VALUE;
                }
                if (z && !wsVar.g && wvVarN.q(8192)) {
                    wvVarN.m(0, 8192);
                    if (wsVar.j) {
                        vv.t(wvVarN);
                        wvVarN.gm();
                        recyclerView.ab(wvVarN, vv.s(wvVarN));
                    }
                }
                if (!wsVar.g || !wvVarN.s()) {
                    if (!wvVarN.s() || wvVarN.z() || wvVarN.t()) {
                        int iA3 = recyclerView.g.a(i);
                        wvVarN.r = r14;
                        wvVarN.q = recyclerView;
                        int i9 = wvVarN.f;
                        long jAH3 = RecyclerView.aH();
                        if (j != j3) {
                            long j5 = this.g.a(i9).d;
                            if (j5 == j2 || j5 + jAH3 < j) {
                            }
                        }
                        if (wvVarN.x()) {
                            View view3 = wvVarN.a;
                            recyclerView.attachViewToParent(view3, recyclerView.getChildCount(), view3.getLayoutParams());
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        recyclerView.n.o(wvVarN, iA3);
                        if (z2) {
                            recyclerView.detachViewFromParent(wvVarN.a);
                        }
                        long jAH4 = RecyclerView.aH() - jAH3;
                        wh whVarA2 = this.g.a(wvVarN.f);
                        whVarA2.d = wi.g(whVarA2.d, jAH4);
                        if (recyclerView.aD()) {
                            View view4 = wvVarN.a;
                            if (view4.getImportantForAccessibility() == 0) {
                                z3 = true;
                                view4.setImportantForAccessibility(1);
                            } else {
                                z3 = true;
                            }
                            wx wxVar = recyclerView.R;
                            if (wxVar != null) {
                                lcl lclVarJ = wxVar.j();
                                if (lclVarJ instanceof ww) {
                                    ww wwVar = (ww) lclVarJ;
                                    lcl lclVarC = ley.c(view4);
                                    if (lclVarC != null && lclVarC != wwVar) {
                                        wwVar.b.put(view4, lclVarC);
                                    }
                                }
                                ley.p(view4, lclVarJ);
                            }
                        } else {
                            z3 = true;
                        }
                        if (wsVar.g) {
                            wvVarN.g = i;
                        }
                        z4 = z3;
                    }
                    View view5 = wvVarN.a;
                    layoutParams = view5.getLayoutParams();
                    if (layoutParams != null) {
                        layoutParamsGenerateLayoutParams = recyclerView.generateDefaultLayoutParams();
                        view5.setLayoutParams(layoutParamsGenerateLayoutParams);
                    } else if (recyclerView.checkLayoutParams(layoutParams)) {
                        layoutParamsGenerateLayoutParams = (wc) layoutParams;
                    } else {
                        layoutParamsGenerateLayoutParams = recyclerView.generateLayoutParams(layoutParams);
                        view5.setLayoutParams(layoutParamsGenerateLayoutParams);
                    }
                    wc wcVar = (wc) layoutParamsGenerateLayoutParams;
                    wcVar.c = wvVarN;
                    wcVar.f = (z || !z4) ? false : z3;
                    return wvVarN;
                }
                wvVarN.g = i;
                z4 = false;
                z3 = true;
                View view52 = wvVarN.a;
                layoutParams = view52.getLayoutParams();
                if (layoutParams != null) {
                }
                wc wcVar2 = (wc) layoutParamsGenerateLayoutParams;
                wcVar2.c = wvVarN;
                wcVar2.f = (z || !z4) ? false : z3;
                return wvVarN;
            }
        }
        StringBuilder sb = new StringBuilder("Invalid item position ");
        sb.append(i);
        sb.append("(");
        sb.append(i);
        sb.append("). Item count:");
        RecyclerView recyclerView2 = this.h;
        sb.append(recyclerView2.N.a());
        sb.append(recyclerView2.o());
        throw new IndexOutOfBoundsException(sb.toString());
    }
}
