package defpackage;

import java.util.function.Function;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class bqtt extends dqtb {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public bqtt() {
        super("message_status", "$primary");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a(Function function) {
        String[] strArr = bqub.a;
        this.b = new bqtz((bqua) function.apply(new bqua()));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqtb
    public final /* bridge */ /* synthetic */ dqta b() {
        return new bqts(this.a.a(), this.b);
    }
}
