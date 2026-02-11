package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class ecuw {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r7v1, resolved type: E */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x012c A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean a(int i, expq expqVar, ecqp ecqpVar) {
        ekgb ekgbVarG;
        if (i >= expqVar.g.size()) {
            return false;
        }
        exqd exqdVar = (exqd) expqVar.g.get(i);
        if (!exqdVar.j) {
            return true;
        }
        int i2 = ekgb.d;
        ekfw ekfwVar = new ekfw();
        int iA = exqc.a(exqdVar.i);
        if (iA == 0) {
            iA = 1;
        }
        int i3 = iA - 2;
        if (i3 == 1) {
            exnl exnlVar = (exqdVar.c == 4 ? (exqz) exqdVar.d : exqz.a).c;
            if (exnlVar == null) {
                exnlVar = exnl.a;
            }
            for (exnj exnjVar : exnlVar.b) {
                if (exnjVar.f) {
                    ekfwVar.h(Integer.valueOf(exnjVar.d));
                }
            }
        } else {
            if (i3 != 2) {
                if (i3 == 3) {
                    ekgbVarG = ekgb.n((exqdVar.c == 6 ? (exqi) exqdVar.d : exqi.a).d);
                }
                if (!ekgbVarG.isEmpty()) {
                    return false;
                }
                ArrayList arrayList = new ArrayList();
                exoz exozVar = ecqpVar.a;
                int i4 = exozVar.b;
                int iA2 = exom.a(i4);
                if (iA2 == 0) {
                    throw null;
                }
                int i5 = iA2 - 1;
                if (i5 == 0) {
                    exow exowVar = (i4 == 2 ? (exoy) exozVar.c : exoy.a).c;
                    if (exowVar == null) {
                        exowVar = exow.a;
                    }
                    arrayList.add(Integer.valueOf(exowVar.c));
                } else if (i5 == 1) {
                    Iterator<E> it = (i4 == 3 ? (exop) exozVar.c : exop.a).b.iterator();
                    while (it.hasNext()) {
                        arrayList.add(Integer.valueOf(((exow) it.next()).c));
                    }
                } else if (i5 == 2) {
                    exow exowVar2 = (i4 == 4 ? (exot) exozVar.c : exot.a).c;
                    if (exowVar2 == null) {
                        exowVar2 = exow.a;
                    }
                    arrayList.add(Integer.valueOf(exowVar2.c));
                }
                return !Collections.disjoint(arrayList, ekgbVarG);
            }
            exnl exnlVar2 = (exqdVar.c == 5 ? (expm) exqdVar.d : expm.a).c;
            if (exnlVar2 == null) {
                exnlVar2 = exnl.a;
            }
            for (exnj exnjVar2 : exnlVar2.b) {
                if (exnjVar2.f) {
                    ekfwVar.h(Integer.valueOf(exnjVar2.d));
                }
            }
        }
        ekgbVarG = ekfwVar.g();
        if (!ekgbVarG.isEmpty()) {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static boolean b(boolean z, expq expqVar, ecqp ecqpVar) {
        ecsj ecsjVar = ecrz.c;
        return ecrz.b(fbmc.a.get().a(ecrz.b)) && z && !a(0, expqVar, ecqpVar);
    }
}
