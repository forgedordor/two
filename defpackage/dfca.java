package defpackage;

import java.util.TimerTask;

/* compiled from: PG */
/* loaded from: classes4.dex */
abstract class dfca extends TimerTask {
    protected final String a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dfca(String str) {
        this.a = str;
    }

    protected abstract void a();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        a();
    }
}
