package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
final class owy extends fcyz implements fdat {
    int a;
    final /* synthetic */ owz b;
    final /* synthetic */ fdap c;
    private /* synthetic */ Object d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public owy(owz owzVar, fdap fdapVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = owzVar;
        this.c = fdapVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((owy) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:37:0x0007 */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0076, code lost:
    
        if (r7.a.a(r1, r6) != r0) goto L32;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1, types: [fdlr] */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v9, types: [fdlr] */
    /* JADX WARN: Type inference failed for: r2v2, types: [oww] */
    /* JADX WARN: Type inference failed for: r7v15, types: [oww] */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        fdlr fdlrVar;
        fcyl fcylVar = fcyl.a;
        ?? r1 = this.a;
        try {
        } catch (Throwable th) {
            owz owzVar = this.b;
            this.d = th;
            this.a = 4;
            if (owzVar.a.a(r1, this) != fcylVar) {
                throw th;
            }
        }
        if (r1 == 0) {
            fctl.b(obj);
            fcyf fcyfVar = ((fdjx) this.d).hE().get(fdlr.c);
            if (fcyfVar == null) {
                throw new IllegalStateException("Internal error. coroutineScope should've created a job.");
            }
            owz owzVar2 = this.b;
            fdlr fdlrVar2 = (fdlr) fcyfVar;
            this.d = fdlrVar2;
            this.a = 1;
            Object objB = owzVar2.a.b(fdlrVar2, this);
            if (objB != fcylVar) {
                fdlrVar = fdlrVar2;
                obj = objB;
            }
            return fcylVar;
        }
        if (r1 == 1) {
            fdlr fdlrVar3 = (fdlr) this.d;
            fctl.b(obj);
            fdlrVar = fdlrVar3;
        } else {
            if (r1 != 2) {
                if (r1 == 3) {
                    fctl.b(obj);
                    return fctx.a;
                }
                Throwable th2 = (Throwable) this.d;
                fctl.b(obj);
                throw th2;
            }
            fdlr fdlrVar4 = (fdlr) this.d;
            fctl.b(obj);
            r1 = fdlrVar4;
            owz owzVar3 = this.b;
            this.d = null;
            this.a = 3;
        }
        if (((Boolean) obj).booleanValue()) {
            fdap fdapVar = this.c;
            this.d = fdlrVar;
            this.a = 2;
            r1 = fdlrVar;
            if (fdapVar.invoke(this) != fcylVar) {
                owz owzVar32 = this.b;
                this.d = null;
                this.a = 3;
            }
            return fcylVar;
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        owy owyVar = new owy(this.b, this.c, fcxyVar);
        owyVar.d = obj;
        return owyVar;
    }
}
