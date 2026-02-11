package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dhqg {
    public final dhpv a;
    private final dhpt b;
    private final dhxa c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dhqg(dhpt dhptVar, dhxa dhxaVar, dhpv dhpvVar) {
        dhxaVar.getClass();
        this.b = dhptVar;
        this.c = dhxaVar;
        this.a = dhpvVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(dhnv dhnvVar, fcxy fcxyVar) throws Throwable {
        dhqe dhqeVar;
        if (fcxyVar instanceof dhqe) {
            dhqeVar = (dhqe) fcxyVar;
            int i = dhqeVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                dhqeVar.c = i - Integer.MIN_VALUE;
            } else {
                dhqeVar = new dhqe(this, fcxyVar);
            }
        }
        Object objB = dhqeVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = dhqeVar.c;
        boolean z = true;
        if (i2 == 0) {
            fctl.b(objB);
            if (!this.b.d) {
                dhwz dhwzVarA = this.c.a(dhnvVar);
                dhqeVar.c = 1;
                objB = dhwzVarA.b(dhqeVar);
                if (objB == fcylVar) {
                    return fcylVar;
                }
            }
            return Boolean.valueOf(z);
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        fctl.b(objB);
        if (objB != null) {
            z = false;
        }
        return Boolean.valueOf(z);
    }
}
