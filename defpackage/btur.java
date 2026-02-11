package defpackage;

import java.util.function.Function;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class btur extends dqws {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public btur(String[] strArr) {
        super("restore_workflow_scratch_suffix", strArr, null, null, null, "$primary");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: b()Ldqwl; */
    @Override // defpackage.dqws
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final btuq b() {
        l();
        return new btuq(this.a.a());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void c(Function function) {
        String[] strArr = btuu.a;
        k(new btus((btut) function.apply(new btut())));
    }
}
