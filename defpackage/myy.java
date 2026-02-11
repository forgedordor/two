package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class myy implements myk {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected myy() {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected static int a(int i, int i2, int i3) {
        return eonc.a(((i * i2) * i3) / 1000000);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x003c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int b(int i) {
        int i2;
        if (i == 20) {
            i2 = 63750;
        } else if (i != 30) {
            switch (i) {
                case 5:
                    i2 = 80000;
                    break;
                case 6:
                    i2 = 768000;
                    break;
                case 7:
                    i2 = 192000;
                    break;
                case 8:
                    i2 = 2250000;
                    break;
                case 9:
                    i2 = 40000;
                    break;
                case 10:
                    i2 = 100000;
                    break;
                case 11:
                    i2 = 16000;
                    break;
                case 12:
                    i2 = 7000;
                    break;
                default:
                    switch (i) {
                        case 14:
                            i2 = 3062500;
                            break;
                        case 15:
                            i2 = 8000;
                            break;
                        case 16:
                            i2 = 256000;
                            break;
                        case 17:
                            i2 = 336000;
                            break;
                        case 18:
                            break;
                        default:
                            i2 = -2147483647;
                            break;
                    }
            }
        }
        mee.c(i2 != -2147483647);
        return i2;
    }
}
