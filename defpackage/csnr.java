package defpackage;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class csnr extends fcyz implements fdat {
    int a;
    final /* synthetic */ csnv b;
    final /* synthetic */ csch c;
    private /* synthetic */ Object d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public csnr(fcxy fcxyVar, csnv csnvVar, csch cschVar) {
        super(2, fcxyVar);
        this.b = csnvVar;
        this.c = cschVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((csnr) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Class process forced to load method for inline: csno.b(java.lang.Integer, int):java.lang.Integer */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0083, code lost:
    
        if (r13 == r0) goto L36;
     */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        String str;
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        if (i == 0) {
            fctl.b(obj);
            csnv csnvVar = this.b;
            csch cschVar = this.c;
            eoeo eoeoVar = eoeo.MESSAGE_RECEIPT;
            this.a = 1;
            obj = csnvVar.g(cschVar, eoeoVar, null, this);
            if (obj != fcylVar) {
            }
            return fcylVar;
        }
        fctl.b(obj);
        if (i != 1) {
            if (i == 2) {
            }
            csnp csnpVar = (csnp) obj;
            if (csnpVar != null) {
                return csnpVar.a(null);
            }
            eoff eoffVar = eoff.NO_VERDICT;
            csdo csdoVar = csdo.a;
            ekrg ekrgVar = csnv.a;
            return new csdd(eoffVar, csdoVar, null, csno.b(null, 3), null, 20);
        }
        str = (String) obj;
        if (str != null || str.length() == 0) {
            ekrw ekrwVarJ = csnv.a.j();
            ekrwVarJ.X(eksq.a, "BugleSpam");
            ((ekrd) ekrwVarJ.h("com/google/android/apps/messaging/shared/util/spam/strangerdanger/StrangerDangerSpamProtection$classify$$inlined$withLegacyPropagatingContext$1", "invokeSuspend", 58, "StrangerDangerSpamProtection.kt")).q("Null E164 destination, skipping StrangerDanger");
            return csdc.a();
        }
        int i2 = csrb.f;
        csch cschVar2 = this.c;
        int iB = csqm.b(cschVar2.m);
        if (iB == 1) {
            ekrw ekrwVarE = csnv.a.e();
            ekrwVarE.X(eksq.a, "BugleSpam");
            ((ekrd) ekrwVarE.h("com/google/android/apps/messaging/shared/util/spam/strangerdanger/StrangerDangerSpamProtection$classify$$inlined$withLegacyPropagatingContext$1", "invokeSuspend", 64, "StrangerDangerSpamProtection.kt")).q("Unknown message protocol, skipping StrangerDanger");
            return csdc.a();
        }
        csnv csnvVar2 = this.b;
        this.a = 3;
        obj = csnvVar2.i(cschVar2, str, iB, this);
        if (!((Boolean) obj).booleanValue()) {
            return csdc.a();
        }
        csch cschVar3 = this.c;
        this.a = 2;
        obj = cschVar3.c(this);
        if (obj != fcylVar) {
            str = (String) obj;
            if (str != null) {
            }
            ekrw ekrwVarJ2 = csnv.a.j();
            ekrwVarJ2.X(eksq.a, "BugleSpam");
            ((ekrd) ekrwVarJ2.h("com/google/android/apps/messaging/shared/util/spam/strangerdanger/StrangerDangerSpamProtection$classify$$inlined$withLegacyPropagatingContext$1", "invokeSuspend", 58, "StrangerDangerSpamProtection.kt")).q("Null E164 destination, skipping StrangerDanger");
            return csdc.a();
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        csnr csnrVar = new csnr(fcxyVar, this.b, this.c);
        csnrVar.d = obj;
        return csnrVar;
    }
}
