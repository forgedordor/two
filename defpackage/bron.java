package defpackage;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class bron extends dqws {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public bron(String[] strArr) {
        super("parent_disallowed_conversations", strArr, null, null, null, "$primary");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: b()Ldqwl; */
    @Override // defpackage.dqws
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final brom b() {
        l();
        return new brom(this.a.a());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void c(broc... brocVarArr) {
        int iIntValue = bros.c().intValue();
        for (broc brocVar : brocVarArr) {
            if (((Integer) bros.b.getOrDefault(brocVar.toString(), -1)).intValue() > iIntValue) {
                dqru.x("columnReference.toString()", iIntValue);
            }
        }
        m(brocVarArr);
    }
}
