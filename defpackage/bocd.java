package defpackage;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class bocd extends dqye {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public bocd() {
        super("conversation_participants");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: b()Ldqyd; */
    /* JADX DEBUG: Possible override for method dqye.a()Ldqsy; */
    @Override // defpackage.dqye
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final bocc b() {
        ah();
        return new bocc(this.c, this.a, this.b, this.d.g(), this.e.g());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void c(auej auejVar) {
        int iIntValue = bocg.d().intValue();
        int iIntValue2 = bocg.d().intValue();
        if (iIntValue2 < 58570) {
            dqru.x("rcs_group_join_status", iIntValue2);
        }
        if (iIntValue >= 58570) {
            if (auejVar == null) {
                this.a.putNull("rcs_group_join_status");
            } else {
                this.a.put("rcs_group_join_status", Integer.valueOf(auejVar.e));
            }
        }
    }
}
