package defpackage;

/* compiled from: PG */
/* loaded from: classes7.dex */
public class btnr extends dqpg {
    public String a;
    public String b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public btnr() {
        super(bton.b());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final btnp a() {
        btnq btnqVar = new btnq();
        btnqVar.aD(aB());
        btnqVar.a = this.a;
        btnqVar.b = this.b;
        btnqVar.cM = aC();
        return btnqVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b(String str) {
        aE(0);
        this.a = str;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void c(String str) {
        aE(1);
        this.b = str;
    }
}
