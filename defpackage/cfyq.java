package defpackage;

import com.google.common.util.concurrent.ListenableFuture;
import io.grpc.Status;
import j$.util.Optional;
import java.util.concurrent.TimeUnit;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class cfyq extends cayv {
    public static final cqce a = cqce.g("BugleJobs", "DittoRetryHandler");
    public final eygg b;
    public final fcsu c;
    private final fcsu d;
    private final eygg e;
    private final fcsu f;
    private final fcsu g;
    private final eygg h;
    private final eosc i;
    private final eosc j;
    private final fcsu k;
    private final cfeh l;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cfyq(cfeh cfehVar, eygg eyggVar, fcsu fcsuVar, eygg eyggVar2, fcsu fcsuVar2, fcsu fcsuVar3, eygg eyggVar3, fcsu fcsuVar4, eosc eoscVar, eosc eoscVar2, fcsu fcsuVar5) {
        this.l = cfehVar;
        this.b = eyggVar;
        this.d = fcsuVar;
        this.e = eyggVar2;
        this.f = fcsuVar2;
        this.g = fcsuVar3;
        this.h = eyggVar3;
        this.c = fcsuVar4;
        this.i = eoscVar;
        this.j = eoscVar2;
        this.k = fcsuVar5;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cayv, defpackage.cazg
    public final caya a() {
        caxz caxzVarL = caya.l();
        pzh pzhVar = new pzh();
        pzhVar.c(2);
        ((caxk) caxzVarL).a = pzhVar.a();
        caxzVarL.c(5);
        caxzVarL.f(pza.a);
        caxzVarL.g(TimeUnit.SECONDS.toMillis(((Integer) bvfd.f.e()).intValue()));
        return caxzVarL.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cazg
    public final eieu b() {
        return eiiy.k("DittoRetryHandler");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cazg
    public final evuo d() {
        return cfyv.a.getParserForType();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0258  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0282  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x012b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // defpackage.cayv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final /* synthetic */ eiju j(final cayy cayyVar, evuh evuhVar) {
        eiju eijuVarE;
        final cfef cfefVarC;
        epby epbyVarB;
        eiju eijuVarD;
        eiju eijuVarH;
        Optional optionalOf;
        final cfyv cfyvVar = (cfyv) evuhVar;
        if (((caxm) cayyVar.a()).c == 0) {
            ((ains) this.c.b()).c("Bugle.Ditto.RetryHandler.Execution.Count");
        }
        if (!((bvit) this.e.b()).p()) {
            a.m("Skipping retry because not registered.");
            eijuVarE = eijx.e(cbcw.k());
        } else if (((Optional) this.d.b()).isEmpty()) {
            a.r("DittoForegroundService is not supported on this device.");
            eijuVarE = eijx.d(new UnsupportedOperationException("DittoForegroundService is not supported on this device."));
        } else if ((cfyvVar.b & 1) != 0) {
            bvkr bvkrVar = (bvkr) this.h.b();
            ezol ezolVar = cfyvVar.c;
            if (ezolVar == null) {
                ezolVar = ezol.a;
            }
            if (bvkrVar.v(ezolVar)) {
                String str = cfyvVar.o;
                if (((cdio) this.k.b()).a()) {
                    ezol ezolVar2 = cfyvVar.c;
                    if (ezolVar2 == null) {
                        ezolVar2 = ezol.a;
                    }
                    if (ezolVar2.d.equals("GDitto")) {
                        cfeh cfehVar = this.l;
                        epby epbyVarB2 = epby.b(cfyvVar.d);
                        if (epbyVarB2 == null) {
                            epbyVarB2 = epby.UNRECOGNIZED;
                        }
                        cfefVarC = cfehVar.b(cfyvVar, epbyVarB2);
                        cfefVarC.c = cfyvVar.e;
                        cfefVarC.e = cfyvVar.f;
                        cfefVarC.f = cfyvVar.n;
                        ezjh ezjhVarB = ezjh.b(cfyvVar.g);
                        if (ezjhVarB == null) {
                            ezjhVarB = ezjh.UNRECOGNIZED;
                        }
                        cfefVarC.i = ezjhVarB;
                        cfefVarC.l = cfyvVar.h;
                        cfefVarC.k = cfyvVar.i;
                        cfefVarC.j = cfyvVar.j;
                        cfefVarC.m = cfyvVar.k;
                        ezol ezolVar3 = cfyvVar.l;
                        if (ezolVar3 == null) {
                            ezolVar3 = ezol.a;
                        }
                        cfefVarC.n = ezolVar3;
                        cfefVarC.d = str;
                    }
                    epbyVarB = epby.b(cfyvVar.d);
                    if (epbyVarB == null) {
                    }
                    if (epbyVarB != epby.GET_UPDATES) {
                    }
                    eiju eijuVarI = eijuVarD.i(new eooz() { // from class: cfyl
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.eooz
                        public final ListenableFuture a(Object obj) {
                            cfeg cfegVar = (cfeg) obj;
                            eiju eijuVarB = ((cfya) this.a.b.b()).b(cfegVar);
                            epby epbyVarB3 = epby.b(cfyvVar.d);
                            if (epbyVarB3 == null) {
                                epbyVarB3 = epby.UNRECOGNIZED;
                            }
                            if (epbyVarB3 == epby.GET_UPDATES) {
                                cfegVar.q(eijuVarB);
                            }
                            return eijuVarB;
                        }
                    }, this.j);
                    ejvr ejvrVar = new ejvr() { // from class: cfym
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.ejvr
                        public final Object apply(Object obj) {
                            cqbd cqbdVarA = cfyq.a.a();
                            cqbdVarA.I("Ditto RPC retry succeeded");
                            cfyv cfyvVar2 = cfyvVar;
                            ezol ezolVar4 = cfyvVar2.c;
                            if (ezolVar4 == null) {
                                ezolVar4 = ezol.a;
                            }
                            cqbdVarA.A("desktopId", ezolVar4);
                            cqbdVarA.A("requestId", cfyvVar2.e);
                            cqbdVarA.r();
                            return cbcw.i();
                        }
                    };
                    eosc eoscVar = this.i;
                    eijuVarE = eijuVarI.h(ejvrVar, eoscVar).e(fbtf.class, new ejvr() { // from class: cfyn
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.ejvr
                        public final Object apply(Object obj) {
                            fbtf fbtfVar = (fbtf) obj;
                            boolean zD = cems.d(fbtfVar);
                            cfyv cfyvVar2 = cfyvVar;
                            if (zD) {
                                cqbd cqbdVarE = cfyq.a.e();
                                cqbdVarE.I("Ditto RPC retry failed with retryable gRPC error");
                                cqbdVarE.A("status", Status.c(fbtfVar));
                                ezol ezolVar4 = cfyvVar2.c;
                                if (ezolVar4 == null) {
                                    ezolVar4 = ezol.a;
                                }
                                cqbdVarE.A("desktopId", ezolVar4);
                                cqbdVarE.A("requestId", cfyvVar2.e);
                                cqbdVarE.r();
                                return cbcw.m();
                            }
                            cqbd cqbdVarE2 = cfyq.a.e();
                            cqbdVarE2.I("Ditto RPC retry failed with non-retryable gRPC error");
                            cqbdVarE2.A("status", Status.c(fbtfVar));
                            ezol ezolVar5 = cfyvVar2.c;
                            if (ezolVar5 == null) {
                                ezolVar5 = ezol.a;
                            }
                            cqbdVarE2.A("desktopId", ezolVar5);
                            cqbdVarE2.A("requestId", cfyvVar2.e);
                            cqbdVarE2.r();
                            return cbcw.k();
                        }
                    }, eoscVar);
                } else {
                    cfeh cfehVar2 = this.l;
                    ezol ezolVar4 = cfyvVar.c;
                    if (ezolVar4 == null) {
                        ezolVar4 = ezol.a;
                    }
                    Optional optionalEmpty = Optional.empty();
                    epby epbyVarB3 = epby.b(cfyvVar.d);
                    if (epbyVarB3 == null) {
                        epbyVarB3 = epby.UNRECOGNIZED;
                    }
                    cfefVarC = cfehVar2.c(ezolVar4, optionalEmpty, epbyVarB3);
                    cfefVarC.c = cfyvVar.e;
                    cfefVarC.e = cfyvVar.f;
                    ezjh ezjhVarB2 = ezjh.b(cfyvVar.g);
                    if (ezjhVarB2 == null) {
                        ezjhVarB2 = ezjh.UNRECOGNIZED;
                    }
                    cfefVarC.i = ezjhVarB2;
                    cfefVarC.l = cfyvVar.h;
                    cfefVarC.k = cfyvVar.i;
                    cfefVarC.j = cfyvVar.j;
                    cfefVarC.m = cfyvVar.k;
                    ezol ezolVar5 = cfyvVar.l;
                    if (ezolVar5 == null) {
                        ezolVar5 = ezol.a;
                    }
                    cfefVarC.n = ezolVar5;
                    cfefVarC.d = str;
                    epbyVarB = epby.b(cfyvVar.d);
                    if (epbyVarB == null) {
                        epbyVarB = epby.UNRECOGNIZED;
                    }
                    if (epbyVarB != epby.GET_UPDATES) {
                        try {
                            eoze eozeVar = (eoze) evsn.parseFrom(eoze.a, cfyvVar.f, evrr.a());
                            int i = eozeVar.b;
                            int iA = eozd.a(i);
                            if (iA == 0) {
                                throw null;
                            }
                            int i2 = iA - 1;
                            if (i2 == 5) {
                                eijuVarH = ((cehg) this.f.b()).c().h(new ejvr() { // from class: cfyp
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // defpackage.ejvr
                                    public final Object apply(Object obj) {
                                        epee epeeVar = (epee) obj;
                                        eozc eozcVar = (eozc) eoze.a.createBuilder();
                                        eozcVar.copyOnWrite();
                                        eoze eozeVar2 = (eoze) eozcVar.instance;
                                        epeeVar.getClass();
                                        eozeVar2.c = epeeVar;
                                        eozeVar2.b = 5;
                                        return eozcVar.build();
                                    }
                                }, this.j);
                            } else if (i2 != 6) {
                                eijuVarH = eijx.e(eozeVar);
                            } else {
                                epfy epfyVarB = epfy.b((i == 6 ? (epga) eozeVar.c : epga.a).b);
                                if (epfyVarB == null) {
                                    epfyVarB = epfy.UNRECOGNIZED;
                                }
                                int iOrdinal = epfyVarB.ordinal();
                                if (iOrdinal == 5 || iOrdinal == 6) {
                                    ((ains) this.c.b()).c("Bugle.Ditto.RetryPwqHandler.ConnectivityAlert.Count");
                                    eijuVarH = eijx.d(new IllegalStateException("The connection alert type is invalid: " + epfyVarB.a()));
                                } else if (iOrdinal == 7 || iOrdinal == 8) {
                                    Optional optionalD = ((bver) this.g.b()).d();
                                    if (optionalD.isEmpty()) {
                                        optionalOf = Optional.empty();
                                    } else {
                                        optionalOf = Optional.of(((Boolean) optionalD.get()).booleanValue() ? epfy.BATTERY_LOW : epfy.BATTERY_RESTORED);
                                    }
                                    if (optionalOf.isEmpty()) {
                                        eijuVarH = eijx.d(new fbtf(Status.e));
                                    } else {
                                        eozc eozcVar = (eozc) eoze.a.createBuilder();
                                        epfz epfzVar = (epfz) epga.a.createBuilder();
                                        epfy epfyVar = (epfy) optionalOf.orElse(epfyVarB);
                                        epfzVar.copyOnWrite();
                                        ((epga) epfzVar.instance).b = epfyVar.a();
                                        epga epgaVar = (epga) epfzVar.build();
                                        eozcVar.copyOnWrite();
                                        eoze eozeVar2 = (eoze) eozcVar.instance;
                                        epgaVar.getClass();
                                        eozeVar2.c = epgaVar;
                                        eozeVar2.b = 6;
                                        eijuVarH = eijx.e(eozcVar.build());
                                    }
                                } else {
                                    eijuVarH = eijx.e(eozeVar);
                                }
                            }
                            eijuVarD = eijuVarH.h(new ejvr() { // from class: cfyo
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.ejvr
                                public final Object apply(Object obj) {
                                    cfef cfefVar = cfefVarC;
                                    cfefVar.b((evuh) obj);
                                    return cfefVar.a();
                                }
                            }, this.j);
                        } catch (evtj e) {
                            a.o("Failed to parse GetUpdatesResponse while retrying", e);
                            eijuVarD = eijx.d(new fbtf(Status.e));
                        }
                    } else {
                        eijuVarD = eijx.e(cfefVarC.a());
                    }
                    eiju eijuVarI2 = eijuVarD.i(new eooz() { // from class: cfyl
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.eooz
                        public final ListenableFuture a(Object obj) {
                            cfeg cfegVar = (cfeg) obj;
                            eiju eijuVarB = ((cfya) this.a.b.b()).b(cfegVar);
                            epby epbyVarB32 = epby.b(cfyvVar.d);
                            if (epbyVarB32 == null) {
                                epbyVarB32 = epby.UNRECOGNIZED;
                            }
                            if (epbyVarB32 == epby.GET_UPDATES) {
                                cfegVar.q(eijuVarB);
                            }
                            return eijuVarB;
                        }
                    }, this.j);
                    ejvr ejvrVar2 = new ejvr() { // from class: cfym
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.ejvr
                        public final Object apply(Object obj) {
                            cqbd cqbdVarA = cfyq.a.a();
                            cqbdVarA.I("Ditto RPC retry succeeded");
                            cfyv cfyvVar2 = cfyvVar;
                            ezol ezolVar42 = cfyvVar2.c;
                            if (ezolVar42 == null) {
                                ezolVar42 = ezol.a;
                            }
                            cqbdVarA.A("desktopId", ezolVar42);
                            cqbdVarA.A("requestId", cfyvVar2.e);
                            cqbdVarA.r();
                            return cbcw.i();
                        }
                    };
                    eosc eoscVar2 = this.i;
                    eijuVarE = eijuVarI2.h(ejvrVar2, eoscVar2).e(fbtf.class, new ejvr() { // from class: cfyn
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.ejvr
                        public final Object apply(Object obj) {
                            fbtf fbtfVar = (fbtf) obj;
                            boolean zD = cems.d(fbtfVar);
                            cfyv cfyvVar2 = cfyvVar;
                            if (zD) {
                                cqbd cqbdVarE = cfyq.a.e();
                                cqbdVarE.I("Ditto RPC retry failed with retryable gRPC error");
                                cqbdVarE.A("status", Status.c(fbtfVar));
                                ezol ezolVar42 = cfyvVar2.c;
                                if (ezolVar42 == null) {
                                    ezolVar42 = ezol.a;
                                }
                                cqbdVarE.A("desktopId", ezolVar42);
                                cqbdVarE.A("requestId", cfyvVar2.e);
                                cqbdVarE.r();
                                return cbcw.m();
                            }
                            cqbd cqbdVarE2 = cfyq.a.e();
                            cqbdVarE2.I("Ditto RPC retry failed with non-retryable gRPC error");
                            cqbdVarE2.A("status", Status.c(fbtfVar));
                            ezol ezolVar52 = cfyvVar2.c;
                            if (ezolVar52 == null) {
                                ezolVar52 = ezol.a;
                            }
                            cqbdVarE2.A("desktopId", ezolVar52);
                            cqbdVarE2.A("requestId", cfyvVar2.e);
                            cqbdVarE2.r();
                            return cbcw.k();
                        }
                    }, eoscVar2);
                }
            } else {
                a.m("Skipping retry because desktop is not active.");
                eijuVarE = eijx.e(cbcw.k());
            }
        }
        ejvr ejvrVar3 = new ejvr() { // from class: cfyj
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejvr
            public final Object apply(Object obj) {
                cbcw cbcwVar = (cbcw) obj;
                boolean zEquals = cbcwVar.equals(cbcw.i());
                cfyq cfyqVar = this.a;
                cayy cayyVar2 = cayyVar;
                if (zEquals) {
                    ((ains) cfyqVar.c.b()).e("Bugle.Ditto.RetryHandler.Success.Count", ((caxm) cayyVar2.a()).c);
                    return cbcwVar;
                }
                if (!cbcwVar.equals(cbcw.k()) && cayyVar2.c()) {
                    return cbcwVar;
                }
                cfyqVar.k(cayyVar2);
                return cbcwVar;
            }
        };
        eosc eoscVar3 = this.i;
        return eijuVarE.h(ejvrVar3, eoscVar3).f(Exception.class, new eooz() { // from class: cfyk
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.eooz
            public final ListenableFuture a(Object obj) {
                this.a.k(cayyVar);
                return eijx.d((Exception) obj);
            }
        }, eoscVar3);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void k(cayy cayyVar) {
        ((ains) this.c.b()).e("Bugle.Ditto.RetryHandler.Failure.Count", ((caxm) cayyVar.a()).c);
    }
}
