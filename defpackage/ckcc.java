package defpackage;

/* compiled from: PG */
/* loaded from: classes8.dex */
public enum ckcc implements evst {
    PER_SIM_TOGGLE_STATE_UNSPECIFIED(0),
    PER_SIM_TOGGLE_STATE_ENABLED(1),
    PER_SIM_TOGGLE_STATE_DISABLED(2),
    PER_SIM_TOGGLE_STATE_AUTOMATICALLY_DISABLED(3),
    PER_SIM_TOGGLE_STATE_PROVISIONING_RULE_DISABLED(4);

    public static final evsu f = new evsu() { // from class: ckca
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // defpackage.evsu
        public final /* synthetic */ evst a(int i) {
            return ckcc.b(i);
        }
    };
    public final int g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    ckcc(int i) {
        this.g = i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static ckcc b(int i) {
        if (i == 0) {
            return PER_SIM_TOGGLE_STATE_UNSPECIFIED;
        }
        if (i == 1) {
            return PER_SIM_TOGGLE_STATE_ENABLED;
        }
        if (i == 2) {
            return PER_SIM_TOGGLE_STATE_DISABLED;
        }
        if (i == 3) {
            return PER_SIM_TOGGLE_STATE_AUTOMATICALLY_DISABLED;
        }
        if (i != 4) {
            return null;
        }
        return PER_SIM_TOGGLE_STATE_PROVISIONING_RULE_DISABLED;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.evst
    public final int a() {
        return this.g;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.g);
    }
}
