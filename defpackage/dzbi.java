package defpackage;

import com.google.common.util.concurrent.ListenableFuture;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dzbi implements dyyv {
    private final dyyv a;
    private final dzbk b;
    private final dzbn c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dzbi(dyyv dyyvVar, int i, dyws dywsVar, String str) {
        this.a = dyyvVar;
        this.c = new dzbn(dyyvVar, i, dywsVar, str);
        this.b = new dzbk(dyyvVar, i, dywsVar, str);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dyyv
    public final ListenableFuture a() {
        return this.c.a(true);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dyyv
    public final ListenableFuture b(String str) {
        dzbn dzbnVar = this.c;
        ListenableFuture listenableFutureB = dzbnVar.a.b(str);
        eika.l(listenableFutureB, new dzbm(dzbnVar), eoqg.a);
        return listenableFutureB;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dyyv
    public final ListenableFuture c() {
        return this.c.a(false);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dyyv
    public final void d(eglg eglgVar) {
        this.a.d(eglgVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dyyv
    public final void e(eglg eglgVar) {
        this.a.e(eglgVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dyyv
    public final ListenableFuture f(String str, int i) {
        return this.b.a(true, str, i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dyyv
    public final ListenableFuture g(String str, int i) {
        return this.b.a(false, str, i);
    }
}
