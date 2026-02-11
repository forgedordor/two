package defpackage;

import java.util.Locale;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class zqa {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00cd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final int a(String str) {
        try {
            String upperCase = str.toUpperCase(Locale.ROOT);
            upperCase.getClass();
            switch (upperCase) {
                case "SCREEN_EFFECTS_UNKNOWN":
                    return 1;
                case "SCREEN_EFFECTS_FIREWORKS":
                    return 2;
                case "SCREEN_EFFECTS_FALL":
                    return 3;
                case "SCREEN_EFFECTS_WINTER":
                    return 4;
                case "SCREEN_EFFECTS_SPRING":
                    return 5;
                case "SCREEN_EFFECTS_SUMMER":
                    return 6;
                case "SCREEN_EFFECTS_CELEBRATE":
                    return 7;
                case "SCREEN_EFFECTS_GOODMORNING":
                    return 8;
                case "SCREEN_EFFECTS_ANGER":
                    return 10;
                case "SCREEN_EFFECTS_LAUGH":
                    return 11;
                case "SCREEN_EFFECTS_LOVE":
                    return 12;
                case "SCREEN_EFFECTS_SURPRISE":
                    return 13;
                case "SCREEN_EFFECTS_SAD":
                    return 16;
                case "SCREEN_EFFECTS_OLYMPICS":
                    return 18;
                case "SCREEN_EFFECTS_GOODNIGHT":
                    return 21;
                case "SCREEN_EFFECTS_THANKSGIVING":
                    return 22;
                default:
                    throw new IllegalArgumentException();
            }
        } catch (Exception unused) {
            return 1;
        }
    }
}
