package defpackage;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class bwfn extends fcyz implements fdat {
    int a;
    final /* synthetic */ bwfq b;
    final /* synthetic */ ekhx c;
    final /* synthetic */ elyd d;
    private /* synthetic */ Object e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bwfn(fcxy fcxyVar, bwfq bwfqVar, ekhx ekhxVar, elyd elydVar) {
        super(2, fcxyVar);
        this.b = bwfqVar;
        this.c = ekhxVar;
        this.d = elydVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((bwfn) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0056, code lost:
    
        if (r9 == r0) goto L18;
     */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        try {
            if (i == 0) {
                fctl.b(obj);
                bwfq bwfqVar = this.b;
                eiju eijuVarE = ((bvut) bwfqVar.c.b()).e(bwfqVar.l.d);
                eijuVarE.getClass();
                this.a = 1;
                obj = fdxs.c(eijuVarE, this);
                if (obj == fcylVar) {
                }
                return fcylVar;
            }
            if (i != 1) {
                fctl.b(obj);
                return (qap) obj;
            }
            fctl.b(obj);
            if (!((Boolean) obj).booleanValue()) {
                bwfq bwfqVar2 = this.b;
                ((ains) bwfqVar2.k.b()).c("Bugle.Etouffee.Session.Not.Provisioned.Count");
                ekrw ekrwVarJ = bwfq.a.j();
                ekrwVarJ.X(eksq.a, "BugleE2eeEtouffee");
                ekrd ekrdVar = (ekrd) ekrwVarJ;
                ekrdVar.X(cqnc.I, bwfqVar2.l.d);
                ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/datamodel/etouffee/impl/EtouffeeSessionSetupImpl$downloadRemoteInstances$$inlined$withLegacyPropagatingContext$1", "invokeSuspend", 87, "EtouffeeSessionSetupImpl.kt")).q("E2EE is not provisioned when trying to download remote instance.");
                return new qam();
            }
            bwfq bwfqVar3 = this.b;
            ekhx ekhxVar = this.c;
            elyd elydVar = this.d;
            this.a = 2;
            obj = bwfqVar3.d(ekhxVar, elydVar, this);
        } catch (Throwable th) {
            ekrw ekrwVarJ2 = bwfq.a.j();
            ekrwVarJ2.X(eksq.a, "BugleE2eeEtouffee");
            ((ekrd) ((ekrd) ekrwVarJ2).g(th).h("com/google/android/apps/messaging/shared/datamodel/etouffee/impl/EtouffeeSessionSetupImpl$downloadRemoteInstances$$inlined$withLegacyPropagatingContext$1", "invokeSuspend", 91, "EtouffeeSessionSetupImpl.kt")).q("Failed to download registration IDs.");
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        bwfn bwfnVar = new bwfn(fcxyVar, this.b, this.c, this.d);
        bwfnVar.e = obj;
        return bwfnVar;
    }
}
