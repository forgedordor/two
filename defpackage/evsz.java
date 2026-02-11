package defpackage;

import java.util.AbstractList;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class evsz<T> extends AbstractList<T> {
    private final evsx a;
    private final evsy b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public evsz(evsx evsxVar, evsy evsyVar) {
        this.a = evsxVar;
        this.b = evsyVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.AbstractList, java.util.List
    public final T get(int i) {
        return (T) this.b.a(this.a.d(i));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.a.size();
    }
}
