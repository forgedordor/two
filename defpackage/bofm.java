package defpackage;

import java.util.function.Function;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class bofm extends dqws {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public bofm(String[] strArr) {
        super("conversation_suggestions", strArr, null, null, null, "$primary");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: b()Ldqwl; */
    @Override // defpackage.dqws
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final bofl b() {
        l();
        return new bofl(this.a.a());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void c(Function function) {
        String[] strArr = bofr.a;
        k(new bofp((bofq) function.apply(new bofq())));
    }
}
