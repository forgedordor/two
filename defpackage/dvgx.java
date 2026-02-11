package defpackage;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Executor;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dvgx implements dvdf {
    public final ejxr a;
    private final Executor b;
    private final eoqr c = new eoqr();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dvgx(ejxr ejxrVar, Executor executor) {
        this.a = ejxrVar;
        this.b = executor;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final ListenableFuture j(eooy eooyVar) {
        return this.c.b(eiid.c(eooyVar), this.b);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static void k(ListenableFuture listenableFuture) {
        eork.r(eoqt.t(listenableFuture), new dvgw(), eoqg.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dvdf
    public final ListenableFuture a() {
        return j(new eooy() { // from class: dvgd
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.eooy
            public final ListenableFuture a() {
                return ((eiju) this.a.a.get()).i(new eooz() { // from class: dvge
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.eooz
                    public final ListenableFuture a(Object obj) {
                        return ((dvdf) obj).a();
                    }
                }, eoqg.a);
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dvdf
    public final ListenableFuture b() {
        return j(new eooy() { // from class: dvgp
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.eooy
            public final ListenableFuture a() {
                return ((eiju) this.a.a.get()).i(new eooz() { // from class: dvgi
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.eooz
                    public final ListenableFuture a(Object obj) {
                        return ((dvdf) obj).b();
                    }
                }, eoqg.a);
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dvdf
    public final ListenableFuture c(final dvde dvdeVar, final int i) {
        return j(new eooy() { // from class: dvgf
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.eooy
            public final ListenableFuture a() {
                eiju eijuVar = (eiju) this.a.a.get();
                final dvde dvdeVar2 = dvdeVar;
                final int i2 = i;
                return eijuVar.i(new eooz() { // from class: dvgh
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.eooz
                    public final ListenableFuture a(Object obj) {
                        return ((dvdf) obj).c(dvdeVar2, i2);
                    }
                }, eoqg.a);
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dvdf
    public final ListenableFuture d() {
        return j(new eooy() { // from class: dvgj
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.eooy
            public final ListenableFuture a() {
                return ((eiju) this.a.a.get()).i(new eooz() { // from class: dvgo
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.eooz
                    public final ListenableFuture a(Object obj) {
                        return ((dvdf) obj).d();
                    }
                }, eoqg.a);
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dvdf
    public final ListenableFuture e(final dvde dvdeVar, final int i) {
        return j(new eooy() { // from class: dvgv
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.eooy
            public final ListenableFuture a() {
                eiju eijuVar = (eiju) this.a.a.get();
                final dvde dvdeVar2 = dvdeVar;
                final int i2 = i;
                return eijuVar.i(new eooz() { // from class: dvgm
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.eooz
                    public final ListenableFuture a(Object obj) {
                        return ((dvdf) obj).e(dvdeVar2, i2);
                    }
                }, eoqg.a);
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dvdf
    public final ListenableFuture f(final byte[] bArr, final eudi eudiVar) {
        return j(new eooy() { // from class: dvgg
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.eooy
            public final ListenableFuture a() {
                eiju eijuVar = (eiju) this.a.a.get();
                final byte[] bArr2 = bArr;
                final eudi eudiVar2 = eudiVar;
                return eijuVar.i(new eooz() { // from class: dvgq
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.eooz
                    public final ListenableFuture a(Object obj) {
                        return ((dvdf) obj).f(bArr2, eudiVar2);
                    }
                }, eoqg.a);
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dvdf
    public final void g(final dvdd dvddVar, final Executor executor) {
        k(j(new eooy() { // from class: dvgu
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.eooy
            public final ListenableFuture a() {
                eiju eijuVar = (eiju) this.a.a.get();
                final dvdd dvddVar2 = dvddVar;
                final Executor executor2 = executor;
                return eijuVar.h(new ejvr() { // from class: dvgs
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.ejvr
                    public final Object apply(Object obj) {
                        ((dvdf) obj).g(dvddVar2, executor2);
                        return null;
                    }
                }, eoqg.a);
            }
        }));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dvdf
    public final void h(final dvdd dvddVar) {
        k(j(new eooy() { // from class: dvgk
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.eooy
            public final ListenableFuture a() {
                eiju eijuVar = (eiju) this.a.a.get();
                final dvdd dvddVar2 = dvddVar;
                return eijuVar.h(new ejvr() { // from class: dvgl
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.ejvr
                    public final Object apply(Object obj) {
                        ((dvdf) obj).h(dvddVar2);
                        return null;
                    }
                }, eoqg.a);
            }
        }));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dvdf
    public final ListenableFuture i(final byte[] bArr) {
        return j(new eooy() { // from class: dvgn
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.eooy
            public final ListenableFuture a() {
                eiju eijuVar = (eiju) this.a.a.get();
                final byte[] bArr2 = bArr;
                return eijuVar.i(new eooz() { // from class: dvgt
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.eooz
                    public final ListenableFuture a(Object obj) {
                        return ((dvdf) obj).i(bArr2);
                    }
                }, eoqg.a);
            }
        });
    }
}
