package defpackage;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class cskp implements cscu {
    public static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/util/spam/rcs/RcsWithSpamHeaderProtection");
    private static final cczi b = cdag.h(cdag.b, "rcs_spam_protection_classify_despite_rejection", true);
    private final fcsu c;
    private final fcyh d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cskp(fcsu fcsuVar, fcyh fcyhVar) {
        fcsuVar.getClass();
        fcyhVar.getClass();
        this.c = fcsuVar;
        this.d = fcyhVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cscu
    public final csdl a() {
        return csdl.d;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cscu
    public final eieu b() {
        return eiiy.a("RcsWithSpamHeaderProtection.classify");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cscu
    public final /* synthetic */ eieu c() {
        return csct.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cscu
    public final Object d(csch cschVar, fcxy fcxyVar) {
        return fdin.a(eicg.a(this.d), new cskm(null, cschVar, this), fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cscu
    public final /* synthetic */ Object e(csch cschVar, int i, fcxy fcxyVar) {
        return csct.b();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cscu
    public final /* bridge */ /* synthetic */ boolean f() {
        return ((Boolean) b.e()).booleanValue();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(csch cschVar, fcxy fcxyVar) {
        cskn csknVar;
        if (fcxyVar instanceof cskn) {
            csknVar = (cskn) fcxyVar;
            int i = csknVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                csknVar.c = i - Integer.MIN_VALUE;
            } else {
                csknVar = new cskn(this, fcxyVar);
            }
        }
        Object objD = csknVar.a;
        Object obj = fcyl.a;
        int i2 = csknVar.c;
        if (i2 == 0) {
            fctl.b(objD);
            csknVar.c = 1;
            objD = cschVar.d(csknVar);
            if (objD == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objD);
        }
        alqm alqmVar = (alqm) objD;
        if (alqmVar == null) {
            return false;
        }
        return Boolean.valueOf(((cqka) this.c.b()).b.contains(alqmVar));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object h(cskl csklVar, fcxy fcxyVar) {
        csko cskoVar;
        csdo csdoVar;
        if (fcxyVar instanceof csko) {
            cskoVar = (csko) fcxyVar;
            int i = cskoVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cskoVar.c = i - Integer.MIN_VALUE;
            } else {
                cskoVar = new csko(this, fcxyVar);
            }
        }
        Object obj = cskoVar.a;
        int i2 = cskoVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            csdoVar = csklVar.a != 1 ? csdo.c : csdo.b;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(obj);
            csdoVar = ((Boolean) obj).booleanValue() ? csdo.b : csdo.a;
            csklVar = null;
        }
        if (!fdbq.f(csdoVar, csdo.a)) {
            return new csdd(eoff.SPAM, csdoVar, csklVar.b, null, null, 24);
        }
        ekrw ekrwVarE = a.e();
        ekrwVarE.X(eksq.a, "BugleSpam");
        ((ekrd) ekrwVarE.h("com/google/android/apps/messaging/shared/util/spam/rcs/RcsWithSpamHeaderProtection", "newImplementation", 97, "RcsWithSpamHeaderProtection.kt")).q("No spam warning header in incoming message, skipping RCS enforcement.");
        return csdc.a();
    }
}
