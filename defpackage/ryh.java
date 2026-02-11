package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class ryh {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int a(String str) {
        char c;
        int iHashCode = str.hashCode();
        if (iHashCode != -678927291) {
            if (iHashCode != 3178) {
                if (iHashCode != 3240) {
                    if (iHashCode != 3251) {
                        if (iHashCode != 3365) {
                            if (iHashCode != 3488) {
                                if (iHashCode != 3571) {
                                    if (iHashCode != 3588) {
                                        c = (iHashCode == 3592 && str.equals("px")) ? (char) 0 : (char) 65535;
                                    } else if (str.equals("pt")) {
                                        c = 6;
                                    }
                                } else if (str.equals("pc")) {
                                    c = 7;
                                }
                            } else if (str.equals("mm")) {
                                c = 5;
                            }
                        } else if (str.equals("in")) {
                            c = 3;
                        }
                    } else if (str.equals("ex")) {
                        c = 2;
                    }
                } else if (str.equals("em")) {
                    c = 1;
                }
            } else if (str.equals("cm")) {
                c = 4;
            }
        } else if (str.equals("percent")) {
            c = '\b';
        }
        switch (c) {
            case 0:
                return 1;
            case 1:
                return 2;
            case 2:
                return 3;
            case 3:
                return 4;
            case 4:
                return 5;
            case 5:
                return 6;
            case 6:
                return 7;
            case 7:
                return 8;
            case '\b':
                return 9;
            default:
                throw new IllegalArgumentException();
        }
    }
}
