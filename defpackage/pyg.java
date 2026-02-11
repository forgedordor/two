package defpackage;

import android.app.Activity;
import java.util.concurrent.Executor;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class pyg {
    public final Activity a;
    public final lbz b;
    public pxc c;
    private final Executor d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public pyg(Activity activity, Executor executor, lbz lbzVar) {
        this.a = activity;
        this.d = executor;
        this.b = lbzVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a(final pxc pxcVar) {
        this.c = pxcVar;
        this.d.execute(new Runnable() { // from class: pyf
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.lang.Runnable
            public final void run() {
                this.a.b.accept(pxcVar);
            }
        });
    }
}
