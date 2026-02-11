package defpackage;

import j$.time.Instant;

/* compiled from: PG */
/* loaded from: classes7.dex */
public class btml extends dqpg {
    public String a;
    public Instant b;
    public Instant c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public btml() {
        super(btnj.b().M());
        this.b = bart.b(0L);
        this.c = bart.b(0L);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final btmj a() {
        btmk btmkVar = new btmk();
        btmkVar.aD(aB());
        btmkVar.a = this.a;
        btmkVar.b = this.b;
        btmkVar.c = this.c;
        btmkVar.cM = aC();
        return btmkVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b(Instant instant) {
        aE(2);
        this.c = instant;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void c(Instant instant) {
        aE(1);
        this.b = instant;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void d(String str) {
        aE(0);
        this.a = str;
    }
}
