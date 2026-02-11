package defpackage;

import java.util.function.Function;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class bpzm extends dqtb {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public bpzm() {
        super("messages_annotations", "$primary");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a(Function function) {
        String[] strArr = bpzx.a;
        this.b = new bpzv((bpzw) function.apply(new bpzw()));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqtb
    public final /* bridge */ /* synthetic */ dqta b() {
        return new bpzl(this.a.a(), this.b);
    }
}
