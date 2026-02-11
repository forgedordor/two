package defpackage;

import com.google.common.util.concurrent.ListenableFuture;
import j$.util.Optional;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class bvin {
    public static final cqce a = cqce.g("BugleNetwork", "SettingsUpdate");
    public final fcsu b;
    public final fcsu c;
    public final cfeh d;
    private final eosc e;
    private final cehg f;
    private final Optional g;
    private final crma h;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public bvin(eosc eoscVar, cehg cehgVar, Optional optional, fcsu fcsuVar, crma crmaVar, cfeh cfehVar, fcsu fcsuVar2) {
        this.e = eoscVar;
        this.f = cehgVar;
        this.g = optional;
        this.b = fcsuVar;
        this.h = crmaVar;
        this.d = cfehVar;
        this.c = fcsuVar2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final eiju a(final ezol ezolVar, final Optional optional, final String str) {
        if (!((Boolean) ccze.i.e()).booleanValue()) {
            return eijx.e(ezjn.a);
        }
        if (!this.h.k()) {
            a.r("Skip settings update due to missing READ_PHONE_STATE permission.");
            return eijx.e(ezjn.a);
        }
        if (!this.g.isEmpty()) {
            return this.f.c().i(new eooz() { // from class: bvim
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                /* JADX WARN: Removed duplicated region for block: B:7:0x005d  */
                @Override // defpackage.eooz
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final ListenableFuture a(Object obj) {
                    cfeg cfegVarA;
                    epee epeeVar = (epee) obj;
                    cqce cqceVar = bvin.a;
                    cqbd cqbdVarD = cqceVar.d();
                    cqbdVarD.A("Settings", epeeVar);
                    cqbdVarD.r();
                    bvin bvinVar = this.a;
                    boolean zA = ((cdio) bvinVar.c.b()).a();
                    String str2 = str;
                    if (zA) {
                        Optional optional2 = optional;
                        if (optional2.isPresent()) {
                            cfef cfefVarA = bvinVar.d.a((bvks) optional2.get(), epby.GET_UPDATES);
                            cfefVarA.c = str2;
                            eozc eozcVar = (eozc) eoze.a.createBuilder();
                            eozcVar.copyOnWrite();
                            eoze eozeVar = (eoze) eozcVar.instance;
                            epeeVar.getClass();
                            eozeVar.c = epeeVar;
                            eozeVar.b = 5;
                            cfefVarA.b(eozcVar.build());
                            cfegVarA = cfefVarA.a();
                        } else {
                            cfef cfefVarC = bvinVar.d.c(ezolVar, Optional.empty(), epby.GET_UPDATES);
                            cfefVarC.c = str2;
                            eozc eozcVar2 = (eozc) eoze.a.createBuilder();
                            eozcVar2.copyOnWrite();
                            eoze eozeVar2 = (eoze) eozcVar2.instance;
                            epeeVar.getClass();
                            eozeVar2.c = epeeVar;
                            eozeVar2.b = 5;
                            cfefVarC.b(eozcVar2.build());
                            cfegVarA = cfefVarC.a();
                        }
                    }
                    fcsu fcsuVar = bvinVar.b;
                    if (((Optional) fcsuVar.b()).isEmpty()) {
                        cqceVar.r("DittoRetryExecutor is not available on this device.");
                        return eijx.d(new UnsupportedOperationException("DittoRetryExecutor is not available on this device."));
                    }
                    eiju eijuVarA = ((cfya) ((Optional) fcsuVar.b()).get()).a(cfegVarA);
                    cfegVarA.q(eijuVarA);
                    return eijuVarA;
                }
            }, this.e);
        }
        a.r("Skip settings update due to missing ditto foreground service");
        return eijx.e(ezjn.a);
    }
}
