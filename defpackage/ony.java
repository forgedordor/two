package defpackage;

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class ony implements Runnable {
    public final AtomicReference a = new AtomicReference(null);
    final /* synthetic */ oog b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ony(oog oogVar) {
        this.b = oogVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Runnable
    public final void run() {
        opc opcVar = (opc) this.a.get();
        if (opcVar != null) {
            Iterator it = this.b.l.iterator();
            while (it.hasNext()) {
                ((fdap) it.next()).invoke(opcVar);
            }
        }
    }
}
