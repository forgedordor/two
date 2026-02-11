package defpackage;

import android.content.Context;
import android.os.SystemClock;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.IStatusCallback;
import com.google.android.gms.notifications.capping.internal.INotificationsCappingService;
import com.google.common.util.concurrent.ListenableFuture;
import defpackage.dcjb;
import j$.time.Duration;
import j$.time.Instant;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dsaf implements drzq {
    public static final eksp a = eksp.c("GnpSdk");
    private final String b;
    private final dski c;
    private final eygg d;
    private final ddud e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dsaf(String str, dski dskiVar, ddud ddudVar, eygg eyggVar) {
        str.getClass();
        dskiVar.getClass();
        eyggVar.getClass();
        this.b = str;
        this.c = dskiVar;
        this.e = ddudVar;
        this.d = eyggVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.drzq
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(ethg ethgVar, ethr ethrVar, fcxy fcxyVar) throws Throwable {
        dsae dsaeVar;
        ethb ethbVar;
        etjv etjvVarB;
        if (fcxyVar instanceof dsae) {
            dsaeVar = (dsae) fcxyVar;
            int i = dsaeVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                dsaeVar.c = i - Integer.MIN_VALUE;
            } else {
                dsaeVar = new dsae(this, fcxyVar);
            }
        }
        Object objC = dsaeVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = dsaeVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            etjv etjvVarB2 = etjv.b(ethgVar.d);
            if (etjvVarB2 == null) {
                etjvVarB2 = etjv.UNRECOGNIZED;
            }
            etjvVarB2.getClass();
            Duration durationA = dsag.a(ethrVar, etjvVarB2);
            if (durationA != null) {
                etha ethaVar = (etha) ethb.a.createBuilder();
                ethaVar.getClass();
                evvp evvpVar = ethgVar.e;
                if (evvpVar == null) {
                    evvpVar = evvp.a;
                }
                evvpVar.getClass();
                Instant instantPlus = evxd.d(evvpVar).plus(durationA);
                evvp evvpVar2 = evxc.b;
                evvpVar2.getClass();
                evvp evvpVarB = evxd.b((Instant) fddu.o(instantPlus, evxd.d(evvpVar2)));
                ethaVar.copyOnWrite();
                ethb ethbVar2 = (ethb) ethaVar.instance;
                ethbVar2.d = evvpVarB;
                ethbVar2.b |= 1;
                etht ethtVar = ethgVar.c;
                if (ethtVar == null) {
                    ethtVar = etht.a;
                }
                int i3 = ethtVar.b;
                ethaVar.copyOnWrite();
                ((ethb) ethaVar.instance).c = i3;
                evsn evsnVarBuild = ethaVar.build();
                evsnVarBuild.getClass();
                ethbVar = (ethb) evsnVarBuild;
            } else {
                ethbVar = null;
            }
            if (ethbVar != null) {
                ListenableFuture listenableFutureD = this.c.d(String.valueOf(ethbVar.c), ethbVar);
                listenableFutureD.getClass();
                dsaeVar.d = ethgVar;
                dsaeVar.e = ethrVar;
                dsaeVar.c = 1;
                objC = fdxs.c(listenableFutureD, dsaeVar);
                if (objC == fcylVar) {
                    return fcylVar;
                }
            }
            etjvVarB = etjv.b(ethgVar.d);
            if (etjvVarB == null) {
                etjvVarB = etjv.UNRECOGNIZED;
            }
            if (etjvVarB == dsez.a) {
                ethrVar.getClass();
                if ((fbch.c() && ethrVar.e) || fbch.b()) {
                    etht ethtVar2 = ethgVar.c;
                    if (ethtVar2 == null) {
                        ethtVar2 = etht.a;
                    }
                    final long j = ethtVar2.b;
                    final Instant instantNow = Instant.now();
                    instantNow.getClass();
                    ddud ddudVar = this.e;
                    final long jElapsedRealtime = SystemClock.elapsedRealtime();
                    dciz dcizVar = new dciz();
                    dcizVar.b();
                    dcizVar.a = new dcir() { // from class: dduc
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.dcir
                        public final void a(Object obj, Object obj2) {
                            ddug ddugVar = (ddug) obj;
                            final defr defrVar = (defr) obj2;
                            IStatusCallback.Stub stub = new IStatusCallback.Stub() { // from class: com.google.android.gms.notifications.capping.internal.InternalNotificationsCappingClient$addNotificationImpression$1$callback$1
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // com.google.android.gms.common.api.internal.IStatusCallback
                                public void onResult(Status status) {
                                    status.getClass();
                                    dcjb.b(status, null, defrVar);
                                }
                            };
                            INotificationsCappingService iNotificationsCappingService = (INotificationsCappingService) ddugVar.w();
                            Context context = ddugVar.c;
                            iNotificationsCappingService.addNotificationImpression(stub, j, instantNow.toEpochMilli(), ddlh.a());
                        }
                    };
                    dcizVar.c = 34601;
                    defn defnVarJ = ddudVar.j(dcizVar.a());
                    final fdap fdapVar = new fdap() { // from class: dsab
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdap
                        public final Object invoke(Object obj) {
                            this.a.b(jElapsedRealtime, false);
                            return fctx.a;
                        }
                    };
                    defnVarJ.a(new defh() { // from class: dsac
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.defh
                        public final void e(Object obj) {
                            eksp ekspVar = dsaf.a;
                            fdapVar.invoke(obj);
                        }
                    });
                    defnVarJ.t(new defe() { // from class: dsad
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.defe
                        public final void d(Exception exc) {
                            this.a.b(jElapsedRealtime, true);
                            ((eksl) ((eksl) dsaf.a.j()).g(exc)).q("Failed to add notification impression to cross-app capping, API might not be available.");
                        }
                    });
                }
            }
            return fctx.a;
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ethr ethrVar2 = dsaeVar.e;
        ethg ethgVar2 = dsaeVar.d;
        fctl.b(objC);
        ethrVar = ethrVar2;
        ethgVar = ethgVar2;
        etjvVarB = etjv.b(ethgVar.d);
        if (etjvVarB == null) {
        }
        if (etjvVarB == dsez.a) {
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b(long j, boolean z) {
        ((ecog) ((dxtx) this.d.b()).v.get()).b(SystemClock.elapsedRealtime() - j, this.b, Boolean.valueOf(z));
    }
}
