package defpackage;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class cmmr extends RuntimeException {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cmmr() {
        super("BCM is used, but legacy access to telephony was performed. Calling getOrCreateThreadId when BCM is used is not allowed");
    }
}
