package defpackage;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class cdnb {
    public final fcyh a;
    public final cmfo b;
    public final asjn c;
    public final aptm d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cdnb(fcyh fcyhVar, cmfo cmfoVar, asjn asjnVar, aptm aptmVar) {
        fcyhVar.getClass();
        asjnVar.getClass();
        aptmVar.getClass();
        this.a = fcyhVar;
        this.b = cmfoVar;
        this.c = asjnVar;
        this.d = aptmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final boolean c(cdmq cdmqVar) {
        cdmqVar.getClass();
        return ((cdmqVar.b & 1) == 0 || cdmqVar.d) ? false : true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(fcxy fcxyVar) throws Throwable {
        cdmu cdmuVar;
        if (fcxyVar instanceof cdmu) {
            cdmuVar = (cdmu) fcxyVar;
            int i = cdmuVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cdmuVar.c = i - Integer.MIN_VALUE;
            } else {
                cdmuVar = new cdmu(this, fcxyVar);
            }
        }
        Object objA = cdmuVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cdmuVar.c;
        if (i2 == 0) {
            fctl.b(objA);
            fcyh fcyhVarA = eicg.a(this.a);
            cdmt cdmtVar = new cdmt(null, this);
            cdmuVar.c = 1;
            objA = fdin.a(fcyhVarA, cdmtVar, cdmuVar);
            if (objA == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objA);
        }
        objA.getClass();
        return objA;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(fcxy fcxyVar) throws Throwable {
        cdmv cdmvVar;
        if (fcxyVar instanceof cdmv) {
            cdmvVar = (cdmv) fcxyVar;
            int i = cdmvVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cdmvVar.c = i - Integer.MIN_VALUE;
            } else {
                cdmvVar = new cdmv(this, fcxyVar);
            }
        }
        Object objA = cdmvVar.a;
        Object obj = fcyl.a;
        int i2 = cdmvVar.c;
        if (i2 == 0) {
            fctl.b(objA);
            cdmvVar.c = 1;
            objA = a(cdmvVar);
            if (objA == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objA);
        }
        return Boolean.valueOf(c((cdmq) objA));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void d(cdnd cdndVar) {
        if (this.c.a()) {
            if (this.d.a()) {
                cdndVar.copyOnWrite();
                cdne cdneVar = (cdne) cdndVar.instance;
                cdne cdneVar2 = cdne.a;
                cdneVar.d = cdnc.a(3);
                return;
            }
            cdndVar.copyOnWrite();
            cdne cdneVar3 = (cdne) cdndVar.instance;
            cdne cdneVar4 = cdne.a;
            cdneVar3.d = cdnc.a(2);
        }
    }
}
