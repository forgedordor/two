package defpackage;

import android.os.Handler;
import android.os.Looper;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class lxb {
    public final lvn a;
    private final Handler b = new Handler(Looper.getMainLooper());
    private lxa c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public lxb(lvj lvjVar) {
        this.a = new lvn(lvjVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a(lva lvaVar) {
        lxa lxaVar = this.c;
        if (lxaVar != null) {
            lxaVar.run();
        }
        lxa lxaVar2 = new lxa(this.a, lvaVar);
        this.c = lxaVar2;
        this.b.postAtFrontOfQueue(lxaVar2);
    }
}
