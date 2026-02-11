package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class ayze extends dqws {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ayze(String[] strArr) {
        super("conversations_backup", strArr, null, null, null, "backup");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: b()Ldqwl; */
    @Override // defpackage.dqws
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final ayzd b() {
        l();
        return new ayzd(this.a.a());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void c(ayya... ayyaVarArr) {
        int iIntValue = ayzh.c().intValue();
        for (ayya ayyaVar : ayyaVarArr) {
            if (((Integer) ayzh.b.getOrDefault(ayyaVar.toString(), -1)).intValue() > iIntValue) {
                dqru.x("columnReference.toString()", iIntValue);
            }
        }
        m(ayyaVarArr);
    }
}
