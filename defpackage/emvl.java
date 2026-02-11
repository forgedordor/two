package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
public enum emvl implements evst {
    UNKNOWN(0),
    TOO_MANY_PARTICIPANTS_IN_ONE_ON_ONE_CONVERSATION(1),
    RCS_GROUP_ID_UPDATED(2),
    NEW_CONVERSATION_WITH_EXISTING_RCS_GROUP_ID(3),
    NEW_CONVERSATION_CREATED(4),
    CONVERSATION_FORKING(5),
    MIXED_UP_PARTICIPANT(6);

    public final int h;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    emvl(int i2) {
        this.h = i2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.evst
    public final int a() {
        return this.h;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.h);
    }
}
