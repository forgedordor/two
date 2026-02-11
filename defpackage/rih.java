package defpackage;

import java.util.ArrayDeque;
import java.util.Queue;

/* compiled from: PG */
/* loaded from: classes.dex */
abstract class rih {
    private final Queue a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public rih() {
        char[] cArr = rvk.a;
        this.a = new ArrayDeque(20);
    }

    public abstract rit a();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final rit b() {
        rit ritVar = (rit) this.a.poll();
        return ritVar == null ? a() : ritVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void c(rit ritVar) {
        Queue queue = this.a;
        if (queue.size() < 20) {
            queue.offer(ritVar);
        }
    }
}
