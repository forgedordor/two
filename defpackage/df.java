package defpackage;

import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* compiled from: PG */
/* loaded from: classes.dex */
final class df extends hd {
    public final List a;
    public final hi b;
    public final hi c;
    public final gp d;
    public final csq e;
    public Object f;
    public boolean g;
    private final Object j;
    private final ArrayList k;
    private final ArrayList l;
    private final csq m;
    private final ArrayList n;
    private final ArrayList o;
    private final csq p;
    private final lac q = new lac();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public df(List list, hi hiVar, hi hiVar2, gp gpVar, Object obj, ArrayList arrayList, ArrayList arrayList2, csq csqVar, ArrayList arrayList3, ArrayList arrayList4, csq csqVar2, csq csqVar3) {
        this.a = list;
        this.b = hiVar;
        this.c = hiVar2;
        this.d = gpVar;
        this.j = obj;
        this.k = arrayList;
        this.l = arrayList2;
        this.m = csqVar;
        this.n = arrayList3;
        this.o = arrayList4;
        this.p = csqVar2;
        this.e = csqVar3;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final fcti g(ViewGroup viewGroup, hi hiVar, hi hiVar2) {
        Object obj;
        final ArrayList arrayList;
        Object obj2;
        hi hiVar3 = hiVar;
        View view = new View(viewGroup.getContext());
        final Rect rect = new Rect();
        List list = this.a;
        Iterator it = list.iterator();
        boolean z = false;
        View view2 = null;
        while (it.hasNext()) {
            if (((dg) it.next()).c() && hiVar2 != null && hiVar3 != null && !this.m.isEmpty() && (obj2 = this.j) != null) {
                csq csqVar = this.p;
                gp gpVar = gh.a;
                ldq.b(viewGroup, new Runnable() { // from class: cw
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.lang.Runnable
                    public final void run() {
                        gp gpVar2 = gh.a;
                    }
                });
                ArrayList arrayList2 = this.k;
                arrayList2.addAll(csqVar.values());
                ArrayList arrayList3 = this.o;
                if (!arrayList3.isEmpty()) {
                    Object obj3 = arrayList3.get(0);
                    obj3.getClass();
                    view2 = (View) csqVar.get((String) obj3);
                    this.d.i(obj2, view2);
                }
                ArrayList arrayList4 = this.l;
                csq csqVar2 = this.e;
                arrayList4.addAll(csqVar2.values());
                ArrayList arrayList5 = this.n;
                if (!arrayList5.isEmpty()) {
                    Object obj4 = arrayList5.get(0);
                    obj4.getClass();
                    final View view3 = (View) csqVar2.get((String) obj4);
                    if (view3 != null) {
                        ldq.b(viewGroup, new Runnable() { // from class: cx
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.lang.Runnable
                            public final void run() {
                                gp.y(view3, rect);
                            }
                        });
                        z = true;
                    }
                }
                gp gpVar2 = this.d;
                gpVar2.j(obj2, view, arrayList2);
                gpVar2.p(obj2, null, null, obj2, arrayList4);
            }
        }
        ArrayList arrayList6 = new ArrayList();
        Iterator it2 = list.iterator();
        Object objO = null;
        while (it2.hasNext()) {
            dg dgVar = (dg) it2.next();
            hi hiVar4 = dgVar.a;
            gp gpVar3 = this.d;
            Object objA = gpVar3.a(dgVar.b);
            if (objA != null) {
                Iterator it3 = it2;
                ArrayList arrayList7 = new ArrayList();
                boolean z2 = z;
                ea eaVar = hiVar4.a;
                Object obj5 = objO;
                View view4 = eaVar.Q;
                view4.getClass();
                h(arrayList7, view4);
                if (this.j != null && (hiVar4 == hiVar2 || hiVar4 == hiVar3)) {
                    if (hiVar4 == hiVar2) {
                        arrayList7.removeAll(fcva.av(this.k));
                    } else {
                        arrayList7.removeAll(fcva.av(this.l));
                    }
                }
                if (arrayList7.isEmpty()) {
                    gpVar3.c(objA, view);
                    arrayList = arrayList7;
                    obj = objA;
                } else {
                    gpVar3.d(objA, arrayList7);
                    gpVar3.p(objA, objA, arrayList7, null, null);
                    obj = objA;
                    arrayList = arrayList7;
                    if (hiVar4.h == 3) {
                        hiVar4.g();
                        ArrayList arrayList8 = new ArrayList(arrayList);
                        arrayList8.remove(eaVar.Q);
                        gpVar3.g(obj, eaVar.Q, arrayList8);
                        ldq.b(viewGroup, new Runnable() { // from class: cy
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.lang.Runnable
                            public final void run() {
                                gh.a(arrayList, 4);
                            }
                        });
                    }
                }
                if (hiVar4.h == 2) {
                    arrayList6.addAll(arrayList);
                    if (z2) {
                        gpVar3.h(obj, rect);
                    }
                    if (fr.ad(2)) {
                        Objects.toString(obj);
                        Log.v("FragmentManager", "Entering Transition: ".concat(obj.toString()));
                        Log.v("FragmentManager", ">>>>> EnteringViews <<<<<");
                        Iterator it4 = arrayList.iterator();
                        it4.getClass();
                        while (it4.hasNext()) {
                            Object next = it4.next();
                            next.getClass();
                            View view5 = (View) next;
                            Objects.toString(view5);
                            Log.v("FragmentManager", "View: ".concat(view5.toString()));
                        }
                    }
                } else {
                    gpVar3.i(obj, view2);
                    if (fr.ad(2)) {
                        Objects.toString(obj);
                        Log.v("FragmentManager", "Exiting Transition: ".concat(obj.toString()));
                        Log.v("FragmentManager", ">>>>> ExitingViews <<<<<");
                        Iterator it5 = arrayList.iterator();
                        it5.getClass();
                        while (it5.hasNext()) {
                            Object next2 = it5.next();
                            next2.getClass();
                            View view6 = (View) next2;
                            Objects.toString(view6);
                            Log.v("FragmentManager", "View: ".concat(view6.toString()));
                        }
                    }
                }
                boolean z3 = dgVar.c;
                objO = gpVar3.o(obj5, obj);
                hiVar3 = hiVar;
                it2 = it3;
                z = z2;
            } else {
                hiVar3 = hiVar;
            }
        }
        Object objR = this.d.r(objO, this.j);
        if (fr.ad(2)) {
            Log.v("FragmentManager", a.i(viewGroup, objR, "Final merged transition: ", " for container "));
        }
        return new fcti(arrayList6, objR);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void h(ArrayList arrayList, View view) {
        if (!(view instanceof ViewGroup)) {
            if (arrayList.contains(view)) {
                return;
            }
            arrayList.add(view);
            return;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int i = lfc.a;
        if (viewGroup.isTransitionGroup()) {
            if (arrayList.contains(view)) {
                return;
            }
            arrayList.add(view);
            return;
        }
        int childCount = viewGroup.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = viewGroup.getChildAt(i2);
            if (childAt.getVisibility() == 0) {
                childAt.getClass();
                h(arrayList, childAt);
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void i(ArrayList arrayList, ViewGroup viewGroup, fdae fdaeVar) {
        gh.a(arrayList, 4);
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = this.l;
        int size = arrayList3.size();
        for (int i = 0; i < size; i++) {
            View view = (View) arrayList3.get(i);
            int[] iArr = ley.a;
            arrayList2.add(len.f(view));
            len.l(view, null);
        }
        if (fr.ad(2)) {
            Log.v("FragmentManager", ">>>>> Beginning transition <<<<<");
            Log.v("FragmentManager", ">>>>> SharedElementFirstOutViews <<<<<");
            Iterator it = this.k.iterator();
            it.getClass();
            while (it.hasNext()) {
                Object next = it.next();
                next.getClass();
                View view2 = (View) next;
                StringBuilder sb = new StringBuilder("View: ");
                sb.append(view2);
                sb.append(" Name: ");
                int[] iArr2 = ley.a;
                sb.append(len.f(view2));
                Log.v("FragmentManager", sb.toString());
            }
            Log.v("FragmentManager", ">>>>> SharedElementLastInViews <<<<<");
            Iterator it2 = arrayList3.iterator();
            it2.getClass();
            while (it2.hasNext()) {
                Object next2 = it2.next();
                next2.getClass();
                View view3 = (View) next2;
                StringBuilder sb2 = new StringBuilder("View: ");
                sb2.append(view3);
                sb2.append(" Name: ");
                int[] iArr3 = ley.a;
                sb2.append(len.f(view3));
                Log.v("FragmentManager", sb2.toString());
            }
        }
        fdaeVar.invoke();
        gp gpVar = this.d;
        ArrayList arrayList4 = this.k;
        csq csqVar = this.m;
        int size2 = arrayList3.size();
        ArrayList arrayList5 = new ArrayList();
        for (int i2 = 0; i2 < size2; i2++) {
            View view4 = (View) arrayList4.get(i2);
            int[] iArr4 = ley.a;
            String strF = len.f(view4);
            arrayList5.add(strF);
            if (strF != null) {
                len.l(view4, null);
                String str = (String) csqVar.get(strF);
                int i3 = 0;
                while (true) {
                    if (i3 >= size2) {
                        break;
                    }
                    if (str.equals(arrayList2.get(i3))) {
                        len.l((View) arrayList3.get(i3), strF);
                        break;
                    }
                    i3++;
                }
            }
        }
        ldq.b(viewGroup, new go(size2, arrayList3, arrayList2, arrayList4, arrayList5));
        gh.a(arrayList, 0);
        gpVar.k(this.j, arrayList4, arrayList3);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.hd
    public final void a(ViewGroup viewGroup) {
        this.q.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.hd
    public final void b(final ViewGroup viewGroup) {
        if (!viewGroup.isLaidOut() || this.g) {
            Iterator it = this.a.iterator();
            while (it.hasNext()) {
                hi hiVar = ((dg) it.next()).a;
                if (fr.ad(2)) {
                    if (this.g) {
                        Objects.toString(hiVar);
                        Log.v("FragmentManager", "SpecialEffectsController: TransitionSeekController was not created. Completing operation ".concat(hiVar.toString()));
                    } else {
                        Log.v("FragmentManager", a.i(hiVar, viewGroup, "SpecialEffectsController: Container ", " has not been laid out. Completing operation "));
                    }
                }
                hiVar.f(this);
            }
            this.g = false;
            return;
        }
        Object obj = this.f;
        if (obj != null) {
            this.d.t(obj);
            if (fr.ad(2)) {
                Log.v("FragmentManager", "Ending execution of operations from " + this.b + " to " + this.c);
                return;
            }
            return;
        }
        hi hiVar2 = this.c;
        hi hiVar3 = this.b;
        fcti fctiVarG = g(viewGroup, hiVar2, hiVar3);
        Object obj2 = fctiVarG.a;
        final Object obj3 = fctiVarG.b;
        List list = this.a;
        ArrayList arrayList = (ArrayList) obj2;
        ArrayList<hi> arrayList2 = new ArrayList(fcva.p(list, 10));
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            arrayList2.add(((dg) it2.next()).a);
        }
        for (final hi hiVar4 : arrayList2) {
            gp gpVar = this.d;
            ea eaVar = hiVar4.a;
            gpVar.q(obj3, this.q, new Runnable() { // from class: cz
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.lang.Runnable
                public final void run() {
                    hi hiVar5 = hiVar4;
                    if (fr.ad(2)) {
                        Log.v("FragmentManager", a.h(hiVar5, "Transition for operation ", " has completed"));
                    }
                    hiVar5.f(this);
                }
            });
        }
        i(arrayList, viewGroup, new fdae() { // from class: da
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() {
                this.a.d.e(viewGroup, obj3);
                return fctx.a;
            }
        });
        if (fr.ad(2)) {
            Log.v("FragmentManager", a.i(hiVar2, hiVar3, "Completed executing operations from ", " to "));
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.hd
    public final void c(final ViewGroup viewGroup) {
        Object obj;
        if (!viewGroup.isLaidOut()) {
            Iterator it = this.a.iterator();
            while (it.hasNext()) {
                hi hiVar = ((dg) it.next()).a;
                if (fr.ad(2)) {
                    Log.v("FragmentManager", a.i(hiVar, viewGroup, "SpecialEffectsController: Container ", " has not been laid out. Skipping onStart for operation "));
                }
            }
            return;
        }
        if (f() && (obj = this.j) != null && !d()) {
            Log.i("FragmentManager", "Ignoring shared elements transition " + obj + " between " + this.b + " and " + this.c + " as neither fragment has set a Transition. In order to run a SharedElementTransition, you must also set either an enter or exit transition on a fragment involved in the transaction. The sharedElementTransition will run after the back gesture has been committed.");
        }
        if (d() && f()) {
            final fdci fdciVar = new fdci();
            fcti fctiVarG = g(viewGroup, this.c, this.b);
            Object obj2 = fctiVarG.a;
            final Object obj3 = fctiVarG.b;
            List list = this.a;
            ArrayList arrayList = (ArrayList) obj2;
            ArrayList<hi> arrayList2 = new ArrayList(fcva.p(list, 10));
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                arrayList2.add(((dg) it2.next()).a);
            }
            for (final hi hiVar2 : arrayList2) {
                Runnable runnable = new Runnable() { // from class: db
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.lang.Runnable
                    public final void run() {
                        fdae fdaeVar = (fdae) fdciVar.a;
                        if (fdaeVar != null) {
                            fdaeVar.invoke();
                        }
                    }
                };
                gp gpVar = this.d;
                ea eaVar = hiVar2.a;
                gpVar.z(obj3, this.q, runnable, new Runnable() { // from class: dc
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.lang.Runnable
                    public final void run() {
                        hi hiVar3 = hiVar2;
                        if (fr.ad(2)) {
                            Log.v("FragmentManager", a.h(hiVar3, "Transition for operation ", " has completed"));
                        }
                        hiVar3.f(this);
                    }
                });
            }
            i(arrayList, viewGroup, new fdae() { // from class: dd
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdae
                public final Object invoke() {
                    if (fr.ad(2)) {
                        Log.v("FragmentManager", "Attempting to create TransitionSeekController");
                    }
                    final Object obj4 = obj3;
                    final ViewGroup viewGroup2 = viewGroup;
                    final df dfVar = this.a;
                    dfVar.f = dfVar.d.s(viewGroup2, obj4);
                    if (dfVar.f == null) {
                        if (fr.ad(2)) {
                            Log.v("FragmentManager", "TransitionSeekController was not created.");
                        }
                        dfVar.g = true;
                        return fctx.a;
                    }
                    fdciVar.a = new fdae() { // from class: cu
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        /* JADX WARN: Removed duplicated region for block: B:16:0x0053  */
                        @Override // defpackage.fdae
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        public final Object invoke() {
                            final df dfVar2 = dfVar;
                            List list2 = dfVar2.a;
                            if (list2.isEmpty()) {
                                if (fr.ad(2)) {
                                    Log.v("FragmentManager", "Animating to start");
                                }
                                final ViewGroup viewGroup3 = viewGroup2;
                                gp gpVar2 = dfVar2.d;
                                Object obj5 = dfVar2.f;
                                obj5.getClass();
                                gpVar2.u(obj5, new Runnable() { // from class: de
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        Iterator it3 = dfVar2.a.iterator();
                                        while (it3.hasNext()) {
                                            hi hiVar3 = ((dg) it3.next()).a;
                                            View view = hiVar3.a.Q;
                                            if (view != null) {
                                                hh.b(hiVar3.h, view, viewGroup3);
                                            }
                                        }
                                    }
                                });
                            } else {
                                Iterator it3 = list2.iterator();
                                while (it3.hasNext()) {
                                    if (!((dg) it3.next()).a.d) {
                                        if (fr.ad(2)) {
                                            Log.v("FragmentManager", "Completing animating immediately");
                                        }
                                        Object obj6 = obj4;
                                        lac lacVar = new lac();
                                        gp gpVar3 = dfVar2.d;
                                        hi hiVar3 = ((dg) list2.get(0)).a;
                                        gpVar3.q(obj6, lacVar, new Runnable() { // from class: cv
                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                if (fr.ad(2)) {
                                                    Log.v("FragmentManager", "Transition for all operations has completed");
                                                }
                                                df dfVar3 = dfVar2;
                                                Iterator it4 = dfVar3.a.iterator();
                                                while (it4.hasNext()) {
                                                    ((dg) it4.next()).a.f(dfVar3);
                                                }
                                            }
                                        });
                                        lacVar.a();
                                    }
                                }
                                if (fr.ad(2)) {
                                }
                                final ViewGroup viewGroup32 = viewGroup2;
                                gp gpVar22 = dfVar2.d;
                                Object obj52 = dfVar2.f;
                                obj52.getClass();
                                gpVar22.u(obj52, new Runnable() { // from class: de
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        Iterator it32 = dfVar2.a.iterator();
                                        while (it32.hasNext()) {
                                            hi hiVar32 = ((dg) it32.next()).a;
                                            View view = hiVar32.a.Q;
                                            if (view != null) {
                                                hh.b(hiVar32.h, view, viewGroup32);
                                            }
                                        }
                                    }
                                });
                            }
                            return fctx.a;
                        }
                    };
                    if (fr.ad(2)) {
                        Log.v("FragmentManager", "Started executing operations from " + dfVar.b + " to " + dfVar.c);
                    }
                    return fctx.a;
                }
            });
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.hd
    public final boolean d() {
        Object obj;
        gp gpVar = this.d;
        if (!gpVar.m()) {
            return false;
        }
        List<dg> list = this.a;
        if (!list.isEmpty()) {
            for (dg dgVar : list) {
                if (Build.VERSION.SDK_INT < 34 || (obj = dgVar.b) == null || !gpVar.n(obj)) {
                    return false;
                }
            }
        }
        Object obj2 = this.j;
        return obj2 == null || gpVar.n(obj2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.hd
    public final void e(aao aaoVar) {
        Object obj = this.f;
        if (obj != null) {
            this.d.w(obj, aaoVar.b);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean f() {
        List list = this.a;
        if (list.isEmpty()) {
            return true;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (!((dg) it.next()).a.a.t) {
                return false;
            }
        }
        return true;
    }
}
