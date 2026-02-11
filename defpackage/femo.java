package defpackage;

import java.text.MessageFormat;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class femo extends Exception {
    private static final long serialVersionUID = 6116644246112002214L;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public femo(String str, int i) {
        super(String.valueOf(MessageFormat.format("Error at line {0}:", Integer.valueOf(i))).concat(String.valueOf(str)));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public femo(String str, int i, Throwable th) {
        super(String.valueOf(MessageFormat.format("Error at line {0}:", Integer.valueOf(i))).concat(String.valueOf(str)), th);
    }
}
