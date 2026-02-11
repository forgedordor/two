package defpackage;

/* compiled from: PG */
/* loaded from: classes8.dex */
final class chfv extends fcyz implements fdat {
    int a;
    final /* synthetic */ chfz b;
    final /* synthetic */ chfi c;
    final /* synthetic */ axcm d;
    final /* synthetic */ awjl e;
    final /* synthetic */ awpx f;
    final /* synthetic */ chfg g;
    final /* synthetic */ chfo h;
    final /* synthetic */ fhaz i;
    final /* synthetic */ basd j;
    final /* synthetic */ eyga k;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public chfv(chfz chfzVar, chfi chfiVar, axcm axcmVar, awjl awjlVar, awpx awpxVar, chfg chfgVar, chfo chfoVar, fhaz fhazVar, basd basdVar, eyga eygaVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = chfzVar;
        this.c = chfiVar;
        this.d = axcmVar;
        this.e = awjlVar;
        this.f = awpxVar;
        this.g = chfgVar;
        this.h = chfoVar;
        this.i = fhazVar;
        this.j = basdVar;
        this.k = eygaVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((chfv) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0037, code lost:
    
        if (r2.b(r3, r4, r5, r6, 1, r8, r9, r10, r11, r12, r13) == r1) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x008f, code lost:
    
        if (r15.b(r2, r14) == r1) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0091, code lost:
    
        return r1;
     */
    /* JADX WARN: Removed duplicated region for block: B:24:0x007b  */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        chfv chfvVar;
        Exception exc;
        chfz chfzVar;
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        if (i != 0) {
            if (i != 1) {
                fctl.b(obj);
            } else {
                try {
                    fctl.b(obj);
                } catch (Exception e) {
                    exc = e;
                    chfvVar = this;
                    ekrw ekrwVarI = chfz.a.i();
                    ekrwVarI.X(eksq.a, "BugleSending");
                    ((ekrd) ((ekrd) ekrwVarI).g(exc).h("com/google/android/apps/messaging/shared/pipeline/rcs/send/SendingMessagePipeline$launchSendMessage$1", "invokeSuspend", 161, "SendingMessagePipeline.kt")).q("Failed to send message with exception.");
                    chfzVar = chfvVar.b;
                    if (((eoth) ((asba) chfzVar.c).a.b()).a("bugle.crash_send_pipeline_on_unexpected_exception")) {
                    }
                    awlc awlcVar = chfzVar.b;
                    chfu chfuVar = new chfu(chfvVar.c, null);
                    chfvVar.a = 2;
                }
            }
            return fctx.a;
        }
        fctl.b(obj);
        try {
            chfz chfzVar2 = this.b;
            chfi chfiVar = this.c;
            axcm axcmVar = this.d;
            awjl awjlVar = this.e;
            awpx awpxVar = this.f;
            chfg chfgVar = this.g;
            chfo chfoVar = this.h;
            fhaz fhazVar = this.i;
            basd basdVar = this.j;
            eyga eygaVar = this.k;
            this.a = 1;
            chfvVar = this;
        } catch (Exception e2) {
            e = e2;
            chfvVar = this;
        }
        try {
        } catch (Exception e3) {
            e = e3;
            exc = e;
            ekrw ekrwVarI2 = chfz.a.i();
            ekrwVarI2.X(eksq.a, "BugleSending");
            ((ekrd) ((ekrd) ekrwVarI2).g(exc).h("com/google/android/apps/messaging/shared/pipeline/rcs/send/SendingMessagePipeline$launchSendMessage$1", "invokeSuspend", 161, "SendingMessagePipeline.kt")).q("Failed to send message with exception.");
            chfzVar = chfvVar.b;
            if (((eoth) ((asba) chfzVar.c).a.b()).a("bugle.crash_send_pipeline_on_unexpected_exception")) {
                auvh.d(exc);
            }
            awlc awlcVar2 = chfzVar.b;
            chfu chfuVar2 = new chfu(chfvVar.c, null);
            chfvVar.a = 2;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new chfv(this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, fcxyVar);
    }
}
