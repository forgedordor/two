package defpackage;

import android.util.SparseArray;

/* compiled from: PG */
/* loaded from: classes.dex */
final class lou {
    public lol a;
    private final SparseArray b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private lou() {
        this(1);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final lou a(int i) {
        return (lou) this.b.get(i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final void b(lol lolVar, int i, int i2) {
        lou louVarA = a(lolVar.a(i));
        if (louVarA == null) {
            louVarA = new lou(1);
            this.b.put(lolVar.a(i), louVarA);
        }
        if (i2 > i) {
            louVarA.b(lolVar, i + 1, i2);
        } else {
            louVarA.a = lolVar;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public lou(int i) {
        this.b = new SparseArray(i);
    }
}
