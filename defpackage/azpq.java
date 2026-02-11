package defpackage;

import j$.time.Instant;
import java.util.function.Supplier;

/* compiled from: PG */
/* loaded from: classes6.dex */
public class azpq extends dqpg {
    public Instant a;
    public int b;
    public String c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public azpq() {
        super(azqo.a().M());
        this.a = Instant.EPOCH;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final azpm a(Supplier supplier) {
        azpm azpmVar = (azpm) supplier.get();
        azpmVar.aD(aB());
        azpmVar.a = this.a;
        azpmVar.b = this.b;
        azpmVar.c = this.c;
        azpmVar.cM = aC();
        return azpmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b(String str) {
        aE(2);
        this.c = str;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void c(Instant instant) {
        aE(0);
        this.a = instant;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void d(int i) {
        aE(1);
        this.b = i;
    }
}
