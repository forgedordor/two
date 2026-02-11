package defpackage;

import android.animation.Animator;
import android.os.Build;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.WindowId;
import java.util.ArrayList;

/* compiled from: PG */
/* loaded from: classes.dex */
final class pna implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {
    final pmx a;
    final ViewGroup b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public pna(pmx pmxVar, ViewGroup viewGroup) {
        this.a = pmxVar;
        this.b = viewGroup;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void a() {
        ViewGroup viewGroup = this.b;
        viewGroup.getViewTreeObserver().removeOnPreDrawListener(this);
        viewGroup.removeOnAttachStateChangeListener(this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0221  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x029c  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x02c8  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x02cc  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x01ca A[EDGE_INSN: B:158:0x01ca->B:87:0x01ca BREAK  A[LOOP:1: B:18:0x007b->B:86:0x01c1], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:200:0x0295 A[EDGE_INSN: B:200:0x0295->B:134:0x0295 BREAK  A[LOOP:8: B:103:0x021d->B:214:0x021d], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01f0  */
    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onPreDraw() {
        ArrayList arrayList;
        pmx pmxVar;
        int i;
        pni pniVar;
        csq csqVar;
        csq csqVar2;
        int i2;
        int i3;
        int i4;
        int i5;
        ArrayList arrayList2;
        int i6;
        pml pmlVar;
        View view;
        pni pniVar2;
        pnh pnhVar;
        View view2;
        View view3;
        pni pniVar3;
        a();
        ArrayList arrayList3 = pnb.a;
        ViewGroup viewGroup = this.b;
        int i7 = 1;
        if (!arrayList3.remove(viewGroup)) {
            return true;
        }
        csq csqVarA = pnb.a();
        ArrayList arrayList4 = (ArrayList) csqVarA.get(viewGroup);
        if (arrayList4 != null) {
            arrayList = arrayList4.size() > 0 ? new ArrayList(arrayList4) : null;
            pmxVar = this.a;
            arrayList4.add(pmxVar);
            pmxVar.F(new pmz(this, csqVarA));
            i = 0;
            pmxVar.p(viewGroup, false);
            if (arrayList != null) {
                int size = arrayList.size();
                for (int i8 = 0; i8 < size; i8++) {
                    ((pmx) arrayList.get(i8)).w(viewGroup);
                }
            }
            pmxVar.j = new ArrayList();
            pmxVar.k = new ArrayList();
            pni pniVar4 = pmxVar.f;
            pniVar = pmxVar.g;
            csqVar = new csq(pniVar4.a);
            csqVar2 = new csq(pniVar.a);
            i2 = 0;
            while (true) {
                int[] iArr = pmxVar.i;
                if (i2 < 4) {
                    break;
                }
                int i9 = iArr[i2];
                if (i9 == i7) {
                    pniVar2 = pniVar;
                    int i10 = csqVar.d;
                    while (true) {
                        i10--;
                        if (i10 >= 0) {
                            View view4 = (View) csqVar.d(i10);
                            if (view4 != null && pmxVar.E(view4) && (pnhVar = (pnh) csqVar2.remove(view4)) != null && pmxVar.E(pnhVar.b)) {
                                pmxVar.j.add((pnh) csqVar.e(i10));
                                pmxVar.k.add(pnhVar);
                            }
                        }
                    }
                } else if (i9 == 2) {
                    pniVar2 = pniVar;
                    csq csqVar3 = pniVar4.d;
                    csq csqVar4 = pniVar2.d;
                    int i11 = csqVar3.d;
                    for (int i12 = 0; i12 < i11; i12++) {
                        View view5 = (View) csqVar3.g(i12);
                        if (view5 != null && pmxVar.E(view5) && (view2 = (View) csqVar4.get((String) csqVar3.d(i12))) != null && pmxVar.E(view2)) {
                            pnh pnhVar2 = (pnh) csqVar.get(view5);
                            pnh pnhVar3 = (pnh) csqVar2.get(view2);
                            if (pnhVar2 != null && pnhVar3 != null) {
                                pmxVar.j.add(pnhVar2);
                                pmxVar.k.add(pnhVar3);
                                csqVar.remove(view5);
                                csqVar2.remove(view2);
                            }
                        }
                    }
                } else if (i9 != 3) {
                    if (i9 == 4) {
                        ctz ctzVar = pniVar4.c;
                        ctz ctzVar2 = pniVar.c;
                        int iB = ctzVar.b();
                        int i13 = i;
                        while (i13 < iB) {
                            View view6 = (View) ctzVar.e(i13);
                            if (view6 == null || !pmxVar.E(view6)) {
                                pniVar3 = pniVar;
                            } else {
                                pniVar3 = pniVar;
                                View view7 = (View) ctzVar2.d(ctzVar.c(i13));
                                if (view7 != null && pmxVar.E(view7)) {
                                    pnh pnhVar4 = (pnh) csqVar.get(view6);
                                    pnh pnhVar5 = (pnh) csqVar2.get(view7);
                                    if (pnhVar4 != null && pnhVar5 != null) {
                                        pmxVar.j.add(pnhVar4);
                                        pmxVar.k.add(pnhVar5);
                                        csqVar.remove(view6);
                                        csqVar2.remove(view7);
                                    }
                                }
                            }
                            i13++;
                            pniVar = pniVar3;
                        }
                    }
                    pniVar2 = pniVar;
                } else {
                    SparseArray sparseArray = pniVar4.b;
                    pniVar2 = pniVar;
                    SparseArray sparseArray2 = pniVar2.b;
                    int size2 = sparseArray.size();
                    for (int i14 = 0; i14 < size2; i14++) {
                        View view8 = (View) sparseArray.valueAt(i14);
                        if (view8 != null && pmxVar.E(view8) && (view3 = (View) sparseArray2.get(sparseArray.keyAt(i14))) != null && pmxVar.E(view3)) {
                            pnh pnhVar6 = (pnh) csqVar.get(view8);
                            pnh pnhVar7 = (pnh) csqVar2.get(view3);
                            if (pnhVar6 != null && pnhVar7 != null) {
                                pmxVar.j.add(pnhVar6);
                                pmxVar.k.add(pnhVar7);
                                csqVar.remove(view8);
                                csqVar2.remove(view3);
                            }
                        }
                    }
                }
                i2++;
                pniVar = pniVar2;
                i = 0;
                i7 = 1;
            }
            for (i3 = 0; i3 < csqVar.d; i3++) {
                pnh pnhVar8 = (pnh) csqVar.g(i3);
                if (pmxVar.E(pnhVar8.b)) {
                    pmxVar.j.add(pnhVar8);
                    pmxVar.k.add(null);
                }
            }
            for (i4 = 0; i4 < csqVar2.d; i4++) {
                pnh pnhVar9 = (pnh) csqVar2.g(i4);
                if (pmxVar.E(pnhVar9.b)) {
                    pmxVar.k.add(pnhVar9);
                    pmxVar.j.add(null);
                }
            }
            csq csqVarH = pmx.h();
            i5 = csqVarH.d;
            WindowId windowId = viewGroup.getWindowId();
            arrayList2 = new ArrayList();
            while (true) {
                i5--;
                if (i5 >= 0) {
                    break;
                }
                Animator animator = (Animator) csqVarH.d(i5);
                if (animator != null && (pmlVar = (pml) csqVarH.get(animator)) != null && (view = pmlVar.a) != null && windowId.equals(pmlVar.d)) {
                    pnh pnhVar10 = pmlVar.c;
                    pnh pnhVarL = pmxVar.l(view, true);
                    pnh pnhVarK = pmxVar.k(view, true);
                    if (pnhVarL == null && pnhVarK == null) {
                        pnhVarK = (pnh) pmxVar.g.a.get(view);
                    }
                    if (pnhVarL != null || pnhVarK != null) {
                        pmx pmxVar2 = pmlVar.e;
                        if (pmxVar2.D(pnhVar10, pnhVarK)) {
                            if (pmxVar2.j().t != null) {
                                animator.cancel();
                                ArrayList arrayList5 = pmxVar2.l;
                                arrayList5.remove(animator);
                                csqVarH.e(i5);
                                if (arrayList5.size() == 0) {
                                    arrayList2.add(pmxVar2);
                                }
                            } else if (animator.isRunning() || animator.isStarted()) {
                                animator.cancel();
                            } else {
                                csqVarH.e(i5);
                            }
                        }
                    }
                }
            }
            for (i6 = 0; i6 < arrayList2.size(); i6++) {
                pmx pmxVar3 = (pmx) arrayList2.get(i6);
                pmxVar3.t(pmxVar3, pmw.c, false);
                if (!pmxVar3.n) {
                    pmxVar3.n = true;
                    pmxVar3.t(pmxVar3, pmw.b, false);
                }
            }
            pmxVar.r(viewGroup, pmxVar.f, pmxVar.g, pmxVar.j, pmxVar.k);
            if (pmxVar.t != null) {
                pmxVar.x();
            } else if (Build.VERSION.SDK_INT >= 34) {
                pmxVar.v();
                pmo pmoVar = pmxVar.t;
                long jH = pmoVar.h();
                pmx pmxVar4 = pmoVar.h;
                long j = pmoVar.a;
                long j2 = jH == 0 ? 1L : 0L;
                pmxVar4.y(j2, j);
                pmoVar.a = j2;
                pmo pmoVar2 = pmxVar.t;
                pmoVar2.b = true;
                int i15 = pmoVar2.d;
                if (i15 == 1) {
                    pmoVar2.d = 0;
                    pmoVar2.i();
                    return true;
                }
                if (i15 != 2) {
                    return true;
                }
                pmoVar2.d = 0;
                pmoVar2.j(pmoVar2.g);
                return true;
            }
            return true;
        }
        arrayList4 = new ArrayList();
        csqVarA.put(viewGroup, arrayList4);
        pmxVar = this.a;
        arrayList4.add(pmxVar);
        pmxVar.F(new pmz(this, csqVarA));
        i = 0;
        pmxVar.p(viewGroup, false);
        if (arrayList != null) {
        }
        pmxVar.j = new ArrayList();
        pmxVar.k = new ArrayList();
        pni pniVar42 = pmxVar.f;
        pniVar = pmxVar.g;
        csqVar = new csq(pniVar42.a);
        csqVar2 = new csq(pniVar.a);
        i2 = 0;
        while (true) {
            int[] iArr2 = pmxVar.i;
            if (i2 < 4) {
            }
            i2++;
            pniVar = pniVar2;
            i = 0;
            i7 = 1;
        }
        while (i3 < csqVar.d) {
        }
        while (i4 < csqVar2.d) {
        }
        csq csqVarH2 = pmx.h();
        i5 = csqVarH2.d;
        WindowId windowId2 = viewGroup.getWindowId();
        arrayList2 = new ArrayList();
        while (true) {
            i5--;
            if (i5 >= 0) {
            }
        }
        while (i6 < arrayList2.size()) {
        }
        pmxVar.r(viewGroup, pmxVar.f, pmxVar.g, pmxVar.j, pmxVar.k);
        if (pmxVar.t != null) {
        }
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        a();
        ArrayList arrayList = pnb.a;
        ViewGroup viewGroup = this.b;
        arrayList.remove(viewGroup);
        ArrayList arrayList2 = (ArrayList) pnb.a().get(viewGroup);
        if (arrayList2 != null && arrayList2.size() > 0) {
            int size = arrayList2.size();
            for (int i = 0; i < size; i++) {
                ((pmx) arrayList2.get(i)).w(viewGroup);
            }
        }
        this.a.q(true);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
    }
}
