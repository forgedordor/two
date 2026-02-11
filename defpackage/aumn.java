package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
public enum aumn implements evst {
    UNSPECIFIED_STAGE(0),
    BACKUP_KEY(1),
    ENCRYPTION_KEYS(2),
    PARTICIPANTS(3),
    CONVERSATIONS(4),
    MESSAGES(5);

    public final int g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    aumn(int i) {
        this.g = i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static aumn b(int i) {
        if (i == 0) {
            return UNSPECIFIED_STAGE;
        }
        if (i == 1) {
            return BACKUP_KEY;
        }
        if (i == 2) {
            return ENCRYPTION_KEYS;
        }
        if (i == 3) {
            return PARTICIPANTS;
        }
        if (i == 4) {
            return CONVERSATIONS;
        }
        if (i != 5) {
            return null;
        }
        return MESSAGES;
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
