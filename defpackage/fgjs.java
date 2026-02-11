package defpackage;

import j$.util.DesugarCollections;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class fgjs implements fgmb {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fgmb
    public final Set a() {
        HashSet hashSet = new HashSet(1);
        Object obj = new Object[]{'\\'}[0];
        obj.getClass();
        if (hashSet.add(obj)) {
            return DesugarCollections.unmodifiableSet(hashSet);
        }
        Objects.toString(obj);
        throw new IllegalArgumentException("duplicate element: ".concat(obj.toString()));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fgmb
    public final fgma b() {
        return new fgjt();
    }
}
