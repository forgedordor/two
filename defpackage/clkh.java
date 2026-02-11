package defpackage;

import io.grpc.Status;
import java.io.Closeable;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class clkh extends fcyz implements fdat {
    int a;
    final /* synthetic */ clkk b;
    final /* synthetic */ clnq c;
    private /* synthetic */ Object d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public clkh(fcxy fcxyVar, clkk clkkVar, clnq clnqVar) {
        super(2, fcxyVar);
        this.b = clkkVar;
        this.c = clnqVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((clkh) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:7:0x0011 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:24:0x006d A[Catch: all -> 0x0011, TryCatch #0 {all -> 0x0011, blocks: (B:5:0x000d, B:15:0x0036, B:22:0x0046, B:24:0x006d, B:25:0x006f), top: B:33:0x0007 }] */
    /* JADX WARN: Type inference failed for: r0v0, types: [fcyl, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r0v3 */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        Closeable closeable;
        Exception e;
        clmj clmjVar;
        Object objA;
        ?? r0 = fcyl.a;
        try {
            if (this.a != 0) {
                closeable = (Closeable) this.d;
                try {
                    fctl.b(obj);
                } catch (Exception e2) {
                    e = e2;
                    ekrw ekrwVarI = clkk.a.i();
                    ekrwVarI.X(eksq.a, "BugleSatellite");
                    ekrd ekrdVar = (ekrd) ((ekrd) ekrwVarI).g(e).h("com/google/android/apps/messaging/shared/satelliteapi/incoming/datagramnotificationservice/DatagramNotificationServiceImpl$callOnSentSatelliteMessage-gIAlu-s$$inlined$withLegacyPropagatingContext$1", "invokeSuspend", 109, "DatagramNotificationServiceImpl.kt");
                    clmjVar = this.c.c;
                    if (clmjVar == null) {
                        clmjVar = clmj.a;
                    }
                    ekrdVar.t("Call IncomingSatelliteApi.onSentSatelliteMessage failed for datagram[id:%s]", clmjVar.c);
                    objA = fctl.a(Status.o.d(e).asException());
                    fczl.a(closeable, null);
                    return new fctk(objA);
                }
            } else {
                fctl.b(obj);
                eieu eieuVarH = eiiy.h("DatagramNotificationService.onDatagramSent");
                try {
                    clhb clhbVar = this.b.b;
                    clnq clnqVar = this.c;
                    this.d = eieuVarH;
                    this.a = 1;
                    Object objC = clhbVar.c(clnqVar, this);
                    if (objC == r0) {
                        return r0;
                    }
                    closeable = eieuVarH;
                    obj = objC;
                } catch (Exception e3) {
                    closeable = eieuVarH;
                    e = e3;
                    ekrw ekrwVarI2 = clkk.a.i();
                    ekrwVarI2.X(eksq.a, "BugleSatellite");
                    ekrd ekrdVar2 = (ekrd) ((ekrd) ekrwVarI2).g(e).h("com/google/android/apps/messaging/shared/satelliteapi/incoming/datagramnotificationservice/DatagramNotificationServiceImpl$callOnSentSatelliteMessage-gIAlu-s$$inlined$withLegacyPropagatingContext$1", "invokeSuspend", 109, "DatagramNotificationServiceImpl.kt");
                    clmjVar = this.c.c;
                    if (clmjVar == null) {
                    }
                    ekrdVar2.t("Call IncomingSatelliteApi.onSentSatelliteMessage failed for datagram[id:%s]", clmjVar.c);
                    objA = fctl.a(Status.o.d(e).asException());
                    fczl.a(closeable, null);
                    return new fctk(objA);
                } catch (Throwable th) {
                    r0 = eieuVarH;
                    th = th;
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        fczl.a(r0, th);
                        throw th2;
                    }
                }
            }
            objA = (clns) obj;
            fczl.a(closeable, null);
            return new fctk(objA);
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        clkh clkhVar = new clkh(fcxyVar, this.b, this.c);
        clkhVar.d = obj;
        return clkhVar;
    }
}
