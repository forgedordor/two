package defpackage;

import java.util.Map;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class iws implements ixn {
    final /* synthetic */ iwy a;
    final /* synthetic */ int b;
    final /* synthetic */ ixn c;
    private final /* synthetic */ ixn d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public iws(ixn ixnVar, iwy iwyVar, int i, ixn ixnVar2) {
        this.a = iwyVar;
        this.b = i;
        this.c = ixnVar2;
        this.d = ixnVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ixn
    public final int j() {
        return this.d.j();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ixn
    public final int k() {
        return this.d.k();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ixn
    public final Map m() {
        return this.d.m();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ixn
    public final fdap n() {
        return this.d.n();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ixn
    public final void o() {
        iwy iwyVar = this.a;
        iwyVar.d = this.b;
        this.c.o();
        iwyVar.g(iwyVar.d);
    }
}
