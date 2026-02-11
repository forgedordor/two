package defpackage;

import com.google.common.util.concurrent.ListenableFuture;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class auvq extends fcyz implements fdat {
    int a;
    final /* synthetic */ fdae b;
    private /* synthetic */ Object c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public auvq(fdae fdaeVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = fdaeVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((auvq) c((fdpm) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:10:0x0039, code lost:
    
        if (r1.fO(r4, r3) == r0) goto L14;
     */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        fdpm fdpmVar;
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        if (i == 0) {
            fctl.b(obj);
            fdpmVar = (fdpm) this.c;
            ListenableFuture listenableFuture = (ListenableFuture) this.b.invoke();
            this.c = fdpmVar;
            this.a = 1;
            obj = fdxs.c(listenableFuture, this);
            if (obj != fcylVar) {
            }
            return fcylVar;
        }
        if (i != 1) {
            fctl.b(obj);
            return fctx.a;
        }
        fdpmVar = (fdpm) this.c;
        fctl.b(obj);
        this.c = null;
        this.a = 2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        auvq auvqVar = new auvq(this.b, fcxyVar);
        auvqVar.c = obj;
        return auvqVar;
    }
}
