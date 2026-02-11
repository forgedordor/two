package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class hwm extends hwh {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.Iterator
    public final Object next() {
        int i = this.b;
        this.b = i + 2;
        return this.a[i + 1];
    }
}
