package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class ffyf<E> implements Iterable<E> {
    public final List a = new ArrayList();
    public int b;
    public boolean c;
    private int d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object a(int i) {
        return this.a.get(i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean b() {
        return this.d == 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean c(Object obj) {
        List list;
        int iIndexOf;
        if (obj == null || (iIndexOf = (list = this.a).indexOf(obj)) == -1) {
            return false;
        }
        if (this.b == 0) {
            list.remove(iIndexOf);
        } else {
            this.c = true;
            list.set(iIndexOf, null);
        }
        this.d--;
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void d(Object obj) {
        if (obj != null) {
            List list = this.a;
            if (list.contains(obj)) {
                return;
            }
            list.add(obj);
            this.d++;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Iterable
    public final Iterator<E> iterator() {
        return new ffye(this);
    }
}
