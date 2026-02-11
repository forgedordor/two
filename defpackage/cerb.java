package defpackage;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class cerb {
    public static final cczi a = cdag.g(cdag.b, "tachyon_cms_environment", "prod");
    public static final ekrg b = ekrg.c("com/google/android/apps/messaging/shared/net/common/tachyontiktokgrpc/TachyonGrpcModule");

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0033  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String a() {
        char c;
        if (!cqbe.e()) {
            return "instantmessaging-pa-us.googleapis.com";
        }
        String str = (String) a.e();
        int iHashCode = str.hashCode();
        if (iHashCode != -1897523141) {
            c = (iHashCode == 1439571273 && str.equals("autopush")) ? (char) 0 : (char) 65535;
        } else if (str.equals("staging")) {
            c = 1;
        }
        return c != 0 ? c != 1 ? "instantmessaging-pa-us.googleapis.com" : "instantmessaging-staging-rcs-us-pa.sandbox.googleapis.com" : "instantmessaging-autopush-rcs-pa.sandbox.googleapis.com";
    }
}
