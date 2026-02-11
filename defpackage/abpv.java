package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class abpv extends RuntimeException {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public abpv() {
        super("sendMessage was called on JsBridgeTransport before it is ready to accept messages.");
    }
}
