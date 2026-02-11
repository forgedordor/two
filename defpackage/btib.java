package defpackage;

import java.util.function.Function;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class btib extends dqtb {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public btib() {
        super("reminders", "$primary");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a(Function function) {
        String[] strArr = btin.a;
        this.b = new btil((btim) function.apply(new btim()));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqtb
    public final /* bridge */ /* synthetic */ dqta b() {
        return new btia(this.a.a(), this.b);
    }
}
