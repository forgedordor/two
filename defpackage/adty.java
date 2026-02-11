package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class adty {
    public static final String[] a = {"conversations._id", "conversations.sort_timestamp", "conversation_pin.pin_status"};
    public static final ekgp b = new ekgi().c();
    public static final adtm c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        ekgi ekgiVar = new ekgi();
        ekgiVar.i("sort_timestamp", "index_null_sort_timestamp");
        ekgiVar.c();
        c = new adtm();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static dqsy a() {
        return dqru.e("$primary");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static Integer b() {
        return Integer.valueOf(a().M().a());
    }
}
