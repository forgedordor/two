package defpackage;

import java.util.concurrent.Executor;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class clcf implements cqae {
    final eygg a;
    public final Executor b;
    boolean c = false;
    boolean d = false;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public clcf(eygg eyggVar, eosc eoscVar) {
        this.a = eyggVar;
        this.b = new eoss(eoscVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cqae
    public final void a() {
        auvh.h(eijx.f(new Runnable() { // from class: clce
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.lang.Runnable
            public final void run() {
                clcf clcfVar = this.a;
                clcfVar.d = true;
                if (clcfVar.c) {
                    ((clds) clcfVar.a.b()).a();
                }
            }
        }, this.b));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cqae
    public final void b() {
        auvh.h(eijx.f(new Runnable() { // from class: clcb
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.lang.Runnable
            public final void run() {
                clcf clcfVar = this.a;
                clcfVar.d = false;
                if (clcfVar.c) {
                    ((clds) clcfVar.a.b()).b();
                }
            }
        }, this.b));
    }
}
