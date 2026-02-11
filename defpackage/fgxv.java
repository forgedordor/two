package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class fgxv extends IllegalArgumentException {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fgxv(int i) {
        StringBuffer stringBuffer = new StringBuffer("Invalid DNS type: ");
        stringBuffer.append(i);
        super(stringBuffer.toString());
    }
}
