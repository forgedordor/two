package defpackage;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class cbff extends dqye {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cbff() {
        super("work_queue");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: b()Ldqyd; */
    /* JADX DEBUG: Possible override for method dqye.a()Ldqsy; */
    @Override // defpackage.dqye
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final cbfe b() {
        ah();
        return new cbfe(this.c, this.a, this.b, this.d.g(), this.e.g());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void c(long j) {
        String[] strArr = cbfi.a;
        cbfh cbfhVar = new cbfh();
        cbfhVar.c(j);
        aj(new cbfg(cbfhVar), "work_queue-buildAndUpdateForId");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void d() {
        int iIntValue = cbfi.c().intValue();
        int iIntValue2 = cbfi.c().intValue();
        if (iIntValue2 < 45030) {
            dqru.x("scheduled_in_workmanager", iIntValue2);
        }
        if (iIntValue >= 45030) {
            this.a.put("scheduled_in_workmanager", (Boolean) true);
        }
    }
}
