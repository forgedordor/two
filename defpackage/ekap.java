package defpackage;

import j$.util.DesugarCollections;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* compiled from: PG */
/* loaded from: classes5.dex */
public class ekap extends ekbi implements ekjo {
    private static final long serialVersionUID = 6588350623831699109L;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected ekap(Map map) {
        super(map);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ekbi
    public /* bridge */ /* synthetic */ Collection a() {
        throw null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ekbi
    public final /* synthetic */ Collection b() {
        return Collections.EMPTY_LIST;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ekbi
    public final Collection e(Collection collection) {
        return DesugarCollections.unmodifiableList((List) collection);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ekbi
    public final Collection f(Object obj, Collection collection) {
        return n(obj, (List) collection, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: c(Ljava/lang/Object;)Ljava/util/Collection; */
    @Override // defpackage.ekbi, defpackage.ekmj
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public final List c(Object obj) {
        return (List) super.c(obj);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: d(Ljava/lang/Object;)Ljava/util/Collection; */
    @Override // defpackage.ekbi, defpackage.ekmj
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public final List d(Object obj) {
        return (List) super.d(obj);
    }
}
