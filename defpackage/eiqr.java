package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
public enum eiqr {
    NEXT_FIELD("NextField"),
    PREVIOUS_FIELD("PreviousField"),
    EDIT("Edit"),
    SAVE("Save"),
    SAVE_AND_CLOSE("SaveAndClose"),
    SEND("Send"),
    UNDO("Undo"),
    REDO("Redo"),
    GO_BACK("GoBack"),
    CLEAR_ALL("ClearAll");

    private final String l;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    eiqr(String str) {
        this.l = str;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Enum
    public final String toString() {
        return this.l;
    }
}
