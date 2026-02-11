package defpackage;

import j$.util.DesugarCollections;
import java.util.List;
import java.util.Set;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class afx extends ajn {
    final List a;
    private Set b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public afx(List list) {
        lcg.i(list);
        this.a = list;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Set a() {
        if (this.b == null) {
            this.b = DesugarCollections.unmodifiableSet(new css(this.a));
        }
        return this.b;
    }
}
