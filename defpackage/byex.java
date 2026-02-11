package defpackage;

import j$.util.Optional;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class byex implements byfc {
    private final Optional a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public byex(Optional optional) {
        this.a = optional;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.byfc
    public final eiju a(bppd bppdVar) {
        ejwl.a(d(bppdVar));
        Optional optional = this.a;
        if (!optional.isEmpty()) {
        }
        return eijx.e(true);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.byfc
    public final boolean d(bppd bppdVar) {
        return (bppdVar.o() & 4) != 0 && bppdVar.m() == 1;
    }
}
