package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class fgzi extends IllegalArgumentException {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fgzi(fgyu fgyuVar) {
        StringBuffer stringBuffer = new StringBuffer("'");
        stringBuffer.append(fgyuVar);
        stringBuffer.append("' is not an absolute name");
        super(stringBuffer.toString());
    }
}
