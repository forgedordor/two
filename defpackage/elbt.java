package defpackage;

import java.util.Set;

/* compiled from: PG */
/* loaded from: classes5.dex */
final class elbt extends eket {
    private final ejxr a;
    private final Set b;
    private final ejxr c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public elbt(Set set, ejxr ejxrVar, ejxr ejxrVar2) {
        this.b = set;
        this.a = ejxrVar;
        this.c = ejxrVar2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: b()Ljava/util/Collection; */
    /* JADX DEBUG: Method merged with bridge method: hp()Ljava/lang/Object; */
    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.ekei, defpackage.eker
    /* renamed from: c, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final Set hp() {
        if (((Boolean) this.a.get()).booleanValue()) {
            return this.b;
        }
        throw new IllegalStateException((String) this.c.get());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eket, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.b.hashCode();
    }
}
