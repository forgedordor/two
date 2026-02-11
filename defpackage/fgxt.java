package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class fgxt extends IllegalArgumentException {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fgxt(int i) {
        StringBuffer stringBuffer = new StringBuffer("Invalid DNS class: ");
        stringBuffer.append(i);
        super(stringBuffer.toString());
    }
}
