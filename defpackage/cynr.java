package defpackage;

import j$.util.Optional;

/* compiled from: PG */
/* loaded from: classes3.dex */
final class cynr implements efzm {
    final /* synthetic */ cyns a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cynr(cyns cynsVar) {
        this.a = cynsVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.efzm
    public final void a(efzk efzkVar) {
        if (abxb.b()) {
            cyns cynsVar = this.a;
            cynsVar.o = Optional.of(efzkVar.a());
            cynsVar.b(cynsVar.o);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.efzm
    public final void c(efyg efygVar) {
        if (abxb.b()) {
            cyns cynsVar = this.a;
            cynsVar.o = Optional.empty();
            ((abxv) cynsVar.m.b()).a(efygVar);
        }
    }

    @Override // defpackage.efzm
    public final /* synthetic */ void b() {
    }

    @Override // defpackage.efzm
    public final /* synthetic */ void d() {
    }
}
