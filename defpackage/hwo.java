package defpackage;

import j$.util.Set;
import java.util.Collection;
import java.util.Iterator;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class hwo<E> extends fcuo<E> implements Set<E>, Collection, hut, fdcn {
    public static final hwo a;
    public final Object b;
    public final Object c;
    public final hvp d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        hwr hwrVar = hwr.a;
        a = new hwo(hwrVar, hwrVar, hvp.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public hwo(Object obj, Object obj2, hvp hvpVar) {
        this.b = obj;
        this.c = obj2;
        this.d = hvpVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcub
    public final int a() {
        return this.d.b();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcub, java.util.Collection
    public final boolean contains(Object obj) {
        return this.d.containsKey(obj);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcuo, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator<E> iterator() {
        return new hwp(this.b, this.d);
    }
}
