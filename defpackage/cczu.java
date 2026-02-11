package defpackage;

import java.util.function.Supplier;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class cczu implements cczv {
    private final Supplier a;
    private cczg b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cczu(Supplier supplier) {
        this.a = supplier;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final cczg a() {
        cczg cczgVar;
        Supplier supplier = this.a;
        synchronized (supplier) {
            if (this.b == null) {
                dzzh dzzhVar = (dzzh) supplier.get();
                this.b = new cczg(dzzhVar, dzzhVar.c());
            }
            cczgVar = this.b;
            cczgVar.getClass();
        }
        return cczgVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cczv
    public final Object e() {
        return a().e();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cczv
    public final Object f() {
        return a().c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cczv
    public final String j() {
        return a().j();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cczv
    public final void k(Object obj) {
        throw null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cczv
    public final void l() {
        synchronized (this.a) {
            if (this.b != null) {
                a().l();
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cczv
    public final void m() {
        throw null;
    }
}
