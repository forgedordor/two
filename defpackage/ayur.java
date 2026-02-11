package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class ayur extends dqws {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ayur(String[] strArr) {
        super("conversation_participants_backup", strArr, null, null, null, "backup");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: b()Ldqwl; */
    @Override // defpackage.dqws
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final ayuq b() {
        l();
        return new ayuq(this.a.a());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void c(ayub... ayubVarArr) {
        int iIntValue = ayuu.c().intValue();
        for (ayub ayubVar : ayubVarArr) {
            if (((Integer) ayuu.b.getOrDefault(ayubVar.toString(), -1)).intValue() > iIntValue) {
                dqru.x("columnReference.toString()", iIntValue);
            }
        }
        m(ayubVarArr);
    }
}
