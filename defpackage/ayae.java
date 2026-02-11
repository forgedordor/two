package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class ayae implements fdae {
    final /* synthetic */ AtomicBoolean a;
    final /* synthetic */ aybe b;
    final /* synthetic */ fdci c;
    final /* synthetic */ int d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ayae(AtomicBoolean atomicBoolean, aybe aybeVar, fdci fdciVar, int i) {
        this.a = atomicBoolean;
        this.b = aybeVar;
        this.c = fdciVar;
        this.d = i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdae
    public final /* bridge */ /* synthetic */ Object invoke() {
        this.a.set(true);
        return ((cnqt) this.b.F.b()).f((alqm) this.c.a, this.d);
    }
}
