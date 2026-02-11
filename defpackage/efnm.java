package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class efnm implements efoe {
    private final efof a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public efnm(efof efofVar) {
        this.a = efofVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.efoe
    public final eflb a(efnd efndVar) {
        return this.a.a(efndVar.a()).a(efndVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.efoe
    public final efnd b(eflb eflbVar) throws efoc {
        efnl efnlVar = new efnl(this.a);
        eflbVar.hl(efnlVar);
        boolean z = true;
        if (!efnlVar.a() && !efnlVar.b.isPresent()) {
            z = false;
        }
        ejwl.l(z);
        if (efnlVar.a()) {
            return (efnd) efnlVar.a.get();
        }
        throw new efoc("Error serializing message.", (Throwable) efnlVar.b.get());
    }
}
