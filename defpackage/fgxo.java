package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
public class fgxo extends fgxh {
    private byte[] a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fgxo(int i) {
        super(i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fgxh
    public final String a() {
        StringBuffer stringBuffer = new StringBuffer("<");
        stringBuffer.append(fhau.a(this.a));
        stringBuffer.append(">");
        return stringBuffer.toString();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fgxh
    public final void b(fgxc fgxcVar) {
        this.a = fgxcVar.h();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fgxh
    public final void c(fgxe fgxeVar) {
        fgxeVar.a(this.a);
    }
}
