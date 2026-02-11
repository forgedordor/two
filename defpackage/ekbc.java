package defpackage;

import java.util.Comparator;
import java.util.SortedMap;
import java.util.SortedSet;

/* compiled from: PG */
/* loaded from: classes5.dex */
class ekbc extends ekax implements SortedSet {
    final /* synthetic */ ekbi c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ekbc(ekbi ekbiVar, SortedMap sortedMap) {
        super(ekbiVar, sortedMap);
        this.c = ekbiVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public SortedMap b() {
        return (SortedMap) this.d;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.SortedSet
    public final Comparator comparator() {
        return b().comparator();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.SortedSet
    public final Object first() {
        return b().firstKey();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public SortedSet headSet(Object obj) {
        return new ekbc(this.c, b().headMap(obj));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.SortedSet
    public final Object last() {
        return b().lastKey();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public SortedSet subSet(Object obj, Object obj2) {
        return new ekbc(this.c, b().subMap(obj, obj2));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public SortedSet tailSet(Object obj) {
        return new ekbc(this.c, b().tailMap(obj));
    }
}
