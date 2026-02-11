package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
final class aadx extends fcyz implements fdat {
    int a;
    final /* synthetic */ aady b;
    final /* synthetic */ float c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aadx(aady aadyVar, float f, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = aadyVar;
        this.c = f;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((aadx) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0029, code lost:
    
        if (r4 == r0) goto L13;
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
            this.a = 1;
            if (fdkj.c(5000L, this) != fcylVar) {
            }
            return fcylVar;
        }
        if (i == 1) {
        }
        this.b.c = null;
        return fctx.a;
        aady aadyVar = this.b;
        final float f = this.c;
        fdap fdapVar = new fdap() { // from class: aadw
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj2) {
                cvtz builder = ((cvua) obj2).toBuilder();
                builder.copyOnWrite();
                cvua cvuaVar = (cvua) builder.instance;
                cvuaVar.b |= 1;
                cvuaVar.c = f;
                cvua cvuaVarBuild = builder.build();
                cvuaVarBuild.getClass();
                return cvuaVarBuild;
            }
        };
        this.a = 2;
        obj = aadyVar.a.d(fdapVar, this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new aadx(this.b, this.c, fcxyVar);
    }
}
