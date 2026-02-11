package defpackage;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class csnt extends fcyz implements fdat {
    int a;
    final /* synthetic */ csnv b;
    final /* synthetic */ csch c;
    final /* synthetic */ int d;
    private /* synthetic */ Object e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public csnt(fcxy fcxyVar, csnv csnvVar, csch cschVar, int i) {
        super(2, fcxyVar);
        this.b = csnvVar;
        this.c = cschVar;
        this.d = i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((csnt) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x005b, code lost:
    
        if (r12 == r0) goto L32;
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
            int i2 = this.d;
            eoeo eoeoVar = eoeo.RECLASSIFICATION;
            Integer num = new Integer(i2);
            this.a = 1;
            obj = csnvVar.g(cschVar, eoeoVar, num, this);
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
                return csnpVar.a(new Integer(this.d));
            }
            int i3 = this.d;
            eoff eoffVar = eoff.NO_VERDICT;
            csdo csdoVar = csdo.a;
            ekrg ekrgVar = csnv.a;
            return new csdd(eoffVar, csdoVar, null, csno.b(new Integer(i3), 1), null, 20);
        }
        str = (String) obj;
        if (str != null || str.length() == 0) {
            ekrw ekrwVarJ = csnv.a.j();
            ekrwVarJ.X(eksq.a, "BugleSpam");
            ((ekrd) ekrwVarJ.h("com/google/android/apps/messaging/shared/util/spam/strangerdanger/StrangerDangerSpamProtection$reclassify$$inlined$withLegacyPropagatingContext$1", "invokeSuspend", 127, "StrangerDangerSpamProtection.kt")).q("Null E164 destination, skipping StrangerDanger");
            return csdc.a();
        }
        csnv csnvVar2 = this.b;
        csch cschVar2 = this.c;
        int i4 = this.d;
        this.a = 3;
        obj = csnvVar2.h(cschVar2, str, i4, this);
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
            ((ekrd) ekrwVarJ2.h("com/google/android/apps/messaging/shared/util/spam/strangerdanger/StrangerDangerSpamProtection$reclassify$$inlined$withLegacyPropagatingContext$1", "invokeSuspend", 127, "StrangerDangerSpamProtection.kt")).q("Null E164 destination, skipping StrangerDanger");
            return csdc.a();
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        csnt csntVar = new csnt(fcxyVar, this.b, this.c, this.d);
        csntVar.e = obj;
        return csntVar;
    }
}
