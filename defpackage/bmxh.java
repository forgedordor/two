package defpackage;

/* compiled from: PG */
/* loaded from: classes7.dex */
public class bmxh extends dqpg {
    public long a;
    public long b;
    public String c;
    public String d;
    public epjl e;
    public byte[] f;
    public long g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public bmxh() {
        super(bmyr.e());
        this.e = epjl.CMS_DATA_PROVIDER_UNSPECIFIED;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final bmxf a() {
        bmxg bmxgVar = new bmxg();
        bmxgVar.aD(aB());
        bmxgVar.a = this.a;
        bmxgVar.b = this.b;
        bmxgVar.c = this.c;
        bmxgVar.d = this.d;
        bmxgVar.e = this.e;
        bmxgVar.f = this.f;
        bmxgVar.g = this.g;
        bmxgVar.cM = aC();
        return bmxgVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b(epjl epjlVar) {
        int i = this.aB;
        if (i < 59660) {
            dqru.x("cms_data_provider_type", i);
        }
        aE(4);
        this.e = epjlVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void c(String str) {
        aE(3);
        this.d = str;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void d(String str) {
        aE(2);
        this.c = str;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void e(long j) {
        aE(1);
        this.b = j;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void f(long j) {
        aE(6);
        this.g = j;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void g(byte[] bArr) {
        aE(5);
        this.f = bArr;
    }
}
