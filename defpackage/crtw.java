package defpackage;

import com.google.android.apps.messaging.shared.datamodel.data.common.MessageCoreData;
import j$.time.Duration;
import j$.time.Instant;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class crtw {
    public static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/util/spam/SpamPrechecker");
    public final fcsu b;
    public final fcsu c;
    public final fdjx d;
    private final fcsu e;
    private final fcsu f;
    private final fcsu g;
    private final fcyh h;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public crtw(fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, fcsu fcsuVar4, fcsu fcsuVar5, fcyh fcyhVar, fdjx fdjxVar) {
        fcsuVar.getClass();
        fcsuVar2.getClass();
        fcsuVar3.getClass();
        fcsuVar4.getClass();
        fcsuVar5.getClass();
        fcyhVar.getClass();
        fdjxVar.getClass();
        this.e = fcsuVar;
        this.f = fcsuVar2;
        this.b = fcsuVar3;
        this.g = fcsuVar4;
        this.c = fcsuVar5;
        this.h = fcyhVar;
        this.d = fdjxVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r2v13, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r4v8, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r6v4, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r7v9, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(MessageCoreData messageCoreData, csoc csocVar, fcxy fcxyVar) {
        crts crtsVar;
        int i;
        csoc csocVar2;
        boolean zE;
        MessageCoreData messageCoreData2;
        int i2;
        MessageCoreData messageCoreData3;
        csoc csocVar3;
        MessageCoreData messageCoreData4;
        MessageCoreData messageCoreData5;
        int days;
        boolean z;
        MessageCoreData messageCoreData6;
        MessageCoreData messageCoreData7;
        if (fcxyVar instanceof crts) {
            crtsVar = (crts) fcxyVar;
            int i3 = crtsVar.h;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                crtsVar.h = i3 - Integer.MIN_VALUE;
            } else {
                crtsVar = new crts(this, fcxyVar);
            }
        }
        Object obj = crtsVar.f;
        fcyl fcylVar = fcyl.a;
        int i4 = crtsVar.h;
        if (i4 == 0) {
            fctl.b(obj);
            fcsu fcsuVar = this.b;
            MessageCoreData messageCoreDataJ = ((baxe) fcsuVar.b()).j(messageCoreData.A());
            MessageCoreData messageCoreDataK = ((baxe) fcsuVar.b()).k(messageCoreData.A(), 0L);
            int iD = baxe.d(messageCoreData.A());
            if (!crxi.a()) {
                i = iD;
                csocVar2 = csocVar;
                zE = ((csel) this.e.b()).e();
                messageCoreData2 = messageCoreData;
                messageCoreData5 = messageCoreDataK;
                messageCoreData4 = messageCoreDataJ;
                boolean zI = csocVar2.i();
                days = 0;
                boolean z2 = csocVar2.k() && csocVar2.b().e();
                boolean z3 = messageCoreData4 == null && messageCoreData4.cS();
                if (fdbq.f(messageCoreData4 == null ? messageCoreData4.C() : null, messageCoreData2.C())) {
                    z = true;
                } else {
                    if (!fdbq.f(messageCoreData5 != null ? messageCoreData5.C() : null, messageCoreData2.C())) {
                        z = false;
                    }
                }
                boolean zA = csocVar2.a().A();
                if (messageCoreData4 != null && messageCoreData2 != null) {
                    days = (int) Duration.between(Instant.ofEpochMilli(!messageCoreData4.cK() ? messageCoreData4.o() : messageCoreData4.r()), Instant.ofEpochMilli(!messageCoreData2.cK() ? messageCoreData2.o() : messageCoreData2.r())).toDays();
                }
                return new csef(zE, zI, z2, z3, z, zA, i, days, csocVar2.a());
            }
            csei cseiVar = (csei) this.f.b();
            crtsVar.a = messageCoreData;
            crtsVar.b = csocVar;
            crtsVar.c = messageCoreDataJ;
            crtsVar.d = messageCoreDataK;
            crtsVar.e = iD;
            crtsVar.h = 1;
            Object objB = cseiVar.b(crtsVar);
            if (objB == fcylVar) {
                return fcylVar;
            }
            i2 = iD;
            obj = objB;
            messageCoreData3 = messageCoreData;
            csocVar3 = csocVar;
            messageCoreData7 = messageCoreDataK;
            messageCoreData6 = messageCoreDataJ;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i2 = crtsVar.e;
            Object obj2 = crtsVar.d;
            Object obj3 = crtsVar.c;
            Object obj4 = crtsVar.b;
            Object obj5 = crtsVar.a;
            fctl.b(obj);
            messageCoreData3 = obj5;
            messageCoreData7 = obj2;
            messageCoreData6 = obj3;
            csocVar3 = obj4;
        }
        zE = ((Boolean) obj).booleanValue();
        i = i2;
        messageCoreData2 = messageCoreData3;
        messageCoreData5 = messageCoreData7;
        messageCoreData4 = messageCoreData6;
        csocVar2 = csocVar3;
        boolean zI2 = csocVar2.i();
        days = 0;
        if (csocVar2.k()) {
        }
        if (messageCoreData4 == null) {
        }
        if (fdbq.f(messageCoreData4 == null ? messageCoreData4.C() : null, messageCoreData2.C())) {
        }
        boolean zA2 = csocVar2.a().A();
        if (messageCoreData4 != null) {
            days = (int) Duration.between(Instant.ofEpochMilli(!messageCoreData4.cK() ? messageCoreData4.o() : messageCoreData4.r()), Instant.ofEpochMilli(!messageCoreData2.cK() ? messageCoreData2.o() : messageCoreData2.r())).toDays();
        }
        return new csef(zE, zI2, z2, z3, z, zA2, i, days, csocVar2.a());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(MessageCoreData messageCoreData, fcxy fcxyVar) {
        crtt crttVar;
        String strAB;
        if (fcxyVar instanceof crtt) {
            crttVar = (crtt) fcxyVar;
            int i = crttVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                crttVar.c = i - Integer.MIN_VALUE;
            } else {
                crttVar = new crtt(this, fcxyVar);
            }
        }
        Object objC = crttVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = crttVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            strAB = messageCoreData.aB();
            if (strAB == null || fdgn.H(strAB)) {
                ekrw ekrwVarJ = a.j();
                ekrwVarJ.X(eksq.a, "BugleSpam");
                ((ekrd) ekrwVarJ.h("com/google/android/apps/messaging/shared/util/spam/SpamPrechecker", "getSuspectedSpammer", 91, "SpamPrechecker.kt")).q("Failed to get existing participant with null ID");
                return null;
            }
            csqi csqiVar = (csqi) this.g.b();
            cspo cspoVar = new cspo(strAB);
            crttVar.d = strAB;
            crttVar.c = 1;
            objC = csqiVar.c(cspoVar, crttVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            strAB = crttVar.d;
            fctl.b(objC);
        }
        csoc csocVar = (csoc) objC;
        if (csocVar == null) {
            ekrw ekrwVarJ2 = a.j();
            ekrwVarJ2.X(eksq.a, "BugleSpam");
            ((ekrd) ekrwVarJ2.h("com/google/android/apps/messaging/shared/util/spam/SpamPrechecker", "getSuspectedSpammer", 102, "SpamPrechecker.kt")).t("Failed to get existing participant with ID %s", cqcv.b(strAB));
        }
        return csocVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object c(MessageCoreData messageCoreData, fcxy fcxyVar) {
        if (messageCoreData.cK()) {
            return fdin.a(eicg.a(this.h), new crtu(null, this, messageCoreData), fcxyVar);
        }
        return null;
    }
}
