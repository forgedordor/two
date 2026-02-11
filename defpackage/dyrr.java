package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dyrr extends dyua {
    public dyuc a;
    public dyuo b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dyrr() {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dyua
    public final dyud a() {
        dyuo dyuoVar;
        dyuc dyucVar = this.a;
        if (dyucVar != null && (dyuoVar = this.b) != null) {
            return new dyrs(dyucVar, dyuoVar);
        }
        StringBuilder sb = new StringBuilder();
        if (this.a == null) {
            sb.append(" onContinueWithAccountListenerWithAsyncCallback");
        }
        if (this.b == null) {
            sb.append(" features");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dyua
    public final void b(dyuc dyucVar) {
        this.a = dyucVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public dyrr(dyud dyudVar) {
        dyrs dyrsVar = (dyrs) dyudVar;
        this.a = dyrsVar.a;
        this.b = dyrsVar.b;
    }
}
