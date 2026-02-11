package defpackage;

import android.content.Context;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Objects;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class dh extends hj {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dh(ViewGroup viewGroup) {
        super(viewGroup);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void k(Map map, View view) {
        int[] iArr = ley.a;
        String strF = len.f(view);
        if (strF != null) {
            map.put(strF, view);
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = viewGroup.getChildAt(i);
                if (childAt.getVisibility() == 0) {
                    childAt.getClass();
                    k(map, childAt);
                }
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final void l(csq csqVar, final Collection collection) {
        fcvh.w(csqVar.entrySet(), new fdap() { // from class: cm
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj) {
                Map.Entry entry = (Map.Entry) obj;
                entry.getClass();
                View view = (View) entry.getValue();
                int[] iArr = ley.a;
                return Boolean.valueOf(fcva.az(collection, len.f(view)));
            }
        }, false);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:178:0x0063 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:134:0x03c9 A[LOOP:17: B:132:0x03c3->B:134:0x03c9, LOOP_END] */
    /* JADX WARN: Type inference failed for: r29v0, types: [dh, hj] */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v22, types: [java.lang.Object] */
    @Override // defpackage.hj
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(List list, boolean z) {
        Object next;
        hi hiVarPrevious;
        boolean z2;
        int i;
        ArrayList<cq> arrayList;
        Iterator it;
        if (fr.ad(2)) {
            Log.v("FragmentManager", "Collecting Effects");
        }
        Iterator it2 = list.iterator();
        while (true) {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
            hi hiVar = (hi) next;
            View view = hiVar.a.Q;
            view.getClass();
            if (hg.b(view) == 2 && hiVar.h != 2) {
                break;
            }
        }
        hi hiVar2 = (hi) next;
        ListIterator listIterator = list.listIterator(list.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                hiVarPrevious = 0;
                break;
            }
            hiVarPrevious = listIterator.previous();
            hi hiVar3 = (hi) hiVarPrevious;
            View view2 = hiVar3.a.Q;
            view2.getClass();
            if (hg.b(view2) != 2 && hiVar3.h == 2) {
                break;
            }
        }
        hi hiVar4 = hiVarPrevious;
        if (fr.ad(2)) {
            Log.v("FragmentManager", a.i(hiVar4, hiVar2, "Executing operations from ", " to "));
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ea eaVar = ((hi) fcva.S(list)).a;
        Iterator it3 = list.iterator();
        while (it3.hasNext()) {
            dv dvVar = ((hi) it3.next()).a.T;
            dv dvVar2 = eaVar.T;
            dvVar.b = dvVar2.b;
            dvVar.c = dvVar2.c;
            dvVar.d = dvVar2.d;
            dvVar.e = dvVar2.e;
        }
        Iterator it4 = list.iterator();
        while (true) {
            z2 = false;
            if (!it4.hasNext()) {
                break;
            }
            final hi hiVar5 = (hi) it4.next();
            arrayList2.add(new cq(hiVar5, z));
            arrayList3.add(new dg(hiVar5, z, !z ? hiVar5 != hiVar4 : hiVar5 != hiVar2));
            hiVar5.c(new Runnable() { // from class: cl
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.e(hiVar5);
                }
            });
        }
        ArrayList arrayList4 = new ArrayList();
        for (Object obj : arrayList3) {
            if (!((dg) obj).b()) {
                arrayList4.add(obj);
            }
        }
        ArrayList<dg> arrayList5 = new ArrayList();
        for (Object obj2 : arrayList4) {
            if (((dg) obj2).a() != null) {
                arrayList5.add(obj2);
            }
        }
        gp gpVar = null;
        for (dg dgVar : arrayList5) {
            gp gpVarA = dgVar.a();
            if (gpVar != null && gpVarA != gpVar) {
                throw new IllegalArgumentException("Mixing framework transitions and AndroidX transitions is not allowed. Fragment " + dgVar.a.a + " returned Transition " + dgVar.b + " which uses a different Transition type than other Fragments.");
            }
            gpVar = gpVarA;
        }
        if (gpVar == null) {
            i = 2;
            arrayList = arrayList2;
        } else {
            ArrayList arrayList6 = new ArrayList();
            ArrayList arrayList7 = new ArrayList();
            csq csqVar = new csq();
            ArrayList arrayList8 = new ArrayList();
            ArrayList arrayList9 = new ArrayList();
            csq csqVar2 = new csq();
            i = 2;
            csq csqVar3 = new csq();
            ArrayList arrayList10 = arrayList9;
            Object objB = null;
            for (dg dgVar2 : arrayList5) {
                if (!dgVar2.c() || hiVar2 == null || hiVar4 == null) {
                    arrayList5 = arrayList5;
                    gpVar = gpVar;
                    arrayList2 = arrayList2;
                    arrayList6 = arrayList6;
                    arrayList7 = arrayList7;
                } else {
                    objB = gpVar.b(gpVar.a(dgVar2.d));
                    ea eaVar2 = hiVar4.a;
                    ea eaVar3 = hiVar2.a;
                    ArrayList arrayListAa = eaVar2.aa();
                    ArrayList arrayList11 = arrayList2;
                    ArrayList arrayListAa2 = eaVar3.aa();
                    ArrayList arrayList12 = arrayList5;
                    ArrayList arrayListAb = eaVar3.ab();
                    gp gpVar2 = gpVar;
                    int size = arrayListAb.size();
                    ArrayList arrayList13 = arrayList6;
                    ArrayList arrayList14 = arrayList7;
                    int i2 = 0;
                    while (i2 < size) {
                        int i3 = size;
                        int iIndexOf = arrayListAa.indexOf(arrayListAb.get(i2));
                        if (iIndexOf != -1) {
                            arrayListAa.set(iIndexOf, arrayListAa2.get(i2));
                        }
                        i2++;
                        size = i3;
                    }
                    ArrayList arrayListAb2 = eaVar2.ab();
                    fcti fctiVar = !z ? new fcti(null, null) : new fcti(null, null);
                    Object obj3 = fctiVar.b;
                    kxe kxeVar = (kxe) fctiVar.a;
                    kxe kxeVar2 = (kxe) obj3;
                    int size2 = arrayListAa.size();
                    int i4 = 0;
                    while (i4 < size2) {
                        Object obj4 = arrayListAa.get(i4);
                        obj4.getClass();
                        kxe kxeVar3 = kxeVar;
                        String str = (String) obj4;
                        Object obj5 = arrayListAb2.get(i4);
                        obj5.getClass();
                        csqVar.put(str, (String) obj5);
                        i4++;
                        kxeVar = kxeVar3;
                        kxeVar2 = kxeVar2;
                    }
                    kxe kxeVar4 = kxeVar;
                    kxe kxeVar5 = kxeVar2;
                    if (fr.ad(2)) {
                        Log.v("FragmentManager", ">>> entering view names <<<");
                        Iterator it5 = arrayListAb2.iterator();
                        it5.getClass();
                        while (it5.hasNext()) {
                            Log.v("FragmentManager", "Name: ".concat(String.valueOf((String) it5.next())));
                        }
                        Log.v("FragmentManager", ">>> exiting view names <<<");
                        Iterator it6 = arrayListAa.iterator();
                        it6.getClass();
                        while (it6.hasNext()) {
                            Log.v("FragmentManager", "Name: ".concat(String.valueOf((String) it6.next())));
                        }
                    }
                    View view3 = eaVar3.Q;
                    view3.getClass();
                    k(csqVar2, view3);
                    csqVar2.a(arrayListAa);
                    if (kxeVar4 != null) {
                        if (fr.ad(2)) {
                            Objects.toString(hiVar2);
                            Log.v("FragmentManager", "Executing exit callback for operation ".concat(hiVar2.toString()));
                        }
                        throw null;
                    }
                    csqVar.a(csqVar2.keySet());
                    View view4 = eaVar2.Q;
                    view4.getClass();
                    k(csqVar3, view4);
                    csqVar3.a(arrayListAb2);
                    csqVar3.a(csqVar.values());
                    if (kxeVar5 != null) {
                        if (fr.ad(2)) {
                            Objects.toString(hiVar4);
                            Log.v("FragmentManager", "Executing enter callback for operation ".concat(hiVar4.toString()));
                        }
                        throw null;
                    }
                    gp gpVar3 = gh.a;
                    for (int i5 = csqVar.d - 1; i5 >= 0; i5--) {
                        if (!csqVar3.containsKey((String) csqVar.g(i5))) {
                            csqVar.e(i5);
                        }
                    }
                    l(csqVar2, csqVar.keySet());
                    l(csqVar3, csqVar.values());
                    if (csqVar.isEmpty()) {
                        Log.i("FragmentManager", "Ignoring shared elements transition " + objB + " between " + hiVar2 + " and " + hiVar4 + " as there are no matching elements in both the entering and exiting fragment. In order to run a SharedElementTransition, both fragments involved must have the element.");
                        arrayList13.clear();
                        arrayList14.clear();
                        arrayList5 = arrayList12;
                        arrayList10 = arrayListAa;
                        arrayList8 = arrayListAb2;
                        gpVar = gpVar2;
                        objB = null;
                    } else {
                        arrayList5 = arrayList12;
                        arrayList10 = arrayListAa;
                        arrayList8 = arrayListAb2;
                        gpVar = gpVar2;
                    }
                    arrayList2 = arrayList11;
                    arrayList6 = arrayList13;
                    arrayList7 = arrayList14;
                }
            }
            arrayList = arrayList2;
            ArrayList arrayList15 = arrayList5;
            gp gpVar4 = gpVar;
            ArrayList arrayList16 = arrayList6;
            ArrayList arrayList17 = arrayList7;
            if (objB != null) {
                df dfVar = new df(arrayList15, hiVar2, hiVar4, gpVar4, objB, arrayList16, arrayList17, csqVar, arrayList8, arrayList10, csqVar2, csqVar3);
                it = arrayList15.iterator();
                while (it.hasNext()) {
                    ((dg) it.next()).a.d(dfVar);
                }
            } else if (!arrayList15.isEmpty()) {
                Iterator it7 = arrayList15.iterator();
                while (it7.hasNext()) {
                    if (((dg) it7.next()).b != null) {
                        df dfVar2 = new df(arrayList15, hiVar2, hiVar4, gpVar4, objB, arrayList16, arrayList17, csqVar, arrayList8, arrayList10, csqVar2, csqVar3);
                        it = arrayList15.iterator();
                        while (it.hasNext()) {
                        }
                    }
                }
            }
        }
        ArrayList<cq> arrayList18 = new ArrayList();
        ArrayList arrayList19 = new ArrayList();
        Iterator it8 = arrayList.iterator();
        while (it8.hasNext()) {
            fcva.y(arrayList19, ((cq) it8.next()).a.g);
        }
        boolean zIsEmpty = arrayList19.isEmpty();
        for (cq cqVar : arrayList) {
            ViewGroup viewGroup = this.a;
            hi hiVar6 = cqVar.a;
            Context context = viewGroup.getContext();
            context.getClass();
            eh ehVarA = cqVar.a(context);
            if (ehVarA != null) {
                if (ehVarA.b == null) {
                    arrayList18.add(cqVar);
                } else {
                    ea eaVar4 = hiVar6.a;
                    if (hiVar6.g.isEmpty()) {
                        if (hiVar6.h == 3) {
                            hiVar6.g();
                        }
                        hiVar6.d(new cs(cqVar));
                        z2 = true;
                    } else if (fr.ad(i)) {
                        Log.v("FragmentManager", a.h(eaVar4, "Ignoring Animator set on ", " as this Fragment was involved in a Transition."));
                    }
                }
            }
        }
        for (cq cqVar2 : arrayList18) {
            hi hiVar7 = cqVar2.a;
            ea eaVar5 = hiVar7.a;
            if (zIsEmpty) {
                if (!z2) {
                    hiVar7.d(new cp(cqVar2));
                } else if (fr.ad(i)) {
                    Log.v("FragmentManager", a.h(eaVar5, "Ignoring Animation set on ", " as Animations cannot run alongside Animators."));
                }
            } else if (fr.ad(i)) {
                Log.v("FragmentManager", a.h(eaVar5, "Ignoring Animation set on ", " as Animations cannot run alongside Transitions."));
            }
        }
    }
}
