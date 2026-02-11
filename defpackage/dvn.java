package defpackage;

import java.util.List;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class dvn {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r8v4, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x003d, code lost:
    
        if (c(r7) == false) goto L16;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0049 -> B:19:0x004c). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(ire ireVar, iru iruVar, fcxy fcxyVar) throws Throwable {
        dvl dvlVar;
        if (fcxyVar instanceof dvl) {
            dvlVar = (dvl) fcxyVar;
            int i = dvlVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                dvlVar.c = i - Integer.MIN_VALUE;
            } else {
                dvlVar = new dvl(fcxyVar);
            }
        }
        Object objR = dvlVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = dvlVar.c;
        if (i2 != 0) {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            iru iruVar2 = dvlVar.d;
            Object obj = dvlVar.a;
            fctl.b(objR);
            iruVar = iruVar2;
            ireVar = obj;
            List list = ((irs) objR).a;
            int size = list.size();
            int i3 = 0;
            while (i3 < size) {
                if (((ise) list.get(i3)).d) {
                    dvlVar.a = ireVar;
                    dvlVar.d = iruVar;
                    dvlVar.c = 1;
                    objR = ireVar.r(iruVar, dvlVar);
                    if (objR == fcylVar) {
                        return fcylVar;
                    }
                    List list2 = ((irs) objR).a;
                    int size2 = list2.size();
                    int i32 = 0;
                    while (i32 < size2) {
                    }
                } else {
                    i32++;
                }
            }
            return fctx.a;
        }
        fctl.b(objR);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final Object b(isn isnVar, fdat fdatVar, fcxy fcxyVar) {
        Object objQ = isnVar.q(new dvm(fcxyVar.u(), fdatVar, null), fcxyVar);
        return objQ == fcyl.a ? objQ : fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final boolean c(ire ireVar) {
        List list = ireVar.p().a;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (((ise) list.get(i)).d) {
                return false;
            }
        }
        return true;
    }
}
