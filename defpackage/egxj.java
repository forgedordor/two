package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class egxj extends RuntimeException {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public egxj(String str) {
        super("A state change that was assumed to be impossible has occurred in a read flow. Please report any occurrence of this exception with the complete stack trace and any test that reproduces the condition at go/tiktok-bug. Constraint broken: ".concat(str));
    }
}
