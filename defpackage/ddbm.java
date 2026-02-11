package defpackage;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Executor;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class ddbm {
    public static final ddbn a = new ddbn("UdevsVerdict");
    public static final ddmm b = new ddmj();
    public final Executor c;
    public final ddag d;
    public final ddbs e;
    private final ddax f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ddbm(Executor executor, ddax ddaxVar, ddag ddagVar, ddbs ddbsVar) {
        this.c = executor;
        this.f = ddaxVar;
        this.d = ddagVar;
        this.e = ddbsVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static ejwi a(ejwi ejwiVar, ejwm ejwmVar) {
        return (ejwiVar.g() && ejwmVar.a(ejwiVar.c())) ? ejwiVar : ejud.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final ListenableFuture b(final etzn etznVar) {
        final ddax ddaxVar = this.f;
        return eooq.f(eoqt.t(eork.n(new eooy() { // from class: ddaw
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.eooy
            public final ListenableFuture a() {
                ddaxVar.b.a.b(etznVar);
                return eorv.a;
            }
        }, ddaxVar.a)), new ejvr() { // from class: ddbh
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejvr
            public final Object apply(Object obj) {
                ddbn ddbnVar = ddbm.a;
                return ejwi.j(etznVar);
            }
        }, this.c);
    }
}
