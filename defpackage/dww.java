package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class dww {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(dyb dybVar, float f, ddz ddzVar, fcxy fcxyVar) throws Throwable {
        dws dwsVar;
        fdcf fdcfVar;
        if (fcxyVar instanceof dws) {
            dwsVar = (dws) fcxyVar;
            int i = dwsVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                dwsVar.b = i - Integer.MIN_VALUE;
            } else {
                dwsVar = new dws(fcxyVar);
            }
        }
        Object obj = dwsVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = dwsVar.b;
        if (i2 == 0) {
            fctl.b(obj);
            fdcf fdcfVar2 = new fdcf();
            dwu dwuVar = new dwu(f, ddzVar, fdcfVar2, null);
            dwsVar.c = fdcfVar2;
            dwsVar.b = 1;
            if (dybVar.e(dod.a, dwuVar, dwsVar) == fcylVar) {
                return fcylVar;
            }
            fdcfVar = fdcfVar2;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fdcfVar = dwsVar.c;
            fctl.b(obj);
        }
        return new Float(fdcfVar.a);
    }
}
