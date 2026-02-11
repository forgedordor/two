package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public class agrl extends Exception {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public agrl(String str, Exception exc) {
        super("Penpal generated no results. Reason code: ".concat(str), exc);
    }
}
