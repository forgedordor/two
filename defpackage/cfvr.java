package defpackage;

import java.util.Map;

/* compiled from: PG */
/* loaded from: classes7.dex */
final class cfvr extends fcyz implements fdat {
    Object a;
    int b;
    final /* synthetic */ cfvs c;
    final /* synthetic */ cfuy d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cfvr(cfvs cfvsVar, cfuy cfuyVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.c = cfvsVar;
        this.d = cfuyVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((cfvr) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r1v13, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x005d, code lost:
    
        if (r6.a(r5) != r0) goto L17;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        cfvh cfvhVar;
        fcyl fcylVar = fcyl.a;
        int i = this.b;
        if (i == 0) {
            fctl.b(obj);
            cfvs cfvsVar = this.c;
            Class<?> cls = cfvsVar.c.getClass();
            int i2 = fdcj.a;
            Map map = (Map) cfvsVar.d.get(new fdbi(cls));
            fddy fddyVar = map != null ? (fddy) map.get(this.d) : null;
            if (fddyVar != null) {
                cfvh cfvhVarA = cfvsVar.b.a(fddyVar);
                cfvh cfvhVar2 = cfvsVar.c;
                this.a = cfvhVarA;
                this.b = 1;
                cfvhVar = cfvhVarA;
                if (cfvhVar2.c() != fcylVar) {
                    cfvs cfvsVar2 = this.c;
                    cfvsVar2.c = cfvhVar;
                    cfvh cfvhVar3 = cfvsVar2.c;
                    this.a = null;
                    this.b = 2;
                }
                return fcylVar;
            }
            return fctx.a;
        }
        if (i != 1) {
            fctl.b(obj);
            return fctx.a;
        }
        Object obj2 = this.a;
        fctl.b(obj);
        cfvhVar = obj2;
        cfvs cfvsVar22 = this.c;
        cfvsVar22.c = cfvhVar;
        cfvh cfvhVar32 = cfvsVar22.c;
        this.a = null;
        this.b = 2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new cfvr(this.c, this.d, fcxyVar);
    }
}
