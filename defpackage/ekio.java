package defpackage;

import java.util.Iterator;

/* compiled from: PG */
/* loaded from: classes5.dex */
final class ekio extends ekeh {
    final /* synthetic */ Iterable a;
    final /* synthetic */ ejvr b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ekio(Iterable iterable, ejvr ejvrVar) {
        this.a = iterable;
        this.b = ejvrVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return ekjc.j(this.a.iterator(), this.b);
    }
}
