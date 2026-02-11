package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dqxs implements dqxq {
    private final dqrs a;
    private boolean b;
    private boolean c;
    private final dqsz d = new dqsz();
    private final dqsc e;
    private final AtomicReference f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dqxs(dqsy dqsyVar, dqrs dqrsVar, dqsb dqsbVar) {
        dqsc dqscVar = new dqsc() { // from class: dqxr
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.dqsc
            public final void a() {
                throw new IllegalStateException("reentrant lock release callback not set or already completed");
            }
        };
        this.e = dqscVar;
        AtomicReference atomicReference = new AtomicReference(dqscVar);
        this.f = atomicReference;
        this.a = dqrsVar;
        atomicReference.set(dqsyVar.N(dqsbVar));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqxq
    public final dqrs a() {
        return this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqxq
    public final dqsz b() {
        return this.d;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqxq
    public final void c(boolean z) {
        this.c = z;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqxq
    public final /* synthetic */ boolean d() {
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqxq
    public final boolean e() {
        return this.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqxq
    public final boolean f() {
        return this.c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqxq
    public final void g() {
        this.b = true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqxq
    public final void h() {
        ((dqsc) this.f.getAndSet(this.e)).a();
    }
}
