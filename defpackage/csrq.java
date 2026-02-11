package defpackage;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class csrq extends fcyz implements fdat {
    Object a;
    Object b;
    int c;
    final /* synthetic */ csrt d;
    final /* synthetic */ csoc e;
    final /* synthetic */ csny f;
    final /* synthetic */ eykc g;
    final /* synthetic */ cspj h;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public csrq(csrt csrtVar, csoc csocVar, csny csnyVar, eykc eykcVar, cspj cspjVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.d = csrtVar;
        this.e = csocVar;
        this.f = csnyVar;
        this.g = eykcVar;
        this.h = cspjVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((csrq) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r1v8, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0050, code lost:
    
        if (((defpackage.csrb) r1).p(r2, (defpackage.csrn) r9, r4, r5, r8) == r0) goto L18;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        Object obj2;
        csoc csocVar;
        fcyl fcylVar = fcyl.a;
        int i = this.c;
        try {
        } catch (Throwable th) {
            ekrw ekrwVarJ = csrt.a.j();
            ekrwVarJ.X(eksq.a, "BugleSpam");
            ((ekrd) ((ekrd) ekrwVarJ).g(th).h("com/google/android/apps/messaging/shared/util/spam/tachyon/TachyonSpamReporter$sendActionEnforcedSignal$2", "invokeSuspend", 178, "TachyonSpamReporter.kt")).q("Failed to send enforcement signal to Tachyon");
        }
        if (i == 0) {
            fctl.b(obj);
            csrt csrtVar = this.d;
            obj2 = (csrb) csrtVar.d.b();
            csoc csocVar2 = this.e;
            csny csnyVar = this.f;
            this.a = obj2;
            this.b = csocVar2;
            this.c = 1;
            obj = csrtVar.b(csnyVar, csocVar2, this);
            if (obj != fcylVar) {
                csocVar = csocVar2;
            }
            return fcylVar;
        }
        if (i != 1) {
            fctl.b(obj);
            return fctx.a;
        }
        Object obj3 = this.b;
        Object obj4 = this.a;
        fctl.b(obj);
        csocVar = obj3;
        obj2 = obj4;
        eykc eykcVar = this.g;
        cspj cspjVar = this.h;
        this.a = null;
        this.b = null;
        this.c = 2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new csrq(this.d, this.e, this.f, this.g, this.h, fcxyVar);
    }
}
