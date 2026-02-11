package defpackage;

import j$.util.Collection;
import java.util.Set;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class ally implements eyif {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static alpc a(Set set) {
        if (set.isEmpty()) {
            return new alpb();
        }
        if (set.size() <= 1) {
            return (alpc) Collection.EL.stream(set).findFirst().get();
        }
        throw new IllegalStateException("@Override CsMessagingIdentityFlags bound multiple times");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcsu
    public final /* bridge */ /* synthetic */ Object b() {
        throw null;
    }
}
