package defpackage;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class cenn extends fcyz implements fdat {
    int a;
    final /* synthetic */ aubq b;
    final /* synthetic */ ceno c;
    private /* synthetic */ Object d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cenn(fcxy fcxyVar, aubq aubqVar, ceno cenoVar) {
        super(2, fcxyVar);
        this.b = aubqVar;
        this.c = cenoVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((cenn) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x00c1, code lost:
    
        if (defpackage.fdxs.c(r10, r9) == r0) goto L25;
     */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x008f  */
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
            String str2 = this.b.d;
            str2.getClass();
            if (str2.length() <= 0) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            eiju eijuVarE = ((cejj) this.c.g.b()).e(str2, 3);
            eijuVarE.getClass();
            this.d = str2;
            this.a = 1;
            Object objC = fdxs.c(eijuVarE, this);
            if (objC != fcylVar) {
                str = str2;
                obj = objC;
            }
            return fcylVar;
        }
        if (i == 1) {
            str = (String) this.d;
            fctl.b(obj);
        } else {
            if (i != 2) {
                fctl.b(obj);
                return fctx.a;
            }
            str = (String) this.d;
            fctl.b(obj);
            if (((Boolean) obj).booleanValue()) {
                ekrw ekrwVarJ = ceno.a.j();
                ekrwVarJ.X(eksq.a, "BugleNetwork");
                ((ekrd) ekrwVarJ.h("com/google/android/apps/messaging/shared/net/TachyonTachygramBindDelegate$bindToTachyonForPhone$$inlined$withLegacyPropagatingContext$1", "invokeSuspend", 87, "TachyonTachygramBindDelegate.kt")).q("Skip Phone bind because the MSISDN is not registered for Tachyon");
                return fctx.a;
            }
            ekrw ekrwVarH = ceno.a.h();
            ekrwVarH.X(eksq.a, "BugleNetwork");
            ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/net/TachyonTachygramBindDelegate$bindToTachyonForPhone$$inlined$withLegacyPropagatingContext$1", "invokeSuspend", 90, "TachyonTachygramBindDelegate.kt")).q("Bind to Tachyon for phone on foregrounding");
            eiju eijuVarE2 = ((cfzf) this.c.h.b()).e(str);
            eijuVarE2.getClass();
            this.d = null;
            this.a = 3;
        }
        eiju eijuVarY = ((cejg) obj).y();
        this.d = str;
        this.a = 2;
        obj = fdxs.c(eijuVarY, this);
        if (obj != fcylVar) {
            if (((Boolean) obj).booleanValue()) {
            }
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        cenn cennVar = new cenn(fcxyVar, this.b, this.c);
        cennVar.d = obj;
        return cennVar;
    }
}
