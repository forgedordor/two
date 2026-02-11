package defpackage;

import java.util.List;

/* compiled from: PG */
/* loaded from: classes.dex */
final class fjr extends fcyy implements fdat {
    int a;
    final /* synthetic */ fic b;
    final /* synthetic */ fhy c;
    final /* synthetic */ fbh d;
    private /* synthetic */ Object e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fjr(fic ficVar, fhy fhyVar, fbh fbhVar, fcxy fcxyVar) {
        super(fcxyVar);
        this.b = ficVar;
        this.c = fhyVar;
        this.d = fbhVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((fjr) c((ire) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x005d, code lost:
    
        if (defpackage.fjw.d(r1, r3, r5, r9, r8) == r0) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0071, code lost:
    
        if (defpackage.fjw.e(r1, r2, r9, r8) == r0) goto L28;
     */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        ire ireVar;
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        if (i == 0) {
            fctl.b(obj);
            ireVar = (ire) this.e;
            this.e = ireVar;
            this.a = 1;
            obj = fjw.c(ireVar, this);
            if (obj != fcylVar) {
            }
            return fcylVar;
        }
        if (i != 1) {
            fctl.b(obj);
            return fctx.a;
        }
        ireVar = (ire) this.e;
        fctl.b(obj);
        irs irsVar = (irs) obj;
        if (fjw.g(irsVar) && irx.a(irsVar.d)) {
            List list = irsVar.a;
            int size = list.size();
            for (int i2 = 0; i2 < size; i2++) {
                if (!((ise) list.get(i2)).c()) {
                }
            }
            fic ficVar = this.b;
            fhy fhyVar = this.c;
            this.e = null;
            this.a = 2;
        }
        if (!fjw.g(irsVar)) {
            fbh fbhVar = this.d;
            this.e = null;
            this.a = 3;
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        fjr fjrVar = new fjr(this.b, this.c, this.d, fcxyVar);
        fjrVar.e = obj;
        return fjrVar;
    }
}
