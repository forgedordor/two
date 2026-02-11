package defpackage;

/* compiled from: PG */
/* loaded from: classes7.dex */
public enum caee implements evst {
    UNSPECIFIED_FLOW(0),
    BNR_OPT_OUT(1),
    MD_OPT_OUT(2),
    BNR_AND_MD_OPT_OUT(3);

    public final int e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    caee(int i) {
        this.e = i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static caee b(int i) {
        if (i == 0) {
            return UNSPECIFIED_FLOW;
        }
        if (i == 1) {
            return BNR_OPT_OUT;
        }
        if (i == 2) {
            return MD_OPT_OUT;
        }
        if (i != 3) {
            return null;
        }
        return BNR_AND_MD_OPT_OUT;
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
