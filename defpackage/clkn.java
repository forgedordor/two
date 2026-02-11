package defpackage;

import io.grpc.Status;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class clkn extends dben {
    private static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/satelliteapi/incoming/satellitesessionstatenotificationservice/SatelliteSessionStateNotificationServiceImpl");
    private final clhb b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public clkn(fcyh fcyhVar, clhb clhbVar) {
        super(fcyhVar);
        fcyhVar.getClass();
        this.b = clhbVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(clnk clnkVar, fcxy fcxyVar) {
        clkl clklVar;
        if (fcxyVar instanceof clkl) {
            clklVar = (clkl) fcxyVar;
            int i = clklVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                clklVar.c = i - Integer.MIN_VALUE;
            } else {
                clklVar = new clkl(this, fcxyVar);
            }
        }
        Object obj = clklVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = clklVar.c;
        if (i2 != 0) {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(obj);
            return obj;
        }
        fctl.b(obj);
        clod clodVar = clnkVar.c;
        if (clodVar == null) {
            clodVar = clod.a;
        }
        cloc clocVarB = cloc.b(clodVar.c);
        if (clocVarB == null) {
            clocVarB = cloc.UNRECOGNIZED;
        }
        if (clocVarB != cloc.SESSION_STATUS_UNKNOWN) {
            clhb clhbVar = this.b;
            clklVar.c = 1;
            Object objB = clhbVar.b(clnkVar, clklVar);
            return objB == fcylVar ? fcylVar : objB;
        }
        Status status = Status.e;
        clod clodVar2 = clnkVar.c;
        if (clodVar2 == null) {
            clodVar2 = clod.a;
        }
        cloc clocVarB2 = cloc.b(clodVar2.c);
        if (clocVarB2 == null) {
            clocVarB2 = cloc.UNRECOGNIZED;
        }
        return fctl.a(status.withDescription("Failed to process OnReceiveSessionStatusUpdateRequest, invalid session status: ".concat(String.valueOf(clocVarB2.name()))).asException());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.dben
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(dbdv dbdvVar, fcxy fcxyVar) throws Throwable {
        clkm clkmVar;
        Object objB;
        if (fcxyVar instanceof clkm) {
            clkmVar = (clkm) fcxyVar;
            int i = clkmVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                clkmVar.c = i - Integer.MIN_VALUE;
            } else {
                clkmVar = new clkm(this, fcxyVar);
            }
        }
        Object obj = clkmVar.a;
        Object obj2 = fcyl.a;
        int i2 = clkmVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            ekrw ekrwVarH = a.h();
            ekrwVarH.X(eksq.a, "BugleSatellite");
            ekrd ekrdVar = (ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/satelliteapi/incoming/satellitesessionstatenotificationservice/SatelliteSessionStateNotificationServiceImpl", "onSatelliteSessionStateChanged", 42, "SatelliteSessionStateNotificationServiceImpl.kt");
            int iB = dbes.b(dbdvVar.b);
            if (iB == 0) {
                iB = 1;
            }
            ekrdVar.t("Processing OnSatelliteSessionStateChangedRequest, {SatelliteSessionStatus: %s}", dbes.a(iB));
            try {
                clnj clnjVar = (clnj) clnk.a.createBuilder();
                clnjVar.getClass();
                clob clobVar = (clob) clod.a.createBuilder();
                clobVar.getClass();
                int iB2 = dbes.b(dbdvVar.b);
                if (iB2 == 0) {
                    iB2 = 1;
                }
                cloe.b(clhu.a(iB2), clobVar);
                clod clodVarA = cloe.a(clobVar);
                clnjVar.copyOnWrite();
                clnk clnkVar = (clnk) clnjVar.instance;
                clnkVar.c = clodVarA;
                clnkVar.b |= 1;
                evsn evsnVarBuild = clnjVar.build();
                evsnVarBuild.getClass();
                clnk clnkVar2 = (clnk) evsnVarBuild;
                clkmVar.c = 1;
                objB = b(clnkVar2, clkmVar);
                if (objB == obj2) {
                    return obj2;
                }
            } catch (IllegalArgumentException unused) {
                Status status = Status.e;
                int iB3 = dbes.b(dbdvVar.b);
                throw status.withDescription("Failed to process OnReceiveSessionStatusUpdateRequest, invalid session status: ".concat(dbes.a(iB3 != 0 ? iB3 : 1))).asException();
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
            throw Status.o.d(thC.getCause()).withDescription(thC.getMessage()).asException();
        }
        dbdw dbdwVar = (dbdw) dbdx.a.createBuilder();
        dbdwVar.getClass();
        evsn evsnVarBuild2 = dbdwVar.build();
        evsnVarBuild2.getClass();
        return (dbdx) evsnVarBuild2;
    }
}
