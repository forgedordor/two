package defpackage;

import io.grpc.Status;
import io.grpc.StatusException;
import j$.time.Instant;
import java.util.Set;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class clkk extends dbcx {
    public static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/satelliteapi/incoming/datagramnotificationservice/DatagramNotificationServiceImpl");
    public final clhb b;
    private final fcyh d;
    private final cogw e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public clkk(fcyh fcyhVar, clhb clhbVar, cogw cogwVar) {
        super(fcyhVar);
        fcyhVar.getClass();
        cogwVar.getClass();
        this.d = fcyhVar;
        this.b = clhbVar;
        this.e = cogwVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final StatusException f(String str) {
        return Status.e.withDescription(str).asException();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(clng clngVar, fcxy fcxyVar) {
        clke clkeVar;
        if (fcxyVar instanceof clke) {
            clkeVar = (clke) fcxyVar;
            int i = clkeVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                clkeVar.c = i - Integer.MIN_VALUE;
            } else {
                clkeVar = new clke(this, fcxyVar);
            }
        }
        Object objA = clkeVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = clkeVar.c;
        if (i2 == 0) {
            fctl.b(objA);
            fcyh fcyhVarA = eicg.a(this.d);
            clkf clkfVar = new clkf(null, this, clngVar);
            clkeVar.c = 1;
            objA = fdin.a(fcyhVarA, clkfVar, clkeVar);
            if (objA == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objA);
        }
        return ((fctk) objA).a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(clnq clnqVar, fcxy fcxyVar) {
        clkg clkgVar;
        if (fcxyVar instanceof clkg) {
            clkgVar = (clkg) fcxyVar;
            int i = clkgVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                clkgVar.c = i - Integer.MIN_VALUE;
            } else {
                clkgVar = new clkg(this, fcxyVar);
            }
        }
        Object objA = clkgVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = clkgVar.c;
        if (i2 == 0) {
            fctl.b(objA);
            fcyh fcyhVarA = eicg.a(this.d);
            clkh clkhVar = new clkh(null, this, clnqVar);
            clkgVar.c = 1;
            objA = fdin.a(fcyhVarA, clkhVar, clkgVar);
            if (objA == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objA);
        }
        return ((fctk) objA).a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.dbcx
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(dbdn dbdnVar, fcxy fcxyVar) throws Throwable {
        clki clkiVar;
        Object objC;
        if (fcxyVar instanceof clki) {
            clkiVar = (clki) fcxyVar;
            int i = clkiVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                clkiVar.c = i - Integer.MIN_VALUE;
            } else {
                clkiVar = new clki(this, fcxyVar);
            }
        }
        Object obj = clkiVar.a;
        Object obj2 = fcyl.a;
        int i2 = clkiVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            ekrw ekrwVarH = a.h();
            ekrwVarH.X(eksq.a, "BugleSatellite");
            ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/satelliteapi/incoming/datagramnotificationservice/DatagramNotificationServiceImpl", "onDatagramSent", 58, "DatagramNotificationServiceImpl.kt")).t("Processing OnDatagramSentRequest, datagram[id:%s]", dbdnVar.b);
            String str = dbdnVar.b;
            str.getClass();
            if (str.length() == 0) {
                throw Status.e.withDescription("Failed to process sent message, datagramId is missing").asException();
            }
            clno clnoVar = (clno) clnq.a.createBuilder();
            clnoVar.getClass();
            clmi clmiVar = (clmi) clmj.a.createBuilder();
            clmiVar.getClass();
            String str2 = dbdnVar.b;
            str2.getClass();
            clmk.b(str2, clmiVar);
            clmj clmjVarA = clmk.a(clmiVar);
            clnoVar.copyOnWrite();
            clnq clnqVar = (clnq) clnoVar.instance;
            clnqVar.c = clmjVarA;
            clnqVar.b |= 1;
            int i3 = dbdnVar.c;
            int i4 = 4;
            int i5 = i3 != 0 ? i3 != 1 ? i3 != 2 ? 0 : 4 : 3 : 2;
            if (i5 == 0) {
                i5 = 1;
            }
            int i6 = i5 - 2;
            if (i6 == 0) {
                i4 = 2;
            } else if (i6 == 1) {
                i4 = 3;
            } else if (i6 != 2) {
                i4 = 1;
            }
            clnoVar.copyOnWrite();
            clnq clnqVar2 = (clnq) clnoVar.instance;
            if (i4 == 1) {
                throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
            }
            clnqVar2.d = i4 - 2;
            clnqVar2.b |= 2;
            evsn evsnVarBuild = clnoVar.build();
            evsnVarBuild.getClass();
            clkiVar.c = 1;
            objC = c((clnq) evsnVarBuild, clkiVar);
            if (objC == obj2) {
                return obj2;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(obj);
            objC = ((fctk) obj).a;
        }
        Throwable thC = fctk.c(objC);
        if (thC != null) {
            throw Status.o.d(thC).asException();
        }
        dbdo dbdoVar = (dbdo) dbdp.a.createBuilder();
        dbdoVar.getClass();
        evsn evsnVarBuild2 = dbdoVar.build();
        evsnVarBuild2.getClass();
        return (dbdp) evsnVarBuild2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    @Override // defpackage.dbcx
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(dbdr dbdrVar, fcxy fcxyVar) throws Throwable {
        clkj clkjVar;
        evvp evvpVarB;
        Object objB;
        if (fcxyVar instanceof clkj) {
            clkjVar = (clkj) fcxyVar;
            int i = clkjVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                clkjVar.c = i - Integer.MIN_VALUE;
            } else {
                clkjVar = new clkj(this, fcxyVar);
            }
        }
        Object obj = clkjVar.a;
        Object obj2 = fcyl.a;
        int i2 = clkjVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            ekrw ekrwVarH = a.h();
            ekrwVarH.X(eksq.a, "BugleSatellite");
            ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/satelliteapi/incoming/datagramnotificationservice/DatagramNotificationServiceImpl", "onReceiveDatagram", 68, "DatagramNotificationServiceImpl.kt")).t("Processing OnReceiveDatagramRequest for datagram[id:%s]", dbdrVar.c);
            String str = dbdrVar.c;
            str.getClass();
            if (str.length() == 0) {
                throw f("Missing datagramId in OnReceiveDatagramRequest");
            }
            try {
                dbfi dbfiVar = (dbfi) evsn.parseFrom(dbfi.a, dbdrVar.b, evrr.a());
                dbfiVar.getClass();
                String str2 = dbfiVar.b;
                str2.getClass();
                if (str2.length() == 0) {
                    throw f("OnReceiveDatagramRequest with empty or invalid message text for datagram[id:" + dbdrVar.c + "]");
                }
                dbej dbejVar = dbej.UNRECOGNIZED;
                Set setD = fcwm.d(dbej.UNKNOWN, dbejVar);
                dbek dbekVar = dbdrVar.d;
                if (dbekVar == null) {
                    dbekVar = dbek.a;
                }
                dbej dbejVarB = dbej.b(dbekVar.b);
                if (dbejVarB == null) {
                    dbejVarB = dbejVar;
                }
                if (setD.contains(dbejVarB)) {
                    dbek dbekVar2 = dbdrVar.d;
                    if (dbekVar2 == null) {
                        dbekVar2 = dbek.a;
                    }
                    dbej dbejVarB2 = dbej.b(dbekVar2.b);
                    if (dbejVarB2 != null) {
                        dbejVar = dbejVarB2;
                    }
                    throw f("Invalid sender: " + dbejVar.name() + " in OnReceiveDatagramRequest for datagram[id:" + dbdrVar.c + "]");
                }
                clnf clnfVar = (clnf) clng.a.createBuilder();
                clnfVar.getClass();
                clml clmlVar = (clml) clmm.a.createBuilder();
                clmlVar.getClass();
                String str3 = dbfiVar.b;
                str3.getClass();
                clmn.c(str3, clmlVar);
                dbek dbekVar3 = dbdrVar.d;
                if (dbekVar3 == null) {
                    dbekVar3 = dbek.a;
                }
                dbekVar3.getClass();
                clmn.b(clht.a(dbekVar3), clmlVar);
                clmm clmmVarA = clmn.a(clmlVar);
                clnfVar.copyOnWrite();
                clng clngVar = (clng) clnfVar.instance;
                clngVar.d = clmmVarA;
                clngVar.c = 2;
                clmi clmiVar = (clmi) clmj.a.createBuilder();
                clmiVar.getClass();
                String str4 = dbdrVar.c;
                str4.getClass();
                clmk.b(str4, clmiVar);
                clmj clmjVarA = clmk.a(clmiVar);
                clnfVar.copyOnWrite();
                clng clngVar2 = (clng) clnfVar.instance;
                clngVar2.e = clmjVarA;
                clngVar2.b |= 1;
                evvp evvpVar = dbdrVar.e;
                if (evvpVar == null) {
                    evvpVar = evvp.a;
                }
                if (evvpVar.b < 1716579811) {
                    Instant instantF = this.e.f();
                    instantF.getClass();
                    evvpVarB = evxd.b(instantF);
                } else {
                    evvpVarB = dbdrVar.e;
                    if (evvpVarB == null) {
                        evvpVarB = evvp.a;
                    }
                    evvpVarB.getClass();
                }
                evvpVarB.getClass();
                clnfVar.copyOnWrite();
                clng clngVar3 = (clng) clnfVar.instance;
                clngVar3.f = evvpVarB;
                clngVar3.b |= 2;
                evsn evsnVarBuild = clnfVar.build();
                evsnVarBuild.getClass();
                clkjVar.c = 1;
                objB = b((clng) evsnVarBuild, clkjVar);
                if (objB == obj2) {
                    return obj2;
                }
            } catch (evtj e) {
                throw Status.e.d(new IllegalArgumentException("Failed to parse EmergencyServiceProviderMessage, invalid message for datagram[id:" + dbdrVar.c + "]", e)).asException();
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(obj);
            objB = ((fctk) obj).a;
        }
        Throwable thC = fctk.c(objB);
        if (thC != null) {
            throw Status.o.d(thC).asException();
        }
        dbds dbdsVar = (dbds) dbdt.a.createBuilder();
        dbdsVar.getClass();
        evsn evsnVarBuild2 = dbdsVar.build();
        evsnVarBuild2.getClass();
        return (dbdt) evsnVarBuild2;
    }
}
