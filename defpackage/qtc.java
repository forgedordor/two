package defpackage;

import java.util.List;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class qtc implements qtk {
    public final List a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public qtc(List list) {
        this.a = list;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.qtk
    public final qpv a() {
        List list = this.a;
        return ((qxa) list.get(0)).e() ? new qqg(list) : new qqf(list);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.qtk
    public final List b() {
        return this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.qtk
    public final boolean c() {
        List list = this.a;
        return list.size() == 1 && ((qxa) list.get(0)).e();
    }
}
