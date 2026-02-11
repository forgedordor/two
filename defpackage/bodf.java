package defpackage;

import java.util.function.Function;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class bodf extends dqtb {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public bodf() {
        super("conversation_pin", "$primary");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a(Function function) {
        String[] strArr = bodn.a;
        this.b = new bodl((bodm) function.apply(new bodm()));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqtb
    public final /* bridge */ /* synthetic */ dqta b() {
        return new bode(this.a.a(), this.b);
    }
}
