package defpackage;

import java.util.HashSet;
import java.util.Iterator;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class baci implements cqci {
    public final HashSet a = new HashSet();
    public final Object b = new Object();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a() {
        HashSet hashSet;
        synchronized (this.b) {
            hashSet = (HashSet) this.a.clone();
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            ((bach) it.next()).a();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cqci
    public final void i(int i) {
        a();
    }
}
