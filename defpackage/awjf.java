package defpackage;

/* compiled from: PG */
@fcsv
/* loaded from: classes6.dex */
public final class awjf {
    private final awjb a;
    private final fcsu b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public awjf(awjb awjbVar, fcsu fcsuVar, fdjx fdjxVar) {
        awjbVar.getClass();
        fcsuVar.getClass();
        fdjxVar.getClass();
        this.a = awjbVar;
        this.b = fcsuVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @fcsv
    public final Object a(fcxy fcxyVar) {
        awjb awjbVar = this.a;
        int iOrdinal = awjbVar.b.ordinal();
        if (iOrdinal == 0) {
            aubn aubnVar = (aubn) aubq.a.createBuilder();
            aubnVar.getClass();
            aubr.b(awjbVar.c, aubnVar);
            aubr.c(aubp.PHONE, aubnVar);
            return aubr.a(aubnVar);
        }
        if (iOrdinal == 1) {
            aubn aubnVar2 = (aubn) aubq.a.createBuilder();
            aubnVar2.getClass();
            aubr.b(awjbVar.c, aubnVar2);
            aubr.c(aubp.BOT, aubnVar2);
            return aubr.a(aubnVar2);
        }
        if (iOrdinal == 2) {
            return b(fcxyVar);
        }
        if (iOrdinal != 3) {
            throw new fctg();
        }
        aubn aubnVar3 = (aubn) aubq.a.createBuilder();
        aubnVar3.getClass();
        aubr.b(awjbVar.c, aubnVar3);
        aubr.c(aubp.EMERGENCY, aubnVar3);
        return aubr.a(aubnVar3);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x005d, code lost:
    
        if (r6 != r1) goto L20;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(fcxy fcxyVar) throws Throwable {
        awje awjeVar;
        if (fcxyVar instanceof awje) {
            awjeVar = (awje) fcxyVar;
            int i = awjeVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                awjeVar.c = i - Integer.MIN_VALUE;
            } else {
                awjeVar = new awje(this, fcxyVar);
            }
        }
        Object objK = awjeVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = awjeVar.c;
        if (i2 == 0) {
            fctl.b(objK);
            awnf awnfVar = (awnf) this.b.b();
            awjb awjbVar = this.a;
            awjeVar.c = 1;
            objK = awnfVar.k(awjbVar.a, awjeVar);
            if (objK != fcylVar) {
            }
            return fcylVar;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objK);
            aubq aubqVar = ((awmp) objK).a().d;
            if (aubqVar == null) {
                aubqVar = aubq.a;
            }
            aubqVar.getClass();
            return aubqVar;
        }
        fctl.b(objK);
        awnf awnfVar2 = (awnf) this.b.b();
        awjeVar.c = 2;
        objK = awnfVar2.h((awpx) objK, awjeVar);
    }
}
