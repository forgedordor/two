package defpackage;

/* compiled from: PG */
/* loaded from: classes7.dex */
public class bpah extends dqpg {
    public String a;
    public String b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public bpah() {
        super(bpbc.a().M());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final bpaf a() {
        bpag bpagVar = new bpag();
        bpagVar.aD(aB());
        bpagVar.a = this.a;
        bpagVar.b = this.b;
        bpagVar.cM = aC();
        return bpagVar;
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
