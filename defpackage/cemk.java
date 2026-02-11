package defpackage;

import com.google.common.util.concurrent.ListenableFuture;
import io.grpc.Status;
import j$.util.Objects;
import j$.util.Optional;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class cemk implements cemb {
    public final cfwu a;
    public final ceku b;
    public final cezv c;
    public final cejj d;
    public final ains e;
    public final eygg f;
    public final cenj g;
    private final eosc h;
    private final Optional i;
    private final Optional j;
    private final Optional k;
    private final aipo l;
    private final cepq m;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cemk(eosc eoscVar, Optional optional, cezv cezvVar, cfwu cfwuVar, ceku cekuVar, Optional optional2, cejj cejjVar, ains ainsVar, Optional optional3, eygg eyggVar, cenj cenjVar, aipo aipoVar, cepq cepqVar) {
        this.h = eoscVar;
        this.c = cezvVar;
        this.i = optional;
        this.a = cfwuVar;
        this.k = optional2;
        this.l = aipoVar;
        this.m = cepqVar;
        this.b = cekuVar;
        this.d = cejjVar;
        this.e = ainsVar;
        this.j = optional3;
        this.f = eyggVar;
        this.g = cenjVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static boolean c(cfrh cfrhVar) {
        return aprx.a() && (cfrhVar instanceof cfrd) && Objects.equals(((cfrd) cfrhVar).a, "CMS");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0074  */
    @Override // defpackage.cemb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final eiju a(final cfrj cfrjVar) {
        eiju eijuVarW;
        cepz cepzVarD = cepz.d();
        ceoc ceocVar = (ceoc) cepzVarD;
        String str = ((ceob) ceocVar.b).a;
        ainv ainvVarB = str == null ? aioo.a : this.l.b(str);
        cepq cepqVar = this.m;
        cepp ceppVar = ceocVar.a;
        cfrh cfrhVarB = cfrjVar.b();
        int iOrdinal = cfrhVarB.a().ordinal();
        if (iOrdinal == 0) {
            throw new UnsupportedOperationException("UNREGISTERED support not implemented");
        }
        if (iOrdinal == 1) {
            eijuVarW = this.b.w();
        } else if (iOrdinal == 2) {
            eijuVarW = this.d.a((cfre) cfrhVarB).i(new eooz() { // from class: cemf
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.eooz
                public final ListenableFuture a(Object obj) {
                    return ((cejg) obj).w();
                }
            }, eoqg.a);
        } else {
            if (iOrdinal != 3 && iOrdinal != 4) {
                throw new UnsupportedOperationException("unknown registration type ".concat(cfrhVarB.toString()));
            }
            if (c(cfrhVarB)) {
                Optional optional = this.k;
                if (optional.isPresent()) {
                    eijuVarW = ((ceku) optional.get()).l();
                }
            }
        }
        eiju eijuVarA = cepqVar.a(ceppVar, b(cfrjVar, eijuVarW));
        eooz eoozVar = new eooz() { // from class: cemg
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.eooz
            public final ListenableFuture a(Object obj) {
                eiju eijuVarM;
                Throwable th = (Throwable) obj;
                if (cems.a(th) != Status.Code.UNAUTHENTICATED) {
                    return eijx.d(th);
                }
                cfrj cfrjVar2 = cfrjVar;
                cemk cemkVar = this.a;
                cqca.c("BugleNetwork", "Handle UNAUTHENTICATED error by immediately refresh registration.");
                cfrh cfrhVarB2 = cfrjVar2.b();
                int iOrdinal2 = cfrhVarB2.a().ordinal();
                if (iOrdinal2 == 0) {
                    throw new UnsupportedOperationException("UNREGISTERED support not implemented");
                }
                if (iOrdinal2 == 1) {
                    eijuVarM = cemkVar.b.m(cedo.FORCE_REFRESH);
                } else if (iOrdinal2 != 2) {
                    if (iOrdinal2 != 3 && iOrdinal2 != 4) {
                        throw new UnsupportedOperationException("unknown registration type ".concat(cfrhVarB2.toString()));
                    }
                    eijuVarM = cemkVar.b.m(cedo.FORCE_REFRESH);
                } else {
                    eijuVarM = cemkVar.d.a((cfre) cfrhVarB2).i(new eooz() { // from class: ceme
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.eooz
                        public final ListenableFuture a(Object obj2) {
                            return ((cejg) obj2).m(cedo.FORCE_REFRESH);
                        }
                    }, eoqg.a);
                }
                return cemkVar.b(cfrjVar2, eijuVarM);
            }
        };
        eosc eoscVar = this.h;
        eiju eijuVarI = eijuVarA.f(Throwable.class, eoozVar, eoscVar).i(new eooz() { // from class: cemh
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.eooz
            public final ListenableFuture a(Object obj) {
                cfrj cfrjVar2 = cfrjVar;
                ListenableFuture listenableFutureE = cfrjVar2.e((evuh) obj);
                cfrjVar2.j();
                return listenableFutureE;
            }
        }, eoqg.a);
        eika.l(eijuVarI, new cemj(this, ainvVarB, cepzVarD, cfrjVar), eoscVar);
        return eijuVarI;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final eiju b(final cfrj cfrjVar, eiju eijuVar) {
        cfrh cfrhVarB = cfrjVar.b();
        int iOrdinal = cfrhVarB.a().ordinal();
        final String str = iOrdinal != 2 ? iOrdinal != 3 ? "Bugle" : c(cfrhVarB) ? "CMS" : "GDitto" : "RCS";
        eooz eoozVar = new eooz() { // from class: cemc
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.eooz
            public final ListenableFuture a(Object obj) {
                ezpo ezpoVarA = this.a.g.a(str);
                evqs evqsVar = ((ezns) obj).b;
                ezpoVarA.copyOnWrite();
                ezpp ezppVar = (ezpp) ezpoVarA.instance;
                ezpp ezppVar2 = ezpp.a;
                evqsVar.getClass();
                ezppVar.f = evqsVar;
                return cfrjVar.c((ezpp) ezpoVarA.build());
            }
        };
        eosc eoscVar = this.h;
        return eijuVar.i(eoozVar, eoscVar).i(new eooz() { // from class: cemd
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.eooz
            public final ListenableFuture a(Object obj) {
                cemk cemkVar = this.a;
                cfrj cfrjVar2 = cfrjVar;
                evuh evuhVar = (evuh) obj;
                if (evuhVar != null) {
                    cemkVar.e.g("Bugle.Network.Rpc.Request.Size.Bytes", evuhVar.getSerializedSize());
                    cfrjVar2.i();
                }
                return cfrjVar2.d(cemkVar.c, evuhVar);
            }
        }, eoscVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cfwt
    public final eiju d() {
        if (!this.j.isPresent()) {
            cqca.n("BugleNetwork", "DittoForegroundService is not supported in this device");
            return eijx.d(new UnsupportedOperationException("DittoForegroundService is not available in this device"));
        }
        cqca.l("BugleNetwork", "Retrying RPC and showing notification");
        Optional optional = this.i;
        return (optional.isPresent() ? ((cfzf) optional.get()).d() : eijx.e(null)).i(new eooz() { // from class: cemi
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.eooz
            public final ListenableFuture a(Object obj) {
                return ((bvit) this.a.f.b()).d();
            }
        }, eoqg.a);
    }
}
