package defpackage;

import android.content.Context;
import com.google.common.util.concurrent.ListenableFuture;
import defpackage.bvto;
import j$.util.Optional;
import j$.util.function.Function$CC;
import java.util.function.Function;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class bvto extends cayv {
    public final Context a;
    public final fcsu b;
    public final bvub c;
    public final ains d;
    private final bvkr e;
    private final eosc f;
    private final eosc g;
    private final fcsu h;

    /* compiled from: PG */
    interface a {
        bvto aN();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public bvto(Context context, fcsu fcsuVar, bvub bvubVar, bvkr bvkrVar, ains ainsVar, eosc eoscVar, eosc eoscVar2, fcsu fcsuVar2) {
        this.a = context;
        this.b = fcsuVar;
        this.c = bvubVar;
        this.e = bvkrVar;
        this.d = ainsVar;
        this.f = eoscVar;
        this.g = eoscVar2;
        this.h = fcsuVar2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cayv, defpackage.cazg
    public final caya a() {
        caxz caxzVarL = caya.l();
        caxzVarL.c(5);
        pzh pzhVar = new pzh();
        pzhVar.c(2);
        ((caxk) caxzVarL).a = pzhVar.a();
        return caxzVarL.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cazg
    public final eieu b() {
        return eiiy.k("ProcessUserAlertWorker");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cazg
    public final evuo d() {
        return bvtq.a.getParserForType();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cayv
    protected final /* bridge */ /* synthetic */ eiju j(cayy cayyVar, evuh evuhVar) {
        final bvtq bvtqVar = (bvtq) evuhVar;
        if (!((cdio) this.h.b()).a()) {
            return k(bvtqVar);
        }
        eiju eijuVarH = this.e.h();
        ejvr ejvrVar = new ejvr() { // from class: bvtm
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejvr
            public final Object apply(Object obj) {
                Optional optional = (Optional) obj;
                boolean zIsPresent = optional.isPresent();
                bvto bvtoVar = this.a;
                return zIsPresent ? ((bvto.a) ehlh.a(bvtoVar.a, bvto.a.class, (efwo) optional.get())).aN() : bvtoVar;
            }
        };
        eosc eoscVar = this.f;
        return eijuVarH.h(ejvrVar, eoscVar).i(new eooz() { // from class: bvtn
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.eooz
            public final ListenableFuture a(Object obj) {
                return ((bvto) obj).k(bvtqVar);
            }
        }, eoscVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0104 A[Catch: all -> 0x013b, TryCatch #1 {all -> 0x013b, blocks: (B:3:0x0006, B:5:0x000e, B:6:0x001f, B:8:0x0027, B:9:0x0029, B:11:0x002e, B:17:0x0038, B:19:0x0041, B:21:0x0072, B:34:0x00a0, B:37:0x00a6, B:38:0x00b5, B:40:0x00b9, B:41:0x00c9, B:43:0x00cd, B:44:0x00d6, B:46:0x00e4, B:49:0x00ea, B:51:0x00ee, B:52:0x00f1, B:23:0x0077, B:24:0x007a, B:26:0x0086, B:28:0x0092, B:29:0x0095, B:32:0x009b, B:33:0x009e, B:53:0x0100, B:55:0x0104, B:56:0x010d), top: B:67:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x010d A[Catch: all -> 0x013b, TRY_LEAVE, TryCatch #1 {all -> 0x013b, blocks: (B:3:0x0006, B:5:0x000e, B:6:0x001f, B:8:0x0027, B:9:0x0029, B:11:0x002e, B:17:0x0038, B:19:0x0041, B:21:0x0072, B:34:0x00a0, B:37:0x00a6, B:38:0x00b5, B:40:0x00b9, B:41:0x00c9, B:43:0x00cd, B:44:0x00d6, B:46:0x00e4, B:49:0x00ea, B:51:0x00ee, B:52:0x00f1, B:23:0x0077, B:24:0x007a, B:26:0x0086, B:28:0x0092, B:29:0x0095, B:32:0x009b, B:33:0x009e, B:53:0x0100, B:55:0x0104, B:56:0x010d), top: B:67:0x0006 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final eiju k(bvtq bvtqVar) {
        eiju eijuVarE;
        eieu eieuVarK = eiiy.k("ProcessUserAlertWorker.process");
        try {
            bvkr bvkrVar = this.e;
            if (bvkrVar.u()) {
                final epfy epfyVarB = epfy.b(bvtqVar.c);
                if (epfyVarB == null) {
                    epfyVarB = epfy.UNRECOGNIZED;
                }
                epfy epfyVar = epfy.MOBILE_DATA_CONNECTION;
                final boolean z = epfyVarB == epfyVar || epfyVarB == epfy.MOBILE_WIFI_CONNECTION;
                if (z) {
                    this.d.c("Bugle.Ditto.Connectivity.UpdateOnWorker.InnerStart.Count");
                }
                if (z) {
                    fcsu fcsuVar = this.b;
                    cqbm cqbmVar = ((bvsu) fcsuVar.b()).b;
                    int iC = ((cqey) cqbmVar.a()).c();
                    ((eksl) ((eksl) bvsu.a.h()).h("com/google/android/apps/messaging/shared/datamodel/ditto/workers/DittoNetworkConnectivity", "getCurrentConnectionState", 47, "DittoNetworkConnectivity.java")).r("Network type %d", iC);
                    bvst bvstVar = iC == 0 ? bvst.DATA : iC == 1 ? bvst.WIFI : ((cqey) cqbmVar.a()).r() ? ((cqey) cqbmVar.a()).p() ? bvst.DATA : bvst.WIFI : iC == -1 ? bvst.NO_NETWORK : bvst.NOT_CONNECTED;
                    if (bvstVar == bvst.UNKNOWN) {
                        this.d.e("Bugle.Ditto.Connectivity.UpdateOnWorker.Skip.Count", 1);
                        eijuVarE = eijx.e(cbcw.k());
                    } else if (bvstVar == bvst.NO_NETWORK) {
                        this.d.e("Bugle.Ditto.Connectivity.UpdateOnWorker.Skip.Count", 2);
                        eijuVarE = eijx.e(cbcw.k());
                    } else if (bvstVar == bvst.NOT_CONNECTED) {
                        eijuVarE = eijx.e(cbcw.m());
                    } else if (((bvsu) fcsuVar.b()).c.get() != bvstVar) {
                        if (bvstVar == bvst.DATA) {
                            epfyVarB = epfyVar;
                        } else if (bvstVar == bvst.WIFI) {
                            epfyVarB = epfy.MOBILE_WIFI_CONNECTION;
                        }
                        if (epfyVarB != epfy.ALERT_TYPE_UNKNOWN) {
                            eijuVarE = eijx.e(cbcw.k());
                        } else {
                            eiju eijuVarJ = bvkrVar.j(new Function() { // from class: bvtk
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // java.util.function.Function
                                /* renamed from: andThen */
                                public final /* synthetic */ Function mo536andThen(Function function) {
                                    return Function$CC.$default$andThen(this, function);
                                }

                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
                                @Override // java.util.function.Function
                                public final Object apply(Object obj) {
                                    String str;
                                    cfef cfefVarA;
                                    bvix bvixVar = (bvix) obj;
                                    ezol ezolVarD = bvixVar.d();
                                    String strE = bvixVar.e();
                                    bvub bvubVar = this.a.c;
                                    cema cemaVar = (cema) bvubVar.a.b();
                                    cemaVar.getClass();
                                    cfeh cfehVar = (cfeh) bvubVar.d.b();
                                    cfehVar.getClass();
                                    epfy epfyVar2 = epfyVarB;
                                    epfyVar2.getClass();
                                    bvixVar.getClass();
                                    fcsu fcsuVar2 = bvubVar.e;
                                    fcsu fcsuVar3 = bvubVar.c;
                                    fcsu fcsuVar4 = bvubVar.b;
                                    eieu eieuVarK2 = eiiy.k("UserAlert.send");
                                    try {
                                        epfz epfzVar = (epfz) epga.a.createBuilder();
                                        epfzVar.copyOnWrite();
                                        ((epga) epfzVar.instance).b = epfyVar2.a();
                                        epga epgaVar = (epga) epfzVar.build();
                                        cqbd cqbdVarC = bvua.a.c();
                                        cqbdVarC.I("Sending user alert, type:");
                                        epfy epfyVarB2 = epfy.b(epgaVar.b);
                                        if (epfyVarB2 == null) {
                                            epfyVarB2 = epfy.UNRECOGNIZED;
                                        }
                                        cqbdVarC.I(epfyVarB2);
                                        cqbdVarC.r();
                                        if (((cdio) fcsuVar2.b()).a()) {
                                            String str2 = bvixVar.c().b;
                                            cfefVarA = cfehVar.a(bvixVar.c(), epby.GET_UPDATES);
                                            cfefVarA.c = strE;
                                            eozc eozcVar = (eozc) eoze.a.createBuilder();
                                            eozcVar.copyOnWrite();
                                            eoze eozeVar = (eoze) eozcVar.instance;
                                            epgaVar.getClass();
                                            eozeVar.c = epgaVar;
                                            eozeVar.b = 6;
                                            cfefVarA.b(eozcVar.build());
                                            str = str2;
                                        } else {
                                            String str3 = ezolVarD.c;
                                            cfef cfefVarC = cfehVar.c(ezolVarD, Optional.empty(), epby.GET_UPDATES);
                                            cfefVarC.c = strE;
                                            eozc eozcVar2 = (eozc) eoze.a.createBuilder();
                                            eozcVar2.copyOnWrite();
                                            eoze eozeVar2 = (eoze) eozcVar2.instance;
                                            epgaVar.getClass();
                                            eozeVar2.c = epgaVar;
                                            eozeVar2.b = 6;
                                            cfefVarC.b(eozcVar2.build());
                                            str = str3;
                                            cfefVarA = cfefVarC;
                                        }
                                        if (epfyVar2 == epfy.BROWSER_INACTIVE || epfyVar2 == epfy.BROWSER_INACTIVE_FROM_INACTIVITY || epfyVar2 == epfy.BROWSER_INACTIVE_FROM_TIMEOUT) {
                                            cfefVarA.i = ezjh.USER;
                                        }
                                        cfeg cfegVarA = cfefVarA.a();
                                        ((bvio) fcsuVar3.b()).g(strE, str, epby.GET_UPDATES.a(), 6, epfyVar2.a(), cfegVarA.c);
                                        eiju eijuVarA = ((cdio) fcsuVar2.b()).a() ? ((cemk) fcsuVar4.b()).a(cfegVarA) : cemaVar.a(cfegVarA);
                                        cfegVarA.q(eijuVarA);
                                        eieuVarK2.close();
                                        return eijuVarA;
                                    } finally {
                                    }
                                }

                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                public final /* synthetic */ Function compose(Function function) {
                                    return Function$CC.$default$compose(this, function);
                                }
                            });
                            ejvr ejvrVar = new ejvr() { // from class: bvtl
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.ejvr
                                public final Object apply(Object obj) {
                                    return ezjn.a;
                                }
                            };
                            eoqg eoqgVar = eoqg.a;
                            eijuVarE = eijuVarJ.h(ejvrVar, eoqgVar).h(new ejvr() { // from class: bvti
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.ejvr
                                public final Object apply(Object obj) {
                                    if (z) {
                                        epfy epfyVar2 = epfyVarB;
                                        bvto bvtoVar = this.a;
                                        bvsu bvsuVar = (bvsu) bvtoVar.b.b();
                                        boolean z2 = epfyVar2 == epfy.MOBILE_WIFI_CONNECTION;
                                        ((eksl) bvsu.a.n().h("com/google/android/apps/messaging/shared/datamodel/ditto/workers/DittoNetworkConnectivity", "setLastSentConnectionState", 75, "DittoNetworkConnectivity.java")).t("SentConnectionState: %b", Boolean.valueOf(z2));
                                        bvsuVar.c.set(z2 ? bvst.WIFI : bvst.DATA);
                                        bvtoVar.d.c("Bugle.Ditto.Connectivity.UpdateOnWorker.End.Count");
                                    }
                                    return cbcw.i();
                                }
                            }, this.g).e(Throwable.class, new ejvr() { // from class: bvtj
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.ejvr
                                public final Object apply(Object obj) {
                                    bvto.E.s("User alert failed to send.", (Throwable) obj);
                                    if (z) {
                                        this.a.d.c("Bugle.Ditto.Connectivity.UpdateOnWorker.Failed.Count");
                                    }
                                    return cbcw.m();
                                }
                            }, eoqgVar);
                        }
                    } else {
                        this.d.e("Bugle.Ditto.Connectivity.UpdateOnWorker.Skip.Count", 3);
                        eijuVarE = eijx.e(cbcw.k());
                    }
                } else if (epfyVarB != epfy.ALERT_TYPE_UNKNOWN) {
                }
            } else {
                this.d.c("Bugle.Ditto.Connectivity.UpdateOnWorker.End.Count");
                eijuVarE = eijx.e(cbcw.i());
            }
            eieuVarK.close();
            return eijuVarE;
        } catch (Throwable th) {
            try {
                eieuVarK.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }
}
