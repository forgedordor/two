package defpackage;

import java.util.function.Function;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class bmma extends dqws {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public bmma(String[] strArr) {
        super("business_conversations_metadata", strArr, null, null, null, "$primary");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: b()Ldqwl; */
    @Override // defpackage.dqws
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final bmlz b() {
        l();
        return new bmlz(this.a.a());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void c(Function function) {
        String[] strArr = bmmf.a;
        k(new bmmd((bmme) function.apply(new bmme())));
    }
}
