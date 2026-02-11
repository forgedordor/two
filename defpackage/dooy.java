package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public enum dooy implements evst {
    NOT_INSTALLED(0),
    SERVICE_NOT_AVAILABLE(1),
    ACCOUNT_NOT_SIGNED_IN(2),
    ONBOARDING_INCOMPLETE(3);

    public final int e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    dooy(int i) {
        this.e = i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.evst
    public final int a() {
        return this.e;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.e);
    }
}
