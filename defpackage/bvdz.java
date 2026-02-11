package defpackage;

/* compiled from: PG */
/* loaded from: classes7.dex */
public enum bvdz {
    VERIFICATION_NA,
    VERIFICATION_VERIFIED,
    VERIFICATION_UNVERIFIED,
    VERIFICATION_IN_PROGRESS;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        bvdz bvdzVar = VERIFICATION_UNVERIFIED;
        ekhx.r(VERIFICATION_IN_PROGRESS, bvdzVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean a() {
        return this != VERIFICATION_NA;
    }
}
