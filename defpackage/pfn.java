package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: PG */
/* loaded from: classes.dex */
public abstract class pfn {
    private final pex a;
    private final AtomicBoolean b = new AtomicBoolean(false);
    private final fctc c = fctd.a(new fdae() { // from class: pfm
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // defpackage.fdae
        public final Object invoke() {
            return this.a.e();
        }
    });

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public pfn(pex pexVar) {
        this.a = pexVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final pkl a() {
        return (pkl) this.c.a();
    }

    protected abstract String c();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final pkl d() {
        this.a.l();
        return this.b.compareAndSet(false, true) ? a() : e();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final pkl e() {
        pex pexVar = this.a;
        pexVar.l();
        pexVar.m();
        return pexVar.e().b().k(c());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void f(pkl pklVar) {
        pklVar.getClass();
        if (pklVar == a()) {
            this.b.set(false);
        }
    }
}
