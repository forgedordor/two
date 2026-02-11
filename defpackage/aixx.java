package defpackage;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class aixx {
    public final lkb a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public aixx(lkb lkbVar) {
        lkbVar.getClass();
        this.a = lkbVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(fcxy fcxyVar) throws Throwable {
        aixv aixvVar;
        if (fcxyVar instanceof aixv) {
            aixvVar = (aixv) fcxyVar;
            int i = aixvVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                aixvVar.c = i - Integer.MIN_VALUE;
            } else {
                aixvVar = new aixv(this, fcxyVar);
            }
        }
        Object objA = aixvVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = aixvVar.c;
        if (i2 == 0) {
            fctl.b(objA);
            fdpl fdplVarB = this.a.b();
            aixvVar.c = 1;
            objA = fdtc.a(fdplVarB, aixvVar);
            if (objA == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objA);
        }
        return Boolean.valueOf(((aiya) objA).c);
    }
}
