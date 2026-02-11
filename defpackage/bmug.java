package defpackage;

/* compiled from: PG */
/* loaded from: classes7.dex */
public class bmug extends dqpg {
    public long a;
    public String b;
    public String c;
    public cpya d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public bmug() {
        super(bmvh.a().M());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final bmue a() {
        bmuf bmufVar = new bmuf();
        bmufVar.aD(aB());
        bmufVar.a = this.a;
        bmufVar.b = this.b;
        bmufVar.c = this.c;
        bmufVar.d = this.d;
        bmufVar.cM = aC();
        return bmufVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b(String str) {
        aE(2);
        this.c = str;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void c(cpya cpyaVar) {
        aE(3);
        this.d = cpyaVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void d(String str) {
        aE(1);
        this.b = str;
    }
}
