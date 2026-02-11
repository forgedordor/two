package defpackage;

import java.util.HashSet;
import java.util.Iterator;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class fdej extends fcuc {
    private final Iterator a;
    private final HashSet b = new HashSet();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fdej(Iterator it) {
        this.a = it;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcuc
    protected final void a() {
        Object next;
        do {
            Iterator it = this.a;
            if (!it.hasNext()) {
                b();
                return;
            }
            next = it.next();
        } while (!this.b.add(next));
        c(next);
    }
}
