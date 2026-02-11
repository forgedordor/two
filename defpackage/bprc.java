package defpackage;

import java.util.function.Function;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class bprc extends dqye {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public bprc() {
        super("generic_worker_queue");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: b()Ldqyd; */
    /* JADX DEBUG: Possible override for method dqye.a()Ldqsy; */
    @Override // defpackage.dqye
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final bprb b() {
        ah();
        return new bprb(this.c, this.a, this.b, this.d.g(), this.e.g());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void c(boolean z) {
        this.a.put("in_flight", Boolean.valueOf(z));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void d(Function function) {
        String[] strArr = bprf.a;
        af(new bprd((bpre) function.apply(new bpre())));
    }
}
