package defpackage;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class cbsy extends dqye {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cbsy() {
        super("conversation_encryption");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: b()Ldqyd; */
    /* JADX DEBUG: Possible override for method dqye.a()Ldqsy; */
    @Override // defpackage.dqye
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final cbsx b() {
        ah();
        return new cbsx(this.c, this.a, this.b, this.d.g(), this.e.g());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void c(cbqx cbqxVar) {
        if (cbqxVar == null) {
            this.a.putNull("encryption_id");
        } else {
            this.a.put("encryption_id", cbqx.a(cbqxVar));
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void d(cbqz cbqzVar) {
        this.a.put("encryption_protocol", Long.valueOf(cbqy.a(cbqzVar)));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void e(cbta cbtaVar) {
        af(new cbsz(cbtaVar));
    }
}
