package defpackage;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class cskm extends fcyz implements fdat {
    int a;
    final /* synthetic */ csch b;
    final /* synthetic */ cskp c;
    private /* synthetic */ Object d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cskm(fcxy fcxyVar, csch cschVar, cskp cskpVar) {
        super(2, fcxyVar);
        this.b = cschVar;
        this.c = cskpVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((cskm) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0071, code lost:
    
        if (r15 == r0) goto L31;
     */
    /* JADX WARN: Removed duplicated region for block: B:38:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00a7  */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        csdo csdoVar;
        csdo csdoVar2;
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        fctl.b(obj);
        if (i == 0) {
            csch cschVar = this.b;
            if (cschVar.m != 3) {
                ekrw ekrwVarE = cskp.a.e();
                ekrwVarE.X(eksq.a, "BugleSpam");
                ((ekrd) ekrwVarE.h("com/google/android/apps/messaging/shared/util/spam/rcs/RcsWithSpamHeaderProtection$classify$$inlined$withLegacyPropagatingContext$1", "invokeSuspend", 51, "RcsWithSpamHeaderProtection.kt")).q("Not RCS protocol, skipping RCS enforcement.");
                return csdc.a();
            }
            cskl csklVar = cschVar.g;
            if (csklVar == null) {
                Integer num = cschVar.f;
                if (num != null && num.intValue() == 1) {
                    csdoVar = csdo.b;
                } else if (num != null && num.intValue() == 2) {
                    csdoVar = csdo.c;
                } else {
                    cskp cskpVar = this.c;
                    this.a = 2;
                    obj = cskpVar.g(cschVar, this);
                }
                csdoVar2 = csdoVar;
                if (fdbq.f(csdoVar2, csdo.a)) {
                    return new csdd(eoff.SPAM, csdoVar2, null, null, null, 28);
                }
                ekrw ekrwVarE2 = cskp.a.e();
                ekrwVarE2.X(eksq.a, "BugleSpam");
                ((ekrd) ekrwVarE2.h("com/google/android/apps/messaging/shared/util/spam/rcs/RcsWithSpamHeaderProtection$classify$$inlined$withLegacyPropagatingContext$1", "invokeSuspend", 70, "RcsWithSpamHeaderProtection.kt")).q("No spam warning header in incoming message, skipping RCS enforcement.");
                return csdc.a();
            }
            cskp cskpVar2 = this.c;
            this.a = 1;
            Object objH = cskpVar2.h(csklVar, this);
            if (objH != fcylVar) {
                return objH;
            }
            return fcylVar;
        }
        if (i == 1) {
            return obj;
        }
        csdoVar = ((Boolean) obj).booleanValue() ? csdo.b : csdo.a;
        csdoVar2 = csdoVar;
        if (fdbq.f(csdoVar2, csdo.a)) {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        cskm cskmVar = new cskm(fcxyVar, this.b, this.c);
        cskmVar.d = obj;
        return cskmVar;
    }
}
