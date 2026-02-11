package defpackage;

/* compiled from: PG */
/* loaded from: classes7.dex */
public class ccev extends dqpg {
    public String a;
    public String b;
    public byte[] c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ccev() {
        super(ccfu.a().M());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final ccet a() {
        cceu cceuVar = new cceu();
        cceuVar.aD(aB());
        cceuVar.a = this.a;
        cceuVar.b = this.b;
        cceuVar.c = this.c;
        cceuVar.cM = aC();
        return cceuVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b(byte[] bArr) {
        aE(2);
        this.c = bArr;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void c(String str) {
        aE(1);
        this.b = str;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void d(String str) {
        aE(0);
        this.a = str;
    }
}
