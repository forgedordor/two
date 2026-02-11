package defpackage;

import android.text.TextUtils;
import com.google.android.ims.rcsservice.chatsession.message.ConversationSuggestion;

/* compiled from: PG */
/* loaded from: classes.dex */
final class nwp {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private nwp(int i, int i2, int i3, int i4, int i5, int i6) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = i5;
        this.f = i6;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0067  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static nwp a(String str) {
        char c;
        mee.a(str.startsWith("Format:"));
        String[] strArrSplit = TextUtils.split(str.substring(7), ",");
        int i = 0;
        int i2 = -1;
        int i3 = -1;
        int i4 = -1;
        int i5 = -1;
        int i6 = -1;
        while (true) {
            int length = strArrSplit.length;
            if (i >= length) {
                if (i3 == -1 || i4 == -1 || i6 == -1) {
                    return null;
                }
                return new nwp(i2, i3, i4, i5, i6, length);
            }
            String strC = ejuf.c(strArrSplit[i].trim());
            switch (strC.hashCode()) {
                case 100571:
                    if (!strC.equals(ConversationSuggestion.SUGGESTION_PROPERTY_CALENDAR_END_TIME)) {
                        c = 65535;
                        break;
                    } else {
                        c = 2;
                        break;
                    }
                case 3556653:
                    if (strC.equals(ConversationSuggestion.SUGGESTION_PROPERTY_TEXT)) {
                        c = 4;
                        break;
                    }
                    break;
                case 102749521:
                    if (strC.equals("layer")) {
                        c = 0;
                        break;
                    }
                    break;
                case 109757538:
                    if (strC.equals(ConversationSuggestion.SUGGESTION_PROPERTY_CALENDAR_START_TIME)) {
                        c = 1;
                        break;
                    }
                    break;
                case 109780401:
                    if (strC.equals("style")) {
                        c = 3;
                        break;
                    }
                    break;
            }
            if (c == 0) {
                i2 = i;
            } else if (c == 1) {
                i3 = i;
            } else if (c == 2) {
                i4 = i;
            } else if (c == 3) {
                i5 = i;
            } else if (c == 4) {
                i6 = i;
            }
            i++;
        }
    }
}
