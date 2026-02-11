package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
final class lkt extends fcyz implements fdat {
    Object a;
    int b;
    final /* synthetic */ llo c;
    private /* synthetic */ Object d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lkt(llo lloVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.c = lloVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((lkt) c((fdpm) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x009e, code lost:
    
        if (defpackage.fdpy.c(r2, r9, r8) != r0) goto L26;
     */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        fdpm fdpmVar;
        fdpm fdpmVar2;
        Object obj2;
        fcyl fcylVar = fcyl.a;
        int i = this.b;
        if (i == 0) {
            fctl.b(obj);
            fdpm fdpmVar3 = (fdpm) this.d;
            llo lloVar = this.c;
            this.d = fdpmVar3;
            this.b = 1;
            Object objA = fdin.a(lloVar.b.hE(), new llh(lloVar, null), this);
            if (objA != fcylVar) {
                fdpmVar = fdpmVar3;
                obj = objA;
            }
            return fcylVar;
        }
        if (i == 1) {
            fdpmVar = (fdpm) this.d;
            fctl.b(obj);
        } else {
            if (i != 2) {
                fctl.b(obj);
                return fctx.a;
            }
            obj2 = this.a;
            fdpmVar2 = (fdpm) this.d;
            fctl.b(obj);
            llo lloVar2 = this.c;
            fdqt fdqtVar = new fdqt(new lks(new fdrn(new fdrw(new fdqz(new lkm(lloVar2, null), lloVar2.c.a), new lkn(null)), new lko((lmv) obj2, null))), new lkp(lloVar2, null));
            this.d = null;
            this.a = null;
            this.b = 3;
        }
        lmv lmvVar = (lmv) obj;
        if (!(lmvVar instanceof ljt)) {
            if (lmvVar instanceof lmz) {
                throw new IllegalStateException("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542");
            }
            if (lmvVar instanceof lmk) {
                throw ((lmk) lmvVar).a;
            }
            if (!(lmvVar instanceof lmf)) {
                throw new fctg();
            }
            return fctx.a;
        }
        Object obj3 = ((ljt) lmvVar).a;
        this.d = fdpmVar;
        this.a = lmvVar;
        this.b = 2;
        if (fdpmVar.fO(obj3, this) != fcylVar) {
            fdpmVar2 = fdpmVar;
            obj2 = lmvVar;
            llo lloVar22 = this.c;
            fdqt fdqtVar2 = new fdqt(new lks(new fdrn(new fdrw(new fdqz(new lkm(lloVar22, null), lloVar22.c.a), new lkn(null)), new lko((lmv) obj2, null))), new lkp(lloVar22, null));
            this.d = null;
            this.a = null;
            this.b = 3;
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        lkt lktVar = new lkt(this.c, fcxyVar);
        lktVar.d = obj;
        return lktVar;
    }
}
