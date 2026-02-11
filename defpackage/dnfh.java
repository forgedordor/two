package defpackage;

import com.google.common.util.concurrent.ListenableFuture;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class dnfh extends fcyz implements fdat {
    int a;
    final /* synthetic */ dnfr b;
    final /* synthetic */ Object c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dnfh(dnfr dnfrVar, Object obj, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = dnfrVar;
        this.c = obj;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((dnfh) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x005a, code lost:
    
        if (r6.i.fO(r1, r5) == r0) goto L13;
     */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        fctl.b(obj);
        if (i != 0) {
            if (i == 1) {
            }
            return fctx.a;
        }
        ecnr ecnrVar = dnfe.a;
        dnfr dnfrVar = this.b;
        String str = (String) dnfrVar.e.b.invoke(this.c);
        str.getClass();
        ecnw ecnwVar = new ecnw();
        ecnwVar.b("\n          DELETE FROM `usages`\n          WHERE `type` = ? AND `value` = ?\n          ");
        ecnwVar.d(dnfrVar.f);
        ecnwVar.d(str);
        ListenableFuture listenableFutureB = ((ecmd) dnfrVar.b.b()).b(ecnwVar.a());
        listenableFutureB.getClass();
        this.a = 1;
        if (fdxs.c(listenableFutureB, this) != fcylVar) {
        }
        return fcylVar;
        dnfr dnfrVar2 = this.b;
        Object obj2 = this.c;
        this.a = 2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new dnfh(this.b, this.c, fcxyVar);
    }
}
