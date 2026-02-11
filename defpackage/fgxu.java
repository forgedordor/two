package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class fgxu extends IllegalArgumentException {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fgxu(long j) {
        StringBuffer stringBuffer = new StringBuffer("Invalid DNS TTL: ");
        stringBuffer.append(j);
        super(stringBuffer.toString());
    }
}
