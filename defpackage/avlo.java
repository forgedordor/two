package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class avlo extends fcyz implements fdat {
    Object a;
    Object b;
    int c;
    final /* synthetic */ avlp d;
    final /* synthetic */ avln e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public avlo(avlp avlpVar, avln avlnVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.d = avlpVar;
        this.e = avlnVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((avlo) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r1v4, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0073, code lost:
    
        if (r1.b(r5) == r0) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0086, code lost:
    
        if (r1.a(r5) == r0) goto L31;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x007c  */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        Object obj2;
        avlm avlmVar;
        int iOrdinal;
        fcyl fcylVar = fcyl.a;
        int i = this.c;
        if (i == 0) {
            fctl.b(obj);
            avlr avlrVar = (avlr) this.d.c.b();
            this.c = 1;
            obj = avlrVar.b(this);
            if (obj != fcylVar) {
            }
            return fcylVar;
        }
        if (i == 1) {
            fctl.b(obj);
        } else {
            if (i != 2) {
                fctl.b(obj);
                return true;
            }
            Object obj3 = this.b;
            obj2 = this.a;
            fctl.b(obj);
            avlmVar = obj3;
            avln avlnVar = avln.a;
            iOrdinal = ((avln) obj2).ordinal();
            if (iOrdinal != 0) {
                this.a = null;
                this.b = null;
                this.c = 3;
            } else {
                if (iOrdinal != 1) {
                    throw new fctg();
                }
                this.a = null;
                this.b = null;
                this.c = 4;
            }
        }
        if (!((Boolean) obj).booleanValue()) {
            return false;
        }
        avlp avlpVar = this.d;
        avln avlnVar2 = this.e;
        avlm avlmVar2 = (avlm) avlpVar.b.b();
        this.a = avlnVar2;
        this.b = avlmVar2;
        this.c = 2;
        if (avlmVar2.c(this) != fcylVar) {
            obj2 = avlnVar2;
            avlmVar = avlmVar2;
            avln avlnVar3 = avln.a;
            iOrdinal = ((avln) obj2).ordinal();
            if (iOrdinal != 0) {
            }
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new avlo(this.d, this.e, fcxyVar);
    }
}
