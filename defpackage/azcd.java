package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class azcd extends dqws {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public azcd(String[] strArr) {
        super("message_captions_backup", strArr, null, null, null, "backup");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: b()Ldqwl; */
    @Override // defpackage.dqws
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final azcc b() {
        l();
        return new azcc(this.a.a());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void c(azbs... azbsVarArr) {
        int iA = azcg.b().a();
        Integer.valueOf(iA).getClass();
        for (azbs azbsVar : azbsVarArr) {
            if (((Integer) azcg.b.getOrDefault(azbsVar.toString(), -1)).intValue() > iA) {
                dqru.x("columnReference.toString()", iA);
            }
        }
        m(azbsVarArr);
    }
}
