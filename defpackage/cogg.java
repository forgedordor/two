package defpackage;

/* compiled from: PG */
/* loaded from: classes8.dex */
final class cogg extends fcyz implements fdat {
    int a;
    final /* synthetic */ cogh b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cogg(cogh coghVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = coghVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((cogg) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x005c, code lost:
    
        if (r1.c(r10) == r0) goto L16;
     */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        try {
        } catch (Exception e) {
            ekrw ekrwVarJ = cogh.a.j();
            ekrwVarJ.X(eksq.a, "BugleTelephony");
            ((ekrd) ((ekrd) ekrwVarJ).g(e).h("com/google/android/apps/messaging/shared/telephony/impl/telephonydatabaseupdate/TelephonyDatabaseUpdater$updateZeroOrNullCharsetForTextParts$1", "invokeSuspend", 89, "TelephonyDatabaseUpdater.kt")).q("Error thrown during MMS charset update!");
        }
        if (i == 0) {
            fctl.b(obj);
            ayrq ayrqVar = ayrq.a;
            cogf cogfVar = new cogf(this.b, null);
            this.a = 1;
            obj = ayrqVar.a("PduPartUpdater#updateZeroOrNullCharsetForTextParts", cogfVar, this);
            if (obj == fcylVar) {
            }
            return fcylVar;
        }
        if (i != 1) {
            fctl.b(obj);
            return fctx.a;
        }
        fctl.b(obj);
        cogh coghVar = this.b;
        long j = ((fdhi) obj).c;
        ekrw ekrwVarE = cogh.a.e();
        ekrwVarE.X(eksq.a, "BugleTelephony");
        ((ekrd) ekrwVarE.h("com/google/android/apps/messaging/shared/telephony/impl/telephonydatabaseupdate/TelephonyDatabaseUpdater$updateZeroOrNullCharsetForTextParts$1", "invokeSuspend", 82, "TelephonyDatabaseUpdater.kt")).s("TelephonyDatabaseUpdater#updateZeroOrNullCharsetForTextParts time: [%s]ms", fdhi.g(j));
        this.a = 2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new cogg(this.b, fcxyVar);
    }
}
