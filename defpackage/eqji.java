package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class eqji {
    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: ?: TERNARY null = ((r1v0 int) != (2 int)) ? (wrap:java.lang.String:?: TERNARY null = ((r1v0 int) != (3 int)) ? (wrap:java.lang.String:?: TERNARY null = ((r1v0 int) != (4 int)) ? ("UNRECOGNIZED") : ("CMS_BOX_STATE_UPDATED")) : ("BOX_DEVICES_UPDATED")) : ("BOX_METADATA_EVENT_TYPE_UNSPECIFIED") */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static /* synthetic */ String a(int i) {
        return i != 2 ? i != 3 ? i != 4 ? "UNRECOGNIZED" : "CMS_BOX_STATE_UPDATED" : "BOX_DEVICES_UPDATED" : "BOX_METADATA_EVENT_TYPE_UNSPECIFIED";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static int b(int i) {
        if (i == 0) {
            return 2;
        }
        if (i != 1) {
            return i != 2 ? 0 : 4;
        }
        return 3;
    }
}
