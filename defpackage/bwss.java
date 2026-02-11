package defpackage;

import com.google.android.apps.messaging.shared.datamodel.data.common.MessageCoreData;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PG */
/* loaded from: classes7.dex */
public final class bwss {
    public static final bwss a;
    public static final bwss b;
    public static final bwss c;
    private static final /* synthetic */ bwss[] d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        bwss bwssVar = new bwss("ONE_ON_ONE_TEXT", 0);
        a = bwssVar;
        bwss bwssVar2 = new bwss("ONE_ON_ONE_RCS", 1);
        b = bwssVar2;
        bwss bwssVar3 = new bwss("ONE_ON_ONE_E2EE", 2);
        c = bwssVar3;
        bwss[] bwssVarArr = {bwssVar, bwssVar2, bwssVar3};
        d = bwssVarArr;
        fczb.a(bwssVarArr);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private bwss(String str, int i) {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final bwss a(MessageCoreData messageCoreData) {
        messageCoreData.getClass();
        return (messageCoreData.cX() && messageCoreData.cB()) ? c : messageCoreData.cX() ? b : a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:10:0x001b  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final bwss b(int i) {
        if (i != 219) {
            switch (i) {
                case 214:
                    return a;
                case 215:
                    return b;
                case 216:
                    break;
                default:
                    switch (i) {
                        case 235:
                        case 237:
                            break;
                        case 236:
                            break;
                        case 238:
                            break;
                        default:
                            throw new IllegalArgumentException(a.e(i, "Unsupported status(", ")"));
                    }
            }
        }
        return c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static bwss[] values() {
        return (bwss[]) d.clone();
    }
}
