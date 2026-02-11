package defpackage;

import java.util.List;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class cgvm {
    public final dopy a;
    private final egej b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cgvm(egej egejVar, dopy dopyVar, fdjx fdjxVar, cden cdenVar) {
        egejVar.getClass();
        fdjxVar.getClass();
        cdenVar.getClass();
        this.b = egejVar;
        this.a = dopyVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(efwo efwoVar, fcxy fcxyVar) throws Throwable {
        cgvk cgvkVar;
        if (fcxyVar instanceof cgvk) {
            cgvkVar = (cgvk) fcxyVar;
            int i = cgvkVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cgvkVar.c = i - Integer.MIN_VALUE;
            } else {
                cgvkVar = new cgvk(this, fcxyVar);
            }
        }
        Object objC = cgvkVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cgvkVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            eiju eijuVarG = eiju.g(this.b.b(efwoVar));
            eijuVarG.getClass();
            cgvkVar.c = 1;
            objC = fdxs.c(eijuVarG, cgvkVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
        }
        return new dlsu((String) objC);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r8v2, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(efwo efwoVar, List list, fcxy fcxyVar) throws Throwable {
        cgvl cgvlVar;
        dopy dopyVar;
        List list2;
        if (fcxyVar instanceof cgvl) {
            cgvlVar = (cgvl) fcxyVar;
            int i = cgvlVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                cgvlVar.d = i - Integer.MIN_VALUE;
            } else {
                cgvlVar = new cgvl(this, fcxyVar);
            }
        }
        Object obj = cgvlVar.b;
        Object obj2 = fcyl.a;
        int i2 = cgvlVar.d;
        if (i2 == 0) {
            fctl.b(obj);
            dopy dopyVar2 = this.a;
            cgvlVar.a = list;
            cgvlVar.e = dopyVar2;
            cgvlVar.d = 1;
            Object objA = a(efwoVar, cgvlVar);
            if (objA != obj2) {
                obj = objA;
                dopyVar = dopyVar2;
                list2 = list;
            }
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(obj);
            return obj;
        }
        dopy dopyVar3 = cgvlVar.e;
        Object obj3 = cgvlVar.a;
        fctl.b(obj);
        dopyVar = dopyVar3;
        list2 = obj3;
        cgvlVar.a = null;
        cgvlVar.e = null;
        cgvlVar.d = 2;
        Object objC = dopyVar.c((dlsu) obj, list2, cgvlVar);
        return objC == obj2 ? obj2 : objC;
    }
}
