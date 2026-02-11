package defpackage;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class cipf extends fcyz implements fdat {
    int a;
    final /* synthetic */ ciph b;
    final /* synthetic */ cioy c;
    private /* synthetic */ Object d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cipf(fcxy fcxyVar, ciph ciphVar, cioy cioyVar) {
        super(2, fcxyVar);
        this.b = ciphVar;
        this.c = cioyVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((cipf) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:10:0x002a, code lost:
    
        r7 = ((java.lang.Number) r7).intValue();
        r0 = defpackage.ciph.a.h();
        r0.X(defpackage.eksq.a, "BugleGroupManagement");
        ((defpackage.ekrd) r0.h("com/google/android/apps/messaging/shared/rcs/groups/mmsgroupupgrade/MmsGroupUpgradeSynclet$logSyncResult$$inlined$withLegacyPropagatingContext$1", "invokeSuspend", 182, "MmsGroupUpgradeSynclet.kt")).r("Sync has been cancelled %d times in a row.", r7);
        r6.b.c.e("Bugle.Rcs.Groups.MmsGroupUpgrade.ConsecutiveSyncletCancellations.Counts", r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x005b, code lost:
    
        return defpackage.fctx.a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x006e, code lost:
    
        if (r7 == r0) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0073, code lost:
    
        return defpackage.fctx.a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:4:0x000a, code lost:
    
        if (r1 != 1) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0028, code lost:
    
        if (r7 != r0) goto L10;
     */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        fctl.b(obj);
        if (i == 0) {
            ciph ciphVar = this.b;
            cioy cioyVar = this.c;
            ciphVar.c.e("Bugle.Rcs.Groups.MmsGroupUpgrade.SyncletResult.Counts", cioyVar.b);
            if (cioyVar instanceof cios) {
                this.a = 1;
                obj = ciphVar.d(this);
            } else {
                this.a = 2;
                Object objB = crrj.b(ciphVar.e, new fdap() { // from class: cioq
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdap
                    public final Object invoke(Object obj2) {
                        cipi cipiVar = (cipi) obj2;
                        cipiVar.copyOnWrite();
                        cipj cipjVar = (cipj) cipiVar.instance;
                        cipj cipjVar2 = cipj.a;
                        cipjVar.b |= 1;
                        cipjVar.c = 0;
                        return fctx.a;
                    }
                }, this);
                if (objB != fcylVar) {
                    objB = fctx.a;
                }
            }
            return fcylVar;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        cipf cipfVar = new cipf(fcxyVar, this.b, this.c);
        cipfVar.d = obj;
        return cipfVar;
    }
}
