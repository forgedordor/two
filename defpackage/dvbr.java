package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dvbr {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(afp afpVar, afp afpVar2, fdjx fdjxVar, fcxy fcxyVar) throws Throwable {
        dvbq dvbqVar;
        if (fcxyVar instanceof dvbq) {
            dvbqVar = (dvbq) fcxyVar;
            int i = dvbqVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                dvbqVar.c = i - Integer.MIN_VALUE;
            } else {
                dvbqVar = new dvbq(this, fcxyVar);
            }
        }
        Object obj = dvbqVar.a;
        Object obj2 = fcyl.a;
        int i2 = dvbqVar.c;
        if (i2 != 0) {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            dvca dvcaVar = dvbqVar.d;
            fctl.b(obj);
            return dvcaVar;
        }
        fctl.b(obj);
        dvca dvcaVar2 = new dvca(afpVar, afpVar2, fdjxVar);
        dvbqVar.d = dvcaVar2;
        dvbqVar.c = 1;
        Object objA = fdjy.a(new dvbu(dvcaVar2, null), dvbqVar);
        if (objA != obj2) {
            objA = fctx.a;
        }
        return objA != obj2 ? dvcaVar2 : obj2;
    }
}
