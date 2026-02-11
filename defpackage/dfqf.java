package defpackage;

import j$.util.Optional;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class dfqf extends dfta {
    private Optional a = Optional.empty();
    private Optional b = Optional.empty();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dfta
    public final dftb a() {
        return new dfqg(this.a, this.b);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dfta
    public final void b(dgyx dgyxVar) {
        this.a = Optional.of(dgyxVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dfta
    public final void c(dgzn dgznVar) {
        this.b = Optional.of(dgznVar);
    }
}
