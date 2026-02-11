package defpackage;

import java.util.concurrent.Callable;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class cfok implements cfmz {
    public final cehg a;
    public final fcsu b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cfok(cehg cehgVar, fcsu fcsuVar) {
        this.a = cehgVar;
        this.b = fcsuVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cfmz
    public final /* synthetic */ eiju a(cfmy cfmyVar) {
        return cfmx.a(this, cfmyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cfmz
    public final /* synthetic */ eiju b(final cfmy cfmyVar, final evuh evuhVar) {
        return eijx.g(new Callable() { // from class: cfnt
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.concurrent.Callable
            public final Object call() {
                cfok cfokVar = this.c;
                boolean zA = ((cdio) cfokVar.b.b()).a();
                cfmy cfmyVar2 = cfmyVar;
                ezol ezolVar = zA ? ((cfjg) cfmyVar2).c.d : ((cfjg) cfmyVar2).b;
                eoxe eoxeVar = ((cfjg) cfmyVar2).a;
                epby epbyVarB = epby.b(eoxeVar.c);
                if (epbyVarB == null) {
                    epbyVarB = epby.UNRECOGNIZED;
                }
                cqca.o("BugleNetwork", "Unexpected ditto request type: %s %s", epbyVarB, cfokVar.a.B(eoxeVar.b, ezolVar));
                return epfe.a;
            }
        }, ((cfjg) cfmyVar).d);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cfmz
    public final /* synthetic */ evuh c(evqs evqsVar) {
        return epfe.a;
    }
}
