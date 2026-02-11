package defpackage;

import java.util.function.Function;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class bpzs extends dqws<bpze, bpzr, bpzs, bpyn, bpzd> {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public bpzs(String[] strArr) {
        super("messages_annotations", strArr, null, null, null, "$primary");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void f(bpzd... bpzdVarArr) {
        int iIntValue = bpzx.c().intValue();
        for (bpzd bpzdVar : bpzdVarArr) {
            if (((Integer) bpzx.b.getOrDefault(bpzdVar.toString(), -1)).intValue() > iIntValue) {
                dqru.x("columnReference.toString()", iIntValue);
            }
        }
        m(bpzdVarArr);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: b()Ldqwl; */
    @Override // defpackage.dqws
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final bpzr b() {
        l();
        return new bpzr(this.a.a());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void c(Function function) {
        f((bpzd[]) function.apply(bpzx.c));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void d(Function function) {
        f((bpzd) function.apply(bpzx.c));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void e(Function function) {
        String[] strArr = bpzx.a;
        k(new bpzv((bpzw) function.apply(new bpzw())));
    }
}
