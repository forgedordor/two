package defpackage;

import java.util.Comparator;
import java.util.SortedMap;
import java.util.SortedSet;

/* compiled from: PG */
/* loaded from: classes5.dex */
class ekbb extends ekau implements SortedMap {
    SortedSet d;
    final /* synthetic */ ekbi e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ekbb(ekbi ekbiVar, SortedMap sortedMap) {
        super(ekbiVar, sortedMap);
        this.e = ekbiVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.SortedMap
    public final Comparator comparator() {
        return h().comparator();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.SortedMap
    public final Object firstKey() {
        return h().firstKey();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public SortedMap h() {
        return (SortedMap) this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public SortedMap headMap(Object obj) {
        return new ekbb(this.e, h().headMap(obj));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: g()Ljava/util/Set; */
    @Override // defpackage.ekmh
    public SortedSet i() {
        return new ekbc(this.e, h());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: keySet()Ljava/util/Set; */
    @Override // defpackage.ekau, defpackage.ekmh, java.util.AbstractMap, java.util.Map
    /* renamed from: j */
    public SortedSet keySet() {
        SortedSet sortedSet = this.d;
        if (sortedSet != null) {
            return sortedSet;
        }
        SortedSet sortedSetI = i();
        this.d = sortedSetI;
        return sortedSetI;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.SortedMap
    public final Object lastKey() {
        return h().lastKey();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public SortedMap subMap(Object obj, Object obj2) {
        return new ekbb(this.e, h().subMap(obj, obj2));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public SortedMap tailMap(Object obj) {
        return new ekbb(this.e, h().tailMap(obj));
    }
}
