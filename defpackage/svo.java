package defpackage;

import java.util.Locale;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class svo extends fcyz implements fdat {
    int a;
    final /* synthetic */ svu b;
    final /* synthetic */ aoog c;
    private /* synthetic */ Object d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public svo(fcxy fcxyVar, svu svuVar, aoog aoogVar) {
        super(2, fcxyVar);
        this.b = svuVar;
        this.c = aoogVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((svo) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0135, code lost:
    
        if (defpackage.fdin.a(r3, r4, r9) == r0) goto L56;
     */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x011f  */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        Locale locale;
        aonv aonvVar;
        aonv aonvVar2;
        int i;
        Object objD;
        aonx aonxVar;
        fcyl fcylVar = fcyl.a;
        int i2 = this.a;
        if (i2 == 0) {
            fctl.b(obj);
            svu svuVar = this.b;
            aoog aoogVar = this.c;
            this.a = 1;
            obj = svuVar.c(aoogVar.a, this);
            if (obj != fcylVar) {
            }
            return fcylVar;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                locale = (Locale) this.d;
                fctl.b(obj);
                aonvVar = (aonv) obj;
                if (aonvVar instanceof aonu) {
                    svu svuVar2 = this.b;
                    this.d = null;
                    this.a = 4;
                    obj = svuVar2.a(locale, this);
                    if (obj != fcylVar) {
                        aonx aonxVar2 = (aonx) obj;
                        i = aonxVar2.b;
                        if (i == 2) {
                        }
                    }
                } else {
                    svu svuVar3 = this.b;
                    aoog aoogVar2 = this.c;
                    aonp aonpVar = aonp.VMT_STATUS_ERROR_TEMPORARY;
                    this.d = aonvVar;
                    this.a = 3;
                    if (svuVar3.d(aonpVar, aoogVar2, locale, this) != fcylVar) {
                        aonvVar2 = aonvVar;
                        return new aoob(new aony(((aonu) aonvVar2).a));
                    }
                }
                return fcylVar;
            }
            if (i2 == 3) {
                aonvVar2 = (aonv) this.d;
                fctl.b(obj);
                return new aoob(new aony(((aonu) aonvVar2).a));
            }
            if (i2 != 4) {
                if (i2 != 5) {
                    fctl.b(obj);
                    return aooc.a;
                }
                aonxVar = (aonx) this.d;
                fctl.b(obj);
                return new aoob(new aonz(aonxVar.a, aonxVar.b));
            }
            fctl.b(obj);
            aonx aonxVar22 = (aonx) obj;
            i = aonxVar22.b;
            if (i == 2) {
                svu svuVar4 = this.b;
                aoog aoogVar3 = this.c;
                Locale locale2 = aonxVar22.a;
                this.d = aonxVar22;
                this.a = 5;
                int i3 = i - 1;
                if (i3 == 0) {
                    objD = svuVar4.d(aonp.VMT_STATUS_ERROR_PERMANENT, aoogVar3, locale2, this);
                    if (objD != fcylVar) {
                        objD = fctx.a;
                    }
                } else if ((i3 != 2 && i3 != 3) || (objD = svuVar4.d(aonp.VMT_STATUS_ERROR_TEMPORARY, aoogVar3, locale2, this)) != fcylVar) {
                    objD = fctx.a;
                }
                if (objD != fcylVar) {
                    aonxVar = aonxVar22;
                    return new aoob(new aonz(aonxVar.a, aonxVar.b));
                }
            } else {
                svu svuVar5 = this.b;
                aoog aoogVar4 = this.c;
                fcyh fcyhVarA = eicg.a(svuVar5.b);
                svp svpVar = new svp(null, svuVar5, aoogVar4, aonxVar22);
                this.a = 6;
            }
            return fcylVar;
        }
        fctl.b(obj);
        locale = (Locale) obj;
        if (((Boolean) ((cczi) stt.e.get()).e()).booleanValue() && !((ewto) stt.f.e()).b.contains(locale.toLanguageTag())) {
            ((eksl) svu.a.h()).t("Language %s is not supported for transcription.", locale.toLanguageTag());
            return aood.a;
        }
        svu svuVar6 = this.b;
        this.d = locale;
        this.a = 2;
        sux suxVar = svuVar6.e;
        obj = fdin.a(eicg.a(suxVar.f), new suu(null, suxVar), this);
        if (obj != fcylVar) {
            aonvVar = (aonv) obj;
            if (aonvVar instanceof aonu) {
            }
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        svo svoVar = new svo(fcxyVar, this.b, this.c);
        svoVar.d = obj;
        return svoVar;
    }
}
