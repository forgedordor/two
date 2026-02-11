package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class pgd extends fcyz implements fdat {
    int a;
    final /* synthetic */ pgn b;
    final /* synthetic */ int[] c;
    final /* synthetic */ String[] d;
    private /* synthetic */ Object e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pgd(pgn pgnVar, int[] iArr, String[] strArr, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = pgnVar;
        this.c = iArr;
        this.d = strArr;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((pgd) c((fdpm) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0072, code lost:
    
        if (r3.a(r4, r7) != r0) goto L21;
     */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0057 A[Catch: all -> 0x0019, PHI: r1
      0x0057: PHI (r1v5 fdpm) = (r1v3 fdpm), (r1v4 fdpm), (r1v9 fdpm) binds: [B:13:0x0035, B:17:0x0055, B:6:0x000d] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TryCatch #0 {all -> 0x0019, blocks: (B:18:0x0057, B:21:0x0075, B:22:0x007a, B:7:0x0015), top: B:25:0x0007 }] */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        fdpm fdpmVar;
        pga pgaVar;
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        try {
            if (i == 0) {
                fctl.b(obj);
                fdpmVar = (fdpm) this.e;
                pgn pgnVar = this.b;
                if (pgnVar.c.a(this.c)) {
                    pex pexVar = pgnVar.a;
                    this.e = fdpmVar;
                    this.a = 1;
                    obj = phx.a(pexVar, false, this);
                    if (obj != fcylVar) {
                        pgaVar = new pga(this.b, null);
                        this.e = fdpmVar;
                        this.a = 2;
                        if (fdin.a((fcyh) obj, pgaVar, this) != fcylVar) {
                        }
                    }
                }
                return fcylVar;
            }
            if (i == 1) {
                fdpmVar = (fdpm) this.e;
                fctl.b(obj);
                pgaVar = new pga(this.b, null);
                this.e = fdpmVar;
                this.a = 2;
                if (fdin.a((fcyh) obj, pgaVar, this) != fcylVar) {
                    fdci fdciVar = new fdci();
                    peg pegVar = this.b.d;
                    pgc pgcVar = new pgc(fdciVar, fdpmVar, this.d, this.c);
                    this.e = null;
                    this.a = 3;
                }
                return fcylVar;
            }
            if (i != 2) {
                fctl.b(obj);
                throw new fcta();
            }
            fdpmVar = (fdpm) this.e;
            fctl.b(obj);
            fdci fdciVar2 = new fdci();
            peg pegVar2 = this.b.d;
            pgc pgcVar2 = new pgc(fdciVar2, fdpmVar, this.d, this.c);
            this.e = null;
            this.a = 3;
        } catch (Throwable th) {
            pgn pgnVar2 = this.b;
            pgnVar2.c.b(this.c);
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        pgd pgdVar = new pgd(this.b, this.c, this.d, fcxyVar);
        pgdVar.e = obj;
        return pgdVar;
    }
}
