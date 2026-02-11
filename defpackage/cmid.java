package defpackage;

import java.util.concurrent.Callable;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class cmid implements cmir {
    final /* synthetic */ cmio a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cmid(cmio cmioVar) {
        this.a = cmioVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cmir
    public final eiju a() {
        cmio cmioVar = this.a;
        final cmit cmitVar = cmioVar.i;
        return eijx.f(new Runnable() { // from class: cmib
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.lang.Runnable
            public final void run() {
                cmitVar.b();
            }
        }, cmioVar.c);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cmir
    public final eiju b() {
        final cmio cmioVar = this.a;
        return eijx.g(new Callable() { // from class: cmic
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.concurrent.Callable
            public final Object call() {
                cmio cmioVar2 = cmioVar;
                return (evuh) cmioVar2.i.a().orElse(cmioVar2.g);
            }
        }, cmioVar.c);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cmis
    public final void c() {
        this.a.i.c();
    }
}
