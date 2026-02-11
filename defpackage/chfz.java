package defpackage;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class chfz implements cheq {
    public static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/pipeline/rcs/send/SendingMessagePipeline");
    public final awlc b;
    public final asbo c;
    private final auau d;
    private final cgxw e;
    private final fdjx f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public chfz(auau auauVar, cgxw cgxwVar, awlc awlcVar, fdjx fdjxVar, asbo asboVar) {
        auauVar.getClass();
        cgxwVar.getClass();
        awlcVar.getClass();
        fdjxVar.getClass();
        this.d = auauVar;
        this.e = cgxwVar;
        this.b = awlcVar;
        this.f = fdjxVar;
        this.c = asboVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cheq
    public final auau a() {
        return this.d;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    @Override // defpackage.cheq
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(chfi chfiVar, axcm axcmVar, awjl awjlVar, awpx awpxVar, int i, chfg chfgVar, chfo chfoVar, fhaz fhazVar, basd basdVar, eyga eygaVar, fcxy fcxyVar) throws Throwable {
        chfw chfwVar;
        if (fcxyVar instanceof chfw) {
            chfwVar = (chfw) fcxyVar;
            int i2 = chfwVar.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                chfwVar.c = i2 - Integer.MIN_VALUE;
            } else {
                chfwVar = new chfw(this, fcxyVar);
            }
        }
        Object objC = chfwVar.a;
        fcyl fcylVar = fcyl.a;
        int i3 = chfwVar.c;
        if (i3 == 0) {
            fctl.b(objC);
            cgxw cgxwVar = this.e;
            cgxy cgxyVar = cgxy.c;
            chfr chfrVar = new chfr(new chft(chfiVar, axcmVar, awjlVar, awpxVar, i, chfgVar, chfoVar, basdVar, fhazVar, eygaVar), new chem(null, null, null));
            chfwVar.c = 1;
            objC = cgxwVar.c(cgxyVar, chfrVar, chfwVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cheq
    public final Object c(chfi chfiVar, axcm axcmVar, awjl awjlVar, awpx awpxVar, chfg chfgVar, chfo chfoVar, fhaz fhazVar, basd basdVar, eyga eygaVar, fcxy fcxyVar) {
        fdiu fdiuVar = new fdiu(fcym.c(fcxyVar), 1);
        fdiuVar.B();
        chfy chfyVar = new chfy(this, fdiuVar, chfiVar);
        this.b.e(chfyVar);
        fdiuVar.d(new chfx(this, chfyVar));
        auvw.m(this.f, null, new chfv(this, chfiVar, axcmVar, awjlVar, awpxVar, chfgVar, chfoVar, fhazVar, basdVar, eygaVar, null), 3);
        return fdiuVar.m();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void d(fdis fdisVar, chfi chfiVar, chfi chfiVar2, int i, chfy chfyVar) {
        if (fdbq.f(chfiVar, chfiVar2)) {
            chvf chvfVarA = chvf.j(i, 0).a();
            this.b.f(chfyVar);
            fdisVar.w(chvfVarA);
        }
    }
}
