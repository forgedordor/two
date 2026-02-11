package defpackage;

import com.google.common.util.concurrent.SettableFuture;
import j$.time.Instant;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class dfvh {
    public final SettableFuture a = SettableFuture.create();
    public cjjd b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dfvh(cjjd cjjdVar) {
        this.b = cjjdVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a(Throwable th) {
        this.a.setException(th);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b(cjjf cjjfVar) {
        this.a.set(cjjfVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final synchronized void c(Instant instant) {
        cjjc cjjcVar = (cjjc) this.b.toBuilder();
        int i = this.b.h + 1;
        cjjcVar.copyOnWrite();
        cjjd cjjdVar = (cjjd) cjjcVar.instance;
        cjjdVar.b |= 8;
        cjjdVar.h = i;
        evvp evvpVarB = evwz.b(instant);
        cjjcVar.copyOnWrite();
        cjjd cjjdVar2 = (cjjd) cjjcVar.instance;
        evvpVarB.getClass();
        cjjdVar2.g = evvpVarB;
        cjjdVar2.b |= 4;
        this.b = (cjjd) cjjcVar.build();
    }
}
