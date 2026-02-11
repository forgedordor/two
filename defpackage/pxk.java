package defpackage;

import android.content.Context;
import java.util.concurrent.Executor;

/* compiled from: PG */
/* loaded from: classes.dex */
public class pxk implements pxi {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.pxi
    public void a(Context context, Executor executor, final lbz lbzVar) {
        executor.execute(new Runnable() { // from class: pxj
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.lang.Runnable
            public final void run() {
                lbzVar.accept(new pxc(fcvo.a));
            }
        });
    }

    @Override // defpackage.pxi
    public void b(lbz lbzVar) {
    }
}
