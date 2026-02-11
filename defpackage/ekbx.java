package defpackage;

import j$.util.DesugarCollections;
import java.util.Collection;
import java.util.Collections;
import java.util.Map;
import java.util.Set;

/* compiled from: PG */
/* loaded from: classes5.dex */
public class ekbx extends ekbi implements ekot {
    private static final long serialVersionUID = 7431625294878419160L;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected ekbx(Map map) {
        super(map);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: d(Ljava/lang/Object;)Ljava/util/Collection; */
    @Override // defpackage.ekbi, defpackage.ekmj
    /* renamed from: D, reason: merged with bridge method [inline-methods] */
    public final Set d(Object obj) {
        return (Set) super.d(obj);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ekbi
    public /* bridge */ /* synthetic */ Collection a() {
        throw null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ekbi
    public final /* synthetic */ Collection b() {
        return Collections.EMPTY_SET;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ekbi
    public final Collection e(Collection collection) {
        return DesugarCollections.unmodifiableSet((Set) collection);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ekbi
    public final Collection f(Object obj, Collection collection) {
        return new ekbh(this, obj, (Set) collection);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: u()Ljava/util/Collection; */
    @Override // defpackage.ekbr, defpackage.ekmj
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public final Set u() {
        return (Set) super.u();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: c(Ljava/lang/Object;)Ljava/util/Collection; */
    @Override // defpackage.ekbi, defpackage.ekmj
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public final Set c(Object obj) {
        return (Set) super.c(obj);
    }
}
