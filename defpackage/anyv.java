package defpackage;

import com.google.android.apps.messaging.shared.api.messaging.recipient.ResolvedRecipient;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class anyv {
    static final /* synthetic */ anyv a = new anyv();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private anyv() {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0058, code lost:
    
        if (r10 != r1) goto L18;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r2v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v9, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v13, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v10, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Type inference failed for: r9v8 */
    /* JADX WARN: Type inference failed for: r9v9, types: [java.lang.Object] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x009a -> B:24:0x009b). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(anpj anpjVar, int i, anyw anywVar, fcxy fcxyVar) throws Throwable {
        anyu anyuVar;
        anyw anywVar2;
        int i2;
        anyw anywVar3;
        Iterator it;
        ArrayList arrayList;
        if (fcxyVar instanceof anyu) {
            anyuVar = (anyu) fcxyVar;
            int i3 = anyuVar.g;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                anyuVar.g = i3 - Integer.MIN_VALUE;
            } else {
                anyuVar = new anyu(this, fcxyVar);
            }
        }
        Object objC = anyuVar.e;
        fcyl fcylVar = fcyl.a;
        int i4 = anyuVar.g;
        boolean z = true;
        if (i4 == 0) {
            fctl.b(objC);
            eiju eijuVarB = anpjVar.b();
            eijuVarB.getClass();
            anyuVar.h = i;
            anyuVar.a = anywVar;
            anyuVar.g = 1;
            objC = fdxs.c(eijuVarB, anyuVar);
            anywVar2 = anywVar;
        } else if (i4 == 1) {
            ?? r9 = anyuVar.a;
            i = anyuVar.h;
            fctl.b(objC);
            anywVar2 = r9;
        } else {
            if (i4 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ?? r7 = anyuVar.d;
            ?? r8 = anyuVar.c;
            ?? r92 = anyuVar.b;
            ?? r2 = anyuVar.a;
            i2 = anyuVar.h;
            fctl.b(objC);
            anyw anywVar4 = r2;
            ArrayList arrayList2 = r7;
            Iterator it2 = r8;
            arrayList2.add((anyy) objC);
            arrayList = r92;
            anywVar3 = anywVar4;
            it = it2;
            if (it.hasNext()) {
                eiju eijuVarB2 = ((ResolvedRecipient) it.next()).E(i2).b();
                eijuVarB2.getClass();
                anyuVar.h = i2;
                anyuVar.a = anywVar3;
                anyuVar.b = arrayList;
                anyuVar.c = it;
                anyuVar.d = arrayList;
                anyuVar.g = 2;
                objC = fdxs.c(eijuVarB2, anyuVar);
                if (objC != fcylVar) {
                    r92 = arrayList;
                    anywVar4 = anywVar3;
                    arrayList2 = arrayList;
                    it2 = it;
                    arrayList2.add((anyy) objC);
                    arrayList = r92;
                    anywVar3 = anywVar4;
                    it = it2;
                    if (it.hasNext()) {
                        if (!(arrayList instanceof Collection) || !arrayList.isEmpty()) {
                            Iterator it3 = arrayList.iterator();
                            while (true) {
                                if (!it3.hasNext()) {
                                    break;
                                }
                                anyy anyyVar = (anyy) it3.next();
                                anyyVar.getClass();
                                if (!anywVar3.a(anyyVar)) {
                                    z = false;
                                    break;
                                }
                            }
                        }
                        return Boolean.valueOf(z);
                    }
                }
                return fcylVar;
            }
        }
        objC.getClass();
        Iterable iterable = (Iterable) objC;
        ArrayList arrayList3 = new ArrayList(fcva.p(iterable, 10));
        i2 = i;
        anywVar3 = anywVar2;
        it = iterable.iterator();
        arrayList = arrayList3;
        if (it.hasNext()) {
        }
    }
}
