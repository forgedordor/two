package defpackage;

import java.util.Iterator;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes5.dex */
final class erfj implements Iterable {
    final /* synthetic */ List a;
    final /* synthetic */ List b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public erfj(List list, List list2) {
        this.a = list;
        this.b = list2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new erfl(this.a.iterator(), this.b.iterator());
    }
}
