package j$.util;

import java.util.SortedMap;

/* renamed from: j$.util.v, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C0181v extends C0049s implements SortedMap {
    private static final long serialVersionUID = -8806743815996713206L;
    public final SortedMap e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public C0181v(SortedMap sortedMap) {
        super(sortedMap);
        this.e = sortedMap;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.SortedMap
    public final java.util.Comparator comparator() {
        return this.e.comparator();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.SortedMap
    public final Object firstKey() {
        return this.e.firstKey();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.SortedMap
    public final SortedMap headMap(Object obj) {
        return new C0181v(this.e.headMap(obj));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.SortedMap
    public final Object lastKey() {
        return this.e.lastKey();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.SortedMap
    public final SortedMap subMap(Object obj, Object obj2) {
        return new C0181v(this.e.subMap(obj, obj2));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.SortedMap
    public final SortedMap tailMap(Object obj) {
        return new C0181v(this.e.tailMap(obj));
    }
}
