package defpackage;

import j$.util.Optional;
import java.util.Map;
import java.util.Set;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class awiz implements awjh {
    public static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/core/destination/CachingDestinationManager");
    public final awgx b;
    public final fcsu c;
    public final fcsu d;
    private final awgx e;
    private final fcyh f;
    private final fdjx g;
    private final awzf h;
    private final awyu i;
    private final fcsu j;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public awiz(awgx awgxVar, awgx awgxVar2, fcsu fcsuVar, fcsu fcsuVar2, fcyh fcyhVar, fdjx fdjxVar, awzf awzfVar, awyu awyuVar, fcsu fcsuVar3) {
        awgxVar.getClass();
        awgxVar2.getClass();
        fcsuVar.getClass();
        fcsuVar2.getClass();
        fcyhVar.getClass();
        fdjxVar.getClass();
        awzfVar.getClass();
        awyuVar.getClass();
        fcsuVar3.getClass();
        this.e = awgxVar;
        this.b = awgxVar2;
        this.c = fcsuVar;
        this.d = fcsuVar2;
        this.f = fcyhVar;
        this.g = fdjxVar;
        this.h = awzfVar;
        this.i = awyuVar;
        this.j = fcsuVar3;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final Object k(String str, awja awjaVar, fcxy fcxyVar) {
        return this.b.b(str, new awiv(this, str, awjaVar, null), fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.awjh
    public final eiju a(aubq aubqVar) {
        return auvw.c(this.g, fcyi.a, fdjz.a, new awio(this, aubqVar, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.awjh
    public final eiju b(awjl awjlVar) {
        return auvw.c(this.g, fcyi.a, fdjz.a, new awir(this, awjlVar, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.awjh
    public final Object c(aubq aubqVar, fcxy fcxyVar) {
        int i = aubqVar.c;
        aubp aubpVarB = aubp.b(i);
        if (aubpVarB == null) {
            aubpVarB = aubp.UNKNOWN_TYPE;
        }
        if (aubpVarB == aubp.GROUP) {
            throw new IllegalArgumentException("Group type not supported.");
        }
        String str = aubqVar.d;
        str.getClass();
        awin awinVar = new awin();
        aubp aubpVarB2 = aubp.b(i);
        if (aubpVarB2 == null) {
            aubpVarB2 = aubp.UNKNOWN_TYPE;
        }
        awja awjaVarApply = awinVar.apply(aubpVarB2);
        awjaVarApply.getClass();
        return k(str, awjaVarApply, fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.awjh
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(axcm axcmVar, fcxy fcxyVar) throws Throwable {
        awip awipVar;
        if (fcxyVar instanceof awip) {
            awipVar = (awip) fcxyVar;
            int i = awipVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                awipVar.c = i - Integer.MIN_VALUE;
            } else {
                awipVar = new awip(this, fcxyVar);
            }
        }
        Object objG = awipVar.a;
        Object obj = fcyl.a;
        int i2 = awipVar.c;
        if (i2 == 0) {
            fctl.b(objG);
            awzf awzfVar = this.h;
            awipVar.c = 1;
            objG = awzfVar.g(axcmVar, awipVar);
            if (objG != obj) {
            }
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objG);
            return objG;
        }
        fctl.b(objG);
        awxn awxnVar = (awxn) objG;
        if (awxnVar.a() != awxl.a) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        Optional optionalC = this.i.a(awxnVar).c();
        optionalC.getClass();
        String str = (String) fdct.b(optionalC);
        if (str == null || !((crmx) this.d.b()).I(str)) {
            return null;
        }
        awja awjaVar = awja.a;
        awipVar.c = 2;
        Object objK = k(str, awjaVar, awipVar);
        return objK == obj ? obj : objK;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.awjh
    public final Object e(awjl awjlVar, fcxy fcxyVar) {
        return this.e.b(awjlVar, new awiq(awjlVar, this, null), fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.awjh
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(Iterable iterable, fcxy fcxyVar) throws Throwable {
        awis awisVar;
        if (fcxyVar instanceof awis) {
            awisVar = (awis) fcxyVar;
            int i = awisVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                awisVar.c = i - Integer.MIN_VALUE;
            } else {
                awisVar = new awis(this, fcxyVar);
            }
        }
        Object objC = awisVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = awisVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            awgx awgxVar = this.e;
            Set setAv = fcva.av(iterable);
            awit awitVar = new awit(this, null);
            awisVar.c = 1;
            objC = awgxVar.c(setAv, awitVar, awisVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
        }
        return fcva.ao(((Map) objC).values());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.awjh
    public final Object g(ezol ezolVar, fcxy fcxyVar) {
        awja awjaVar;
        String str = ezolVar.c;
        str.getClass();
        felm felmVarB = felm.b(ezolVar.b);
        if (felmVarB == null) {
            felmVarB = felm.UNRECOGNIZED;
        }
        int iOrdinal = felmVarB.ordinal();
        if (iOrdinal == 1) {
            awjaVar = awja.a;
        } else if (iOrdinal == 2) {
            awjaVar = awja.c;
        } else if (iOrdinal == 10) {
            awjaVar = awja.b;
        } else {
            if (iOrdinal != 41) {
                felm felmVarB2 = felm.b(ezolVar.b);
                if (felmVarB2 == null) {
                    felmVarB2 = felm.UNRECOGNIZED;
                }
                throw new IllegalArgumentException(a.h(felmVarB2, "Tachyon ID type ", " cannot be converted to a Destination AddressType."));
            }
            awjaVar = awja.d;
        }
        return k(str, awjaVar, fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x008b, code lost:
    
        if (r11 == r1) goto L25;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object h(String str, awja awjaVar, fcxy fcxyVar) {
        awiu awiuVar;
        if (fcxyVar instanceof awiu) {
            awiuVar = (awiu) fcxyVar;
            int i = awiuVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                awiuVar.c = i - Integer.MIN_VALUE;
            } else {
                awiuVar = new awiu(this, fcxyVar);
            }
        }
        Object objB = awiuVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = awiuVar.c;
        if (i2 == 0) {
            fctl.b(objB);
            awiuVar.d = str;
            awiuVar.e = awjaVar;
            awiuVar.c = 1;
            Object objA = fdin.a(eicg.a(this.f), new awiy(null, awjaVar, str, this), awiuVar);
            if (objA != fcylVar) {
                objA = fctx.a;
            }
            if (objA != fcylVar) {
            }
            return fcylVar;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objB);
            awgx awgxVar = this.e;
            awjb awjbVar = (awjb) objB;
            awjl awjlVar = awjbVar.a;
            awgxVar.d(awjlVar, awjbVar);
            return awjlVar;
        }
        awjaVar = awiuVar.e;
        str = awiuVar.d;
        fctl.b(objB);
        ekrw ekrwVarE = a.e();
        ekrwVarE.X(eksq.a, "BugleCME");
        ((ekrd) ekrwVarE.h("com/google/android/apps/messaging/shared/core/destination/CachingDestinationManager", "matchExactOrCreate", 153, "CachingDestinationManager.kt")).q("Cache miss matching destination. Loading from database.");
        awjc awjcVar = (awjc) this.c.b();
        awiuVar.d = null;
        awiuVar.e = null;
        awiuVar.c = 2;
        objB = awjcVar.b(str, awjaVar, awiuVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.awjh
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object i(awjl awjlVar, fcxy fcxyVar) throws Throwable {
        awiw awiwVar;
        if (fcxyVar instanceof awiw) {
            awiwVar = (awiw) fcxyVar;
            int i = awiwVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                awiwVar.c = i - Integer.MIN_VALUE;
            } else {
                awiwVar = new awiw(this, fcxyVar);
            }
        }
        Object objE = awiwVar.a;
        Object obj = fcyl.a;
        int i2 = awiwVar.c;
        if (i2 == 0) {
            fctl.b(objE);
            awiwVar.d = awjlVar;
            awiwVar.c = 1;
            objE = e(awjlVar, awiwVar);
            if (objE != obj) {
            }
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objE);
            return objE;
        }
        awjlVar = awiwVar.d;
        fctl.b(objE);
        awjb awjbVar = (awjb) objE;
        int iOrdinal = awjbVar.b.ordinal();
        if (iOrdinal == 0) {
            aubn aubnVar = (aubn) aubq.a.createBuilder();
            aubnVar.getClass();
            aubr.b(awjbVar.c, aubnVar);
            aubr.c(aubp.PHONE, aubnVar);
            return aubr.a(aubnVar);
        }
        if (iOrdinal == 1) {
            aubn aubnVar2 = (aubn) aubq.a.createBuilder();
            aubnVar2.getClass();
            aubr.b(awjbVar.c, aubnVar2);
            aubr.c(aubp.BOT, aubnVar2);
            return aubr.a(aubnVar2);
        }
        if (iOrdinal == 2) {
            awiwVar.d = null;
            awiwVar.c = 2;
            Object objJ = j(awjlVar, awiwVar);
            return objJ == obj ? obj : objJ;
        }
        if (iOrdinal != 3) {
            throw new fctg();
        }
        aubn aubnVar3 = (aubn) aubq.a.createBuilder();
        aubnVar3.getClass();
        aubr.b(awjbVar.c, aubnVar3);
        aubr.c(aubp.EMERGENCY, aubnVar3);
        return aubr.a(aubnVar3);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0059, code lost:
    
        if (r7 != r1) goto L20;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object j(awjl awjlVar, fcxy fcxyVar) throws Throwable {
        awix awixVar;
        if (fcxyVar instanceof awix) {
            awixVar = (awix) fcxyVar;
            int i = awixVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                awixVar.c = i - Integer.MIN_VALUE;
            } else {
                awixVar = new awix(this, fcxyVar);
            }
        }
        Object objK = awixVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = awixVar.c;
        if (i2 == 0) {
            fctl.b(objK);
            awnf awnfVar = (awnf) this.j.b();
            awixVar.c = 1;
            objK = awnfVar.k(awjlVar, awixVar);
            if (objK != fcylVar) {
            }
            return fcylVar;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objK);
            aubq aubqVar = ((awmp) objK).a().d;
            if (aubqVar == null) {
                aubqVar = aubq.a;
            }
            aubqVar.getClass();
            return aubqVar;
        }
        fctl.b(objK);
        awnf awnfVar2 = (awnf) this.j.b();
        awixVar.c = 2;
        objK = awnfVar2.h((awpx) objK, awixVar);
    }
}
