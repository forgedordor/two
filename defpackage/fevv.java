package defpackage;

import java.util.StringTokenizer;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class fevv extends feou {
    private static final long serialVersionUID = -3273944031884755345L;
    private String c;
    private String d;
    private String e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fevv() {
        super("REQUEST-STATUS");
        fera feraVar = fera.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fenc
    public final String a() {
        StringBuffer stringBuffer = new StringBuffer();
        String str = this.c;
        if (str != null) {
            stringBuffer.append(str);
        }
        if (this.d != null) {
            stringBuffer.append(';');
            stringBuffer.append(this.d);
        }
        if (this.e != null) {
            stringBuffer.append(';');
            stringBuffer.append(this.e);
        }
        return stringBuffer.toString();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.feou
    public final void c(String str) {
        StringTokenizer stringTokenizer = new StringTokenizer(str, ";");
        if (stringTokenizer.hasMoreTokens()) {
            this.c = stringTokenizer.nextToken();
        }
        if (stringTokenizer.hasMoreTokens()) {
            this.d = stringTokenizer.nextToken();
        }
        if (stringTokenizer.hasMoreTokens()) {
            this.e = stringTokenizer.nextToken();
        }
    }
}
