package defpackage;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Objects;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class fq implements fm {
    final /* synthetic */ fr a;
    private final String b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fq(fr frVar, String str) {
        this.a = frVar;
        this.b = str;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00a7  */
    @Override // defpackage.fm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean h(ArrayList arrayList, ArrayList arrayList2) {
        String strConcat;
        int i;
        int i2;
        fr frVar = this.a;
        String str = this.b;
        char c = 65535;
        int iA = frVar.a(str, -1, true);
        int i3 = 0;
        if (iA < 0) {
            return false;
        }
        for (int i4 = iA; i4 < frVar.c.size(); i4++) {
            cg cgVar = (cg) frVar.c.get(i4);
            if (!cgVar.t) {
                frVar.X(new IllegalArgumentException("saveBackStack(\"" + str + "\") included FragmentTransactions must use setReorderingAllowed(true) to ensure that the back stack can be restored as an atomic operation. Found " + cgVar + " that did not use setReorderingAllowed(true)."));
            }
        }
        HashSet hashSet = new HashSet();
        int i5 = iA;
        while (i5 < frVar.c.size()) {
            cg cgVar2 = (cg) frVar.c.get(i5);
            HashSet hashSet2 = new HashSet();
            HashSet hashSet3 = new HashSet();
            ArrayList arrayList3 = cgVar2.e;
            int size = arrayList3.size();
            int i6 = i3;
            while (i6 < size) {
                char c2 = c;
                gf gfVar = (gf) arrayList3.get(i6);
                ea eaVar = gfVar.b;
                if (eaVar == null) {
                    i = i5;
                } else {
                    if (gfVar.c) {
                        int i7 = gfVar.a;
                        i = i5;
                        if (i7 == 1 || i7 == 2 || i7 == 8) {
                        }
                        i2 = gfVar.a;
                        if (i2 != 1 || i2 == 2) {
                            hashSet3.add(eaVar);
                        }
                    } else {
                        i = i5;
                    }
                    hashSet.add(eaVar);
                    hashSet2.add(eaVar);
                    i2 = gfVar.a;
                    if (i2 != 1) {
                        hashSet3.add(eaVar);
                    }
                }
                i6++;
                c = c2;
                i5 = i;
            }
            char c3 = c;
            int i8 = i5;
            hashSet2.removeAll(hashSet3);
            if (!hashSet2.isEmpty()) {
                StringBuilder sb = new StringBuilder("saveBackStack(\"");
                sb.append(str);
                sb.append("\") must be self contained and not reference fragments from non-saved FragmentTransactions. Found reference to fragment");
                if (hashSet2.size() == 1) {
                    Object next = hashSet2.iterator().next();
                    Objects.toString(next);
                    strConcat = " ".concat(String.valueOf(next));
                } else {
                    hashSet2.toString();
                    strConcat = "s ".concat(hashSet2.toString());
                }
                sb.append(strConcat);
                sb.append(" in ");
                sb.append(cgVar2);
                sb.append(" that were previously added to the FragmentManager through a separate FragmentTransaction.");
                frVar.X(new IllegalArgumentException(sb.toString()));
            }
            i5 = i8 + 1;
            c = c3;
            i3 = 0;
        }
        ArrayDeque arrayDeque = new ArrayDeque(hashSet);
        while (!arrayDeque.isEmpty()) {
            ea eaVar2 = (ea) arrayDeque.removeFirst();
            if (eaVar2.K) {
                StringBuilder sb2 = new StringBuilder("saveBackStack(\"");
                sb2.append(str);
                sb2.append("\") must not contain retained fragments. Found ");
                sb2.append(true != hashSet.contains(eaVar2) ? "retained child " : "direct reference to retained ");
                sb2.append("fragment ");
                sb2.append(eaVar2);
                frVar.X(new IllegalArgumentException(sb2.toString()));
            }
            for (ea eaVar3 : eaVar2.D.b.f()) {
                if (eaVar3 != null) {
                    arrayDeque.addLast(eaVar3);
                }
            }
        }
        ArrayList arrayList4 = new ArrayList();
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            arrayList4.add(((ea) it.next()).l);
        }
        ArrayList arrayList5 = new ArrayList(frVar.c.size() - iA);
        for (int i9 = iA; i9 < frVar.c.size(); i9++) {
            arrayList5.add(null);
        }
        ck ckVar = new ck(arrayList4, arrayList5);
        for (int size2 = frVar.c.size() - 1; size2 >= iA; size2--) {
            cg cgVar3 = (cg) frVar.c.remove(size2);
            cg cgVar4 = new cg(cgVar3);
            cgVar4.b();
            arrayList5.set(size2 - iA, new ci(cgVar4));
            cgVar3.d = true;
            arrayList.add(cgVar3);
            arrayList2.add(true);
        }
        frVar.j.put(str, ckVar);
        return true;
    }
}
