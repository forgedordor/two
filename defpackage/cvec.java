package defpackage;

import com.google.common.util.concurrent.ListenableFuture;

/* compiled from: PG */
/* loaded from: classes3.dex */
final class cvec extends fcyz implements fdat {
    int a;
    final /* synthetic */ cved b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cvec(cved cvedVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = cvedVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((cvec) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0038, code lost:
    
        if (r4 == r0) goto L16;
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
            if (i != 1) {
                cved cvedVar = this.b;
                cvedVar.e.putExtra("extra.accountName", ((egbe) obj).b().g);
            }
            return fctx.a;
        }
        csms csmsVar = (csms) this.b.a.b();
        this.a = 1;
        obj = csmsVar.a(this);
        if (obj != fcylVar) {
        }
        return fcylVar;
        efwo efwoVar = (efwo) obj;
        if (efwoVar != null) {
            ListenableFuture listenableFutureC = ((egbf) this.b.b.b()).c(efwoVar);
            this.a = 2;
            obj = fdxs.c(listenableFutureC, this);
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new cvec(this.b, fcxyVar);
    }
}
