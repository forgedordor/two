package defpackage;

import java.util.List;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class ajzs extends fcyz implements fdat {
    Object a;
    int b;
    final /* synthetic */ ajzt c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ajzs(ajzt ajztVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.c = ajztVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((ajzs) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0040, code lost:
    
        if (r6 == r0) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0044, code lost:
    
        return (defpackage.ekgb) r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0052, code lost:
    
        if (r6 == r0) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0057, code lost:
    
        return (defpackage.ekgb) r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x000d, code lost:
    
        if (r1 != 2) goto L20;
     */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        Object obj2;
        fcyl fcylVar = fcyl.a;
        int i = this.b;
        if (i == 0) {
            fctl.b(obj);
            ajzt ajztVar = this.c;
            if (ajztVar.b.a()) {
                obj2 = ajztVar.a;
                botb botbVarF = ajztVar.f();
                this.a = obj2;
                this.b = 1;
                obj = ajztVar.d(botbVarF, this);
                if (obj != fcylVar) {
                    this.a = null;
                    this.b = 2;
                    obj = ((akcd) obj2).b((List) obj, this);
                }
            } else {
                akcd akcdVar = ajztVar.a;
                botl botlVarE = ajztVar.e();
                this.b = 3;
                obj = akcdVar.a(botlVarE, this);
            }
            return fcylVar;
        }
        if (i != 1) {
            fctl.b(obj);
        } else {
            obj2 = this.a;
            fctl.b(obj);
            this.a = null;
            this.b = 2;
            obj = ((akcd) obj2).b((List) obj, this);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new ajzs(this.c, fcxyVar);
    }
}
