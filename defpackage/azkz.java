package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class azkz extends dqws {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public azkz(String[] strArr) {
        super("messages_backup", strArr, null, null, null, "backup");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: b()Ldqwl; */
    @Override // defpackage.dqws
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final azkx b() {
        l();
        return new azkx(this.a.a());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void c(azjj... azjjVarArr) {
        int iIntValue = azlc.c().intValue();
        for (azjj azjjVar : azjjVarArr) {
            if (((Integer) azlc.b.getOrDefault(azjjVar.toString(), -1)).intValue() > iIntValue) {
                dqru.x("columnReference.toString()", iIntValue);
            }
        }
        m(azjjVarArr);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void d(azlb azlbVar) {
        k(new azla(azlbVar));
    }
}
