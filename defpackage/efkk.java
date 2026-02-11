package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
public enum efkk {
    UNKNOWN("unknown", new String[0]),
    DELIVERY("delivered", "delivered", "failed", "forbidden", "error"),
    DISPLAY("displayed", "displayed", "forbidden", "error"),
    PROCESSING("processed", "processed", "stored", "forbidden", "error"),
    INTERWORKING("legacy-sms", "legacy-sms", "legacy-mms");

    public final String f;
    public final ekgb g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    efkk(String str, String... strArr) {
        this.f = str;
        this.g = ekgb.p(strArr);
    }
}
