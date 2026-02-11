package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class evtb {
    final /* synthetic */ evsu a;
    final /* synthetic */ evst b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public evtb(evsu evsuVar, evst evstVar) {
        this.a = evsuVar;
        this.b = evstVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final /* bridge */ /* synthetic */ Object a(Object obj) {
        evst evstVarA = this.a.a(((Integer) obj).intValue());
        return evstVarA == null ? this.b : evstVarA;
    }
}
