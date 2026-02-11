package defpackage;

import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class bjd {
    public bit a = null;
    private final Executor b;
    private final ana c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public bjd(Executor executor, ana anaVar) {
        this.b = executor;
        this.c = anaVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final bit a(bit bitVar) {
        bit bitVar2 = this.a;
        this.a = bitVar;
        return bitVar2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b() {
        try {
            Executor executor = this.b;
            final ana anaVar = this.c;
            anaVar.getClass();
            executor.execute(new Runnable() { // from class: bjc
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.lang.Runnable
                public final void run() {
                    anm anmVar = anaVar.b;
                    if (anmVar.A == 4 || anmVar.A == 5) {
                        anmVar.D(false);
                    }
                }
            });
        } catch (RejectedExecutionException e) {
            bbs.d("CameraStateRegistry", "Unable to notify camera to open.", e);
        }
    }
}
