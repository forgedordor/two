package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
final class fcg extends fcyz implements fdat {
    Object a;
    int b;
    final /* synthetic */ hox c;
    final /* synthetic */ long d;
    final /* synthetic */ ebk e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fcg(hox hoxVar, long j, ebk ebkVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.c = hoxVar;
        this.d = j;
        this.e = ebkVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((fcg) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0037, code lost:
    
        if (r3.a(r4, r5) != r0) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0051, code lost:
    
        if (r1.a(r6, r5) == r0) goto L18;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0048  */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        hox hoxVar;
        ebk ebkVar;
        ebm ebmVar;
        fcyl fcylVar = fcyl.a;
        int i = this.b;
        if (i == 0) {
            fctl.b(obj);
            hoxVar = this.c;
            ebm ebmVar2 = (ebm) hoxVar.a();
            if (ebmVar2 == null) {
                ebm ebmVar3 = new ebm(this.d);
                ebkVar = this.e;
                if (ebkVar != null) {
                    this.a = ebmVar3;
                    this.b = 2;
                }
                ebmVar = ebmVar3;
                this.c.b(ebmVar);
                return fctx.a;
            }
            ebk ebkVar2 = this.e;
            ebl eblVar = new ebl(ebmVar2);
            if (ebkVar2 != null) {
                this.a = hoxVar;
                this.b = 1;
            }
            return fcylVar;
        }
        if (i != 1) {
            ebmVar = (ebm) this.a;
            fctl.b(obj);
            this.c.b(ebmVar);
            return fctx.a;
        }
        hoxVar = (hox) this.a;
        fctl.b(obj);
        hoxVar.b(null);
        ebm ebmVar32 = new ebm(this.d);
        ebkVar = this.e;
        if (ebkVar != null) {
        }
        ebmVar = ebmVar32;
        this.c.b(ebmVar);
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new fcg(this.c, this.d, this.e, fcxyVar);
    }
}
