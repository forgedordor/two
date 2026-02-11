package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class epik {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static int a(int i) {
        if (i != 1) {
            return i - 2;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:20:0x003e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int b(String str) {
        char c;
        switch (str.hashCode()) {
            case -2132800435:
                if (!str.equals("PENPAL_ALS_MODEL_UNSPECIFIED")) {
                    c = 65535;
                    break;
                } else {
                    c = 0;
                    break;
                }
            case 573789423:
                if (str.equals("UNRECOGNIZED")) {
                    c = 4;
                    break;
                }
                break;
            case 1073609822:
                if (str.equals("MODEL_PENPAL_PROD")) {
                    c = 3;
                    break;
                }
                break;
            case 1420093966:
                if (str.equals("MODEL_PENPAL_DEV")) {
                    c = 1;
                    break;
                }
                break;
            case 1430474003:
                if (str.equals("MODEL_PENPAL_DOGFOOD")) {
                    c = 2;
                    break;
                }
                break;
        }
        if (c == 0) {
            return 2;
        }
        if (c == 1) {
            return 3;
        }
        if (c == 2) {
            return 4;
        }
        if (c == 3) {
            return 5;
        }
        if (c == 4) {
            return 1;
        }
        throw new IllegalArgumentException();
    }
}
