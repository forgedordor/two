package defpackage;

import java.util.List;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dlqj {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final Object a(isn isnVar, fdap fdapVar, boolean z, fcxy fcxyVar) {
        Object objA = fdjy.a(new dlqh(isnVar, z, fdapVar, new dlqn(isnVar), null), fcxyVar);
        return objA == fcyl.a ? objA : fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:45:0x003f */
    /* JADX DEBUG: Multi-variable search result rejected for r13v5, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r13v7, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0088, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0093, code lost:
    
        if (r14 != r1) goto L35;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:20:0x004c A[PHI: r13 r14
      0x004c: PHI (r13v1 ire) = (r13v10 ire), (r13v11 ire) binds: [B:18:0x0049, B:15:0x0036] A[DONT_GENERATE, DONT_INLINE]
      0x004c: PHI (r14v2 java.lang.Object) = (r14v8 java.lang.Object), (r14v1 java.lang.Object) binds: [B:18:0x0049, B:15:0x0036] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x0093 -> B:35:0x0095). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object b(ire ireVar, fcxy fcxyVar) throws Throwable {
        dlqi dlqiVar;
        ire ireVar2;
        int size;
        int i;
        if (fcxyVar instanceof dlqi) {
            dlqiVar = (dlqi) fcxyVar;
            int i2 = dlqiVar.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                dlqiVar.c = i2 - Integer.MIN_VALUE;
            } else {
                dlqiVar = new dlqi(fcxyVar);
            }
        }
        Object objR = dlqiVar.b;
        fcyl fcylVar = fcyl.a;
        int i3 = dlqiVar.c;
        if (i3 == 0) {
            fctl.b(objR);
            iru iruVar = iru.a;
            dlqiVar.a = ireVar;
            dlqiVar.c = 1;
            objR = ireVar.r(iruVar, dlqiVar);
            ireVar2 = ireVar;
            if (objR != fcylVar) {
            }
            return fcylVar;
        }
        if (i3 == 1) {
            Object obj = dlqiVar.a;
            fctl.b(objR);
            ireVar2 = obj;
            List list = ((irs) objR).a;
            size = list.size();
            while (i < size) {
            }
            return fcva.P(list);
        }
        if (i3 != 2) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        Object obj2 = dlqiVar.a;
        fctl.b(objR);
        ireVar = obj2;
        List list2 = ((irs) objR).a;
        int size2 = list2.size();
        for (int i4 = 0; i4 < size2; i4++) {
            if (((ise) list2.get(i4)).c()) {
                return null;
            }
        }
        iru iruVar2 = iru.a;
        dlqiVar.a = ireVar;
        dlqiVar.c = 1;
        objR = ireVar.r(iruVar2, dlqiVar);
        ireVar2 = ireVar;
        if (objR != fcylVar) {
            List list3 = ((irs) objR).a;
            size = list3.size();
            for (i = 0; i < size; i++) {
                if (!irt.e((ise) list3.get(i))) {
                    int size3 = list3.size();
                    for (int i5 = 0; i5 < size3; i5++) {
                        ise iseVar = (ise) list3.get(i5);
                        if (iseVar.c() || irt.g(iseVar, ireVar2.b(), ireVar2.a())) {
                            break;
                        }
                    }
                    iru iruVar3 = iru.c;
                    dlqiVar.a = ireVar2;
                    dlqiVar.c = 2;
                    objR = ireVar2.r(iruVar3, dlqiVar);
                    ireVar = ireVar2;
                }
            }
            return fcva.P(list3);
        }
        return fcylVar;
    }
}
