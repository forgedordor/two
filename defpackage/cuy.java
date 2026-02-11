package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class cuy<E> extends cvn<E> implements Set<E>, fdcs {
    public final cuv a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cuy(cuv cuvVar) {
        super(cuvVar);
        this.a = cuvVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cvn, java.util.Set, java.util.Collection
    public final boolean add(E e) {
        return this.a.d(e);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cvn, java.util.Set, java.util.Collection
    public final boolean addAll(Collection<? extends E> collection) {
        collection.getClass();
        cuv cuvVar = this.a;
        int i = cuvVar.g;
        for (Object obj : collection) {
            int iA = cuvVar.a(obj);
            cuvVar.b[iA] = obj;
            long[] jArr = cuvVar.c;
            int i2 = cuvVar.d;
            jArr[iA] = (i2 & 2147483647L) | 4611686016279904256L;
            if (i2 != Integer.MAX_VALUE) {
                jArr[i2] = ((2147483647L & iA) << 31) | (jArr[i2] & (-4611686016279904257L));
            }
            cuvVar.d = iA;
            if (cuvVar.e == Integer.MAX_VALUE) {
                cuvVar.e = iA;
            }
        }
        return i != cuvVar.g;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cvn, java.util.Set, java.util.Collection
    public final void clear() {
        this.a.b();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cvn, java.util.Set, java.util.Collection, java.lang.Iterable
    public final Iterator<E> iterator() {
        return new cux(this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cvn, java.util.Set, java.util.Collection
    public final boolean remove(Object obj) {
        return this.a.e(obj);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x008f, code lost:
    
        if (((((~r10) << 6) & r10) & r14) == 0) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0091, code lost:
    
        r12 = -1;
     */
    @Override // defpackage.cvn, java.util.Set, java.util.Collection
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean removeAll(Collection<?> collection) {
        int iNumberOfTrailingZeros;
        collection.getClass();
        cuv cuvVar = this.a;
        int i = cuvVar.g;
        Iterator<T> it = collection.iterator();
        while (true) {
            int i2 = 1;
            int i3 = 0;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            int iHashCode = next != null ? next.hashCode() : 0;
            int i4 = cuvVar.f;
            int i5 = iHashCode * (-862048943);
            int i6 = ((i5 ^ (i5 << 16)) >>> 7) & i4;
            while (true) {
                long[] jArr = cuvVar.a;
                int i7 = i6 >> 3;
                int i8 = (i6 & 7) << 3;
                long j = jArr[i7] >>> i8;
                long j2 = jArr[i7 + i2] << (64 - i8);
                int i9 = i2;
                int i10 = i3;
                long j3 = (j2 & ((-i8) >> 63)) | j;
                long j4 = ((r7 & 127) * 72340172838076673L) ^ j3;
                long j5 = -9187201950435737472L;
                long j6 = (~j4) & ((-72340172838076673L) + j4) & (-9187201950435737472L);
                while (true) {
                    if (j6 == 0) {
                        break;
                    }
                    iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j6) >> 3) + i6) & i4;
                    long j7 = j5;
                    if (fdbq.f(cuvVar.b[iNumberOfTrailingZeros], next)) {
                        break;
                    }
                    j6 &= (-1) + j6;
                    j5 = j7;
                }
                i3 = i10 + 8;
                i6 = (i6 + i3) & i4;
                i2 = i9;
            }
            if (iNumberOfTrailingZeros >= 0) {
                cuvVar.c(iNumberOfTrailingZeros);
            }
        }
        return i != cuvVar.g;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cvn, java.util.Set, java.util.Collection
    public final boolean retainAll(Collection<?> collection) {
        collection.getClass();
        return this.a.f(collection);
    }
}
