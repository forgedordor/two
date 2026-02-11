package defpackage;

import java.util.Iterator;
import java.util.Map;

/* compiled from: PG */
/* loaded from: classes5.dex */
final class evvd implements Iterator {
    final /* synthetic */ evvf a;
    private int b = -1;
    private boolean c;
    private Iterator d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public evvd(evvf evvfVar) {
        this.a = evvfVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final Iterator a() {
        if (this.d == null) {
            this.d = this.a.c.entrySet().iterator();
        }
        return this.d;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i = this.b + 1;
        evvf evvfVar = this.a;
        if (i >= evvfVar.b) {
            return !evvfVar.c.isEmpty() && a().hasNext();
        }
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        this.c = true;
        int i = this.b + 1;
        this.b = i;
        evvf evvfVar = this.a;
        return i < evvfVar.b ? (evvc) evvfVar.a[i] : (Map.Entry) a().next();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.Iterator
    public final void remove() {
        if (!this.c) {
            throw new IllegalStateException("remove() was called before next()");
        }
        this.c = false;
        evvf evvfVar = this.a;
        evvfVar.e();
        int i = this.b;
        if (i >= evvfVar.b) {
            a().remove();
        } else {
            this.b = i - 1;
            evvfVar.c(i);
        }
    }
}
