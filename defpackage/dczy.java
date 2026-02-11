package defpackage;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class dczy extends Exception {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dczy(String str) {
        super(String.format("Protocol version %s not supported", str));
    }
}
