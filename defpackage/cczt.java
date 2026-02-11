package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class cczt extends cczg {
    private final AtomicReference e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cczt(dzzh dzzhVar, Object obj) {
        super(dzzhVar, obj);
        this.e = new AtomicReference();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cczg, defpackage.egyi
    public final /* bridge */ /* synthetic */ Object c() {
        return c();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cczg
    protected final Object h() {
        Object obj;
        synchronized (this.b) {
            Object objG = g();
            cczs.a(this.e, objG);
            AtomicReference atomicReference = this.d;
            cczs.a(atomicReference, objG);
            obj = atomicReference.get();
            obj.getClass();
        }
        return obj;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cczg
    /* renamed from: i */
    public final String c() {
        return this.b.d();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cczg, defpackage.cczv
    public final String j() {
        return this.b.d();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cczg, defpackage.cczv
    public final void k(Object obj) {
        this.d.set(obj);
    }

    @Override // defpackage.cczg, defpackage.cczv
    public final void l() {
    }
}
