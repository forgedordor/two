package defpackage;

import java.util.Collection;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class ekmy extends eknc implements ekjo {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ekmy(ekjo ekjoVar, ekma ekmaVar) {
        super(ekjoVar, ekmaVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: a(Ljava/lang/Object;Ljava/util/Collection;)Ljava/util/Collection; */
    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // defpackage.eknc
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final List a(final Object obj, Collection collection) {
        return ekjz.g((List) collection, new ejvr() { // from class: ekmx
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejvr
            public final Object apply(Object obj2) {
                return this.a.b.a(obj, obj2);
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: c(Ljava/lang/Object;)Ljava/util/Collection; */
    @Override // defpackage.eknc, defpackage.ekmj
    /* renamed from: g */
    public final List c(Object obj) {
        return a(obj, this.a.c(obj));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: d(Ljava/lang/Object;)Ljava/util/Collection; */
    @Override // defpackage.eknc, defpackage.ekmj
    /* renamed from: h */
    public final List d(Object obj) {
        return a(obj, this.a.d(obj));
    }
}
