package defpackage;

import java.util.concurrent.TimeUnit;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class dzqm implements dzix {
    final /* synthetic */ eosd a;
    final /* synthetic */ dzqo b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dzqm(dzqo dzqoVar, eosd eosdVar) {
        this.a = eosdVar;
        this.b = dzqoVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dzix
    public final void i(final dzfh dzfhVar) {
        dzqo dzqoVar = this.b;
        dzqoVar.d.a(3, dzfhVar.a);
        dzqoVar.a();
        dzqoVar.f = this.a.schedule(new Runnable() { // from class: dzqk
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.lang.Runnable
            public final void run() {
                this.a.b.d.a(5, dzfhVar.a);
            }
        }, 10L, TimeUnit.SECONDS);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dzix
    public final void j(final dzfh dzfhVar) {
        dzqo dzqoVar = this.b;
        dzqoVar.d.a(4, dzfhVar.a);
        dzqoVar.a();
        dzqoVar.e = this.a.schedule(new Runnable() { // from class: dzql
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.lang.Runnable
            public final void run() {
                this.a.b.d.a(6, dzfhVar.a);
            }
        }, 10L, TimeUnit.SECONDS);
    }
}
