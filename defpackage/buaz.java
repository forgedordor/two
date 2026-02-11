package defpackage;

/* compiled from: PG */
/* loaded from: classes7.dex */
public class buaz extends dqpg {
    public long a;
    public String b;
    public String c;
    public byte[] d;
    public long e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public buaz() {
        super(bucf.b());
        this.e = 0L;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final buax a() {
        buay buayVar = new buay();
        buayVar.aD(aB());
        buayVar.a = this.a;
        buayVar.b = this.b;
        buayVar.c = this.c;
        buayVar.d = this.d;
        buayVar.e = this.e;
        buayVar.cM = aC();
        return buayVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b(byte[] bArr) {
        aE(3);
        this.d = bArr;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void c(String str) {
        aE(1);
        this.b = str;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void d(String str) {
        aE(2);
        this.c = str;
    }
}
