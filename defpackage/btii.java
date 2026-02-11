package defpackage;

import java.util.function.Function;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class btii extends dqws {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public btii(String[] strArr) {
        super("reminders", strArr, null, null, null, "$primary");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: b()Ldqwl; */
    @Override // defpackage.dqws
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final btig b() {
        l();
        return new btig(this.a.a());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void c(Function function) {
        bths[] bthsVarArr = {(bths) function.apply(btin.c)};
        int iIntValue = btin.e().intValue();
        if (((Integer) btin.b.getOrDefault(bthsVarArr[0].toString(), -1)).intValue() > iIntValue) {
            dqru.x("columnReference.toString()", iIntValue);
        }
        m(bthsVarArr);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void d(btim btimVar) {
        k(new btil(btimVar));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void e(Function function) {
        String[] strArr = btin.a;
        k(new btil((btim) function.apply(new btim())));
    }
}
