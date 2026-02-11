package defpackage;

import android.content.Context;
import android.util.Log;
import com.android.vcard.VCardConfig;
import com.google.android.gms.clearcut.internal.BatchedLogErrorParcelable;
import com.google.android.gms.clearcut.internal.IClearcutLoggerService;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.Status;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class dcav extends dcfm implements dbym {
    public static final AtomicBoolean a = new AtomicBoolean(false);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dcav(Context context) {
        dcfe dcfeVar = dbyl.c;
        dcez dcezVar = dcfa.q;
        dcfk dcfkVar = new dcfk();
        dcfkVar.a = new dcgk();
        super(context, dcfeVar, dcezVar, dcfkVar.a());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static boolean e(ListenableFuture listenableFuture) {
        if (listenableFuture.isDone() && !listenableFuture.isCancelled()) {
            try {
                eote.a(listenableFuture);
                return true;
            } catch (RuntimeException | ExecutionException unused) {
            }
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final defn o(dbyd dbydVar, final dbye dbyeVar) {
        return dbyeVar != null ? p(dbydVar, new ejvr() { // from class: dcam
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejvr
            public final Object apply(Object obj) {
                dbzy dbzyVar;
                final dbyd dbydVar2 = (dbyd) obj;
                ListenableFuture listenableFutureD = dbydVar2.d(dbyeVar);
                boolean zE = dcav.e(listenableFutureD);
                final dcav dcavVar = this.a;
                if (!zE) {
                    return drgf.a(listenableFutureD).e(eoqg.a, new deeq() { // from class: dcao
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.deeq
                        public final Object a(defn defnVar) {
                            dbzy dbzyVar2;
                            if (defnVar.m()) {
                                dbzyVar2 = (dbzy) defnVar.i();
                            } else {
                                Log.e("ClearcutLoggerApiImpl", "Error sampling log.", defnVar.h());
                                dbzyVar2 = dbzy.b;
                            }
                            return dcavVar.d(dbydVar2, dbzyVar2);
                        }
                    });
                }
                try {
                    dbzyVar = (dbzy) eote.a(listenableFutureD);
                } catch (ExecutionException unused) {
                    dbzyVar = dbzy.b;
                }
                return dcavVar.d(dbydVar2, dbzyVar);
            }
        }) : p(dbydVar, new ejvr() { // from class: dcan
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejvr
            public final Object apply(Object obj) {
                return this.a.d((dbyd) obj, dbzy.d);
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:24:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x008d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static final defn p(final dbyd dbydVar, final ejvr ejvrVar) {
        eyen eyenVar;
        eyen eyenVar2;
        eyen eyenVar3;
        ListenableFuture listenableFutureF;
        if (dbydVar.o) {
            Log.e("AbstractLogEventBuilder", "resolveComplianceData should not be invoked more than once per log.");
            listenableFutureF = eorv.a;
        } else {
            dbydVar.o = true;
            dbyw dbywVar = dbydVar.n;
            if (dbywVar == null || dbywVar.b() != eyen.EVENT_OVERRIDE) {
                dbyu dbyuVar = dbydVar.a.l;
                dbyw dbywVarA = dbyuVar != null ? dbyuVar.a() : null;
                if (dbywVarA != null && (eyenVar2 = ((dbyf) dbywVarA).a) != (eyenVar = eyen.LOGGER_OVERRIDE_PROVIDER) && eyenVar2 != (eyenVar3 = eyen.LOGGER_DEFERRING_PROVIDER)) {
                    Log.e("AbstractLogEventBuilder", "The provided logger-level ProductIdOrigin value " + eyenVar2.toString() + " is not one of the values expected for a logger-level provider: " + String.valueOf(eyenVar) + " or " + String.valueOf(eyenVar3));
                    dbywVarA = null;
                }
                if (dbywVarA != null) {
                    if (((dbyf) dbywVarA).a == eyen.LOGGER_OVERRIDE_PROVIDER) {
                        dbydVar.f(dbywVarA);
                    } else {
                        dbyw dbywVar2 = dbydVar.m;
                        if (dbywVar2 != null) {
                            if (((dbyf) dbywVar2).a == eyen.CPS_APP_PROCESS_GLOBAL_PROVIDER) {
                                dbydVar.f(dbywVar2);
                            } else if (dbywVar != null) {
                                dbydVar.f(dbywVar);
                            } else if (dbywVarA != null) {
                                dbydVar.f(dbywVarA);
                            } else if (dbywVar2 != null) {
                                dbydVar.f(dbywVar2);
                            }
                        }
                    }
                }
            } else {
                dbydVar.f(dbywVar);
            }
            if (dbydVar.a.e()) {
                listenableFutureF = eorv.a;
            } else {
                final ListenableFuture listenableFutureI = eork.i(null);
                eooz eoozVar = new eooz() { // from class: dbyb
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.eooz
                    public final ListenableFuture a(Object obj) {
                        return ((dbyx) obj) != null ? listenableFutureI : eork.i(null);
                    }
                };
                eoqg eoqgVar = eoqg.a;
                listenableFutureF = eooq.f(eooq.g(listenableFutureI, eoozVar, eoqgVar), new ejvr() { // from class: dbyc
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    /* JADX DEBUG: Multi-variable search result rejected for r1v4, resolved type: BuilderType */
                    /* JADX DEBUG: Multi-variable search result rejected for r6v8, resolved type: MessageType */
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // defpackage.ejvr
                    public final Object apply(Object obj) {
                        dbyx dbyxVar = (dbyx) obj;
                        if (dbyxVar == null) {
                            return null;
                        }
                        eyeh eyehVar = dbydVar.b;
                        eyeo eyeoVar = ((eyei) eyehVar.instance).m;
                        if (eyeoVar == null) {
                            eyeoVar = eyeo.a;
                        }
                        eyel eyelVar = (eyel) eyeoVar.toBuilder();
                        eyeo eyeoVar2 = ((eyei) eyehVar.instance).m;
                        if (eyeoVar2 == null) {
                            eyeoVar2 = eyeo.a;
                        }
                        etoz etozVar = eyeoVar2.e;
                        if (etozVar == null) {
                            etozVar = etoz.a;
                        }
                        etoy etoyVar = (etoy) etozVar.toBuilder();
                        String strB = dbyxVar.b();
                        etoyVar.copyOnWrite();
                        etoz etozVar2 = (etoz) etoyVar.instance;
                        strB.getClass();
                        etozVar2.c = strB;
                        etox etoxVarA = dbyxVar.a();
                        etoyVar.copyOnWrite();
                        etoz etozVar3 = (etoz) etoyVar.instance;
                        etoxVarA.getClass();
                        etozVar3.d = etoxVarA;
                        etozVar3.b |= 1;
                        eyelVar.copyOnWrite();
                        eyeo eyeoVar3 = (eyeo) eyelVar.instance;
                        etoz etozVar4 = (etoz) etoyVar.build();
                        etozVar4.getClass();
                        eyeoVar3.e = etozVar4;
                        eyeoVar3.b |= 4;
                        eyeo eyeoVar4 = (eyeo) eyelVar.build();
                        eyehVar.copyOnWrite();
                        eyei eyeiVar = (eyei) eyehVar.instance;
                        eyeoVar4.getClass();
                        eyeiVar.m = eyeoVar4;
                        eyeiVar.b |= VCardConfig.FLAG_REFRAIN_QP_TO_NAME_PROPERTIES;
                        return null;
                    }
                }, eoqgVar);
            }
        }
        return e(listenableFutureF) ? (defn) ejvrVar.apply(dbydVar) : drgf.a(listenableFutureF).e(eoqg.a, new deeq() { // from class: dcak
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.deeq
            public final Object a(defn defnVar) {
                AtomicBoolean atomicBoolean = dcav.a;
                if (defnVar.m()) {
                    return (defn) ejvrVar.apply(dbydVar);
                }
                Log.e("ClearcutLoggerApiImpl", "Error resolving compliance data.", defnVar.h());
                return defnVar;
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dbym
    public final defn a(dbyk dbykVar) {
        return o(dbykVar, ((dbyl) dbykVar.a).o);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dbym
    public final defn b(dcaf dcafVar) {
        return o(dcafVar, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dbym
    public final void c(TimeUnit timeUnit) {
        try {
            degc.g(j(new dcap()), 1100L, timeUnit);
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
        } catch (ExecutionException | TimeoutException unused2) {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final defn d(dbyd dbydVar, dbzy dbzyVar) {
        dcau dcauVar = new dcau(this, dbydVar, this.k, dbzyVar);
        super.n(2, dcauVar);
        return dclg.b(dcauVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void f(final BatchedLogErrorParcelable batchedLogErrorParcelable) {
        if (batchedLogErrorParcelable.a.isEmpty()) {
            degc.c(Status.a);
            return;
        }
        dciz dcizVar = new dciz();
        dcizVar.a = new dcir() { // from class: dcal
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.dcir
            public final void a(Object obj, Object obj2) {
                AtomicBoolean atomicBoolean = dcav.a;
                ((IClearcutLoggerService) ((dcaw) obj).w()).logError(new dcaq((defr) obj2), batchedLogErrorParcelable);
            }
        };
        dcizVar.b = new Feature[]{dbzu.a};
        dcizVar.b();
        i(dcizVar.a());
    }
}
