package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class hwi extends hwh {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        int i = this.b;
        this.b = i + 2;
        Object[] objArr = this.a;
        return new hvn(objArr[i], objArr[i + 1]);
    }
}
