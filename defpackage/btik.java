package defpackage;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class btik extends dqye {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public btik() {
        super("reminders");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: b()Ldqyd; */
    /* JADX DEBUG: Possible override for method dqye.a()Ldqsy; */
    @Override // defpackage.dqye
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final btij b() {
        ah();
        return new btij(this.c, this.a, this.b, this.d.g(), this.e.g());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void c(bvdw bvdwVar) {
        if (bvdwVar == null) {
            this.a.putNull("status");
        } else {
            this.a.put("status", Integer.valueOf(bvdwVar.ordinal()));
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void d(btim btimVar) {
        af(new btil(btimVar));
    }
}
