package defpackage;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class csid extends fcyz implements fdat {
    int a;
    final /* synthetic */ csie b;
    final /* synthetic */ csch c;
    final /* synthetic */ sck d;
    private /* synthetic */ Object e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public csid(fcxy fcxyVar, csie csieVar, csch cschVar, sck sckVar) {
        super(2, fcxyVar);
        this.b = csieVar;
        this.c = cschVar;
        this.d = sckVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((csid) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0100, code lost:
    
        if (r11 != r0) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x012b, code lost:
    
        if (r11 != r0) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x012d, code lost:
    
        r11 = (defpackage.dhvp) r11;
        r11.getClass();
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0136, code lost:
    
        return defpackage.csib.a(r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0155, code lost:
    
        if (r11 == r0) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0158, code lost:
    
        r11 = (defpackage.dhvp) r11;
        r11.getClass();
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0161, code lost:
    
        return defpackage.csib.a(r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0014, code lost:
    
        if (r1 != 4) goto L47;
     */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0109  */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        scg scgVar;
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        if (i == 0) {
            fctl.b(obj);
            if (!((Boolean) crtr.f.e()).booleanValue()) {
                ekrw ekrwVarE = csie.a.e();
                ekrwVarE.X(eksq.a, "BugleSpam");
                ((ekrd) ekrwVarE.h("com/google/android/apps/messaging/shared/util/spam/hades/MoiraiOnDeviceSpamProtection$classify$$inlined$withLegacyPropagatingContext$1", "invokeSuspend", 79, "MoiraiOnDeviceSpamProtection.kt")).q("Moirai disabled, skipping Moirai check.");
                return csdc.a();
            }
            if (((Boolean) ((cczi) crtr.i.get()).e()).booleanValue() && !((Boolean) ((cczi) crtr.j.get()).e()).booleanValue()) {
                ekrw ekrwVarE2 = csie.a.e();
                ekrwVarE2.X(eksq.a, "BugleSpam");
                ((ekrd) ekrwVarE2.h("com/google/android/apps/messaging/shared/util/spam/hades/MoiraiOnDeviceSpamProtection$classify$$inlined$withLegacyPropagatingContext$1", "invokeSuspend", 89, "MoiraiOnDeviceSpamProtection.kt")).q("Tartarus V2 enabled but text classification disabled, skipping Moirai check.");
                return csdc.a();
            }
            csch cschVar = this.c;
            String str = cschVar.l;
            if (str == null || fdgn.H(str)) {
                ekrw ekrwVarE3 = csie.a.e();
                ekrwVarE3.X(eksq.a, "BugleSpam");
                ((ekrd) ekrwVarE3.h("com/google/android/apps/messaging/shared/util/spam/hades/MoiraiOnDeviceSpamProtection", "allowedToRun", 192, "MoiraiOnDeviceSpamProtection.kt")).q("Null or empty message, skipping moirai check.");
                return csdc.a();
            }
            csie csieVar = this.b;
            this.a = 1;
            obj = csieVar.i(cschVar, this);
            if (obj != fcylVar) {
            }
            return fcylVar;
        }
        if (i != 1) {
            if (i != 2) {
                fctl.b(obj);
                if (i != 3) {
                }
                return csib.a((dhvp) obj);
            }
            scg scgVar2 = (scg) this.e;
            fctl.b(obj);
            scgVar = scgVar2;
            String str2 = (String) obj;
            if (((Boolean) ((cczi) crtr.i.get()).e()).booleanValue()) {
                sck sckVar = this.d;
                if (sckVar == null) {
                    eiju eijuVarB = ((csgi) this.b.c.b()).b(this.c.r, str2, scgVar);
                    eijuVarB.getClass();
                    this.e = null;
                    this.a = 4;
                    obj = fdxs.c(eijuVarB, this);
                } else {
                    eiju eijuVarC = ((csgi) this.b.c.b()).c(this.c.r, str2, scgVar, sckVar);
                    eijuVarC.getClass();
                    this.e = null;
                    this.a = 5;
                    obj = fdxs.c(eijuVarC, this);
                }
            } else {
                csgy csgyVar = (csgy) this.b.b.b();
                csch cschVar2 = this.c;
                sck sckVar2 = this.d;
                this.e = null;
                this.a = 3;
                obj = csgyVar.b(cschVar2.r, str2, scgVar, sckVar2, this);
            }
            return fcylVar;
        }
        fctl.b(obj);
        csch cschVar3 = this.c;
        scg scgVar3 = (scg) obj;
        this.e = scgVar3;
        this.a = 2;
        Object objC = cschVar3.c(this);
        if (objC != fcylVar) {
            scgVar = scgVar3;
            obj = objC;
            String str22 = (String) obj;
            if (((Boolean) ((cczi) crtr.i.get()).e()).booleanValue()) {
            }
            return fcylVar;
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        csid csidVar = new csid(fcxyVar, this.b, this.c, this.d);
        csidVar.e = obj;
        return csidVar;
    }
}
