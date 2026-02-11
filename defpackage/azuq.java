package defpackage;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class azuq extends dqws {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public azuq(String[] strArr) {
        super("participants_backup", strArr, null, null, null, "backup");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: b()Ldqwl; */
    @Override // defpackage.dqws
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final azup b() {
        l();
        return new azup(this.a.a());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void c(azto... aztoVarArr) {
        int iIntValue = azut.c().intValue();
        for (azto aztoVar : aztoVarArr) {
            if (((Integer) azut.b.getOrDefault(aztoVar.toString(), -1)).intValue() > iIntValue) {
                dqru.x("columnReference.toString()", iIntValue);
            }
        }
        m(aztoVarArr);
    }
}
