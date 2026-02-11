package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class qmt {
    public static final String a = qas.d("ConstraintTrkngWrkr");

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(qgr qgrVar, qjn qjnVar, fcxy fcxyVar) throws Throwable {
        qmr qmrVar;
        if (fcxyVar instanceof qmr) {
            qmrVar = (qmr) fcxyVar;
            int i = qmrVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                qmrVar.b = i - Integer.MIN_VALUE;
            } else {
                qmrVar = new qmr(fcxyVar);
            }
        }
        Object objA = qmrVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = qmrVar.b;
        if (i2 == 0) {
            fctl.b(objA);
            qmq qmqVar = new qmq(new fdtm(qgrVar.a(qjnVar), new qms(qjnVar, null)));
            qmrVar.b = 1;
            objA = fdtc.a(qmqVar, qmrVar);
            if (objA == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objA);
        }
        return new Integer(((qfz) objA).a);
    }
}
