package defpackage;

import android.content.Context;
import android.provider.Settings;
import android.text.TextUtils;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class aiuw {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0085  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int a(Context context) {
        String string = Settings.Secure.getString(context.getContentResolver(), "default_input_method");
        char c = 1;
        if (TextUtils.isEmpty(string)) {
            return 1;
        }
        if (string.startsWith("com.google.android.inputmethod.latin")) {
            return 3;
        }
        switch (string.hashCode()) {
            case -1805168051:
                if (!string.equals("com.google.android.googlequicksearchbox/com.google.android.voicesearch.ime.VoiceInputMethodService")) {
                    c = 65535;
                    break;
                } else {
                    c = 4;
                    break;
                }
            case -1376502153:
                if (string.equals("panda.keyboard.emoji.theme/com.android.inputmethod.latin.LatinIME")) {
                    c = 7;
                    break;
                }
                break;
            case -1200358650:
                if (string.equals("com.google.android.inputmethod.pinyin/.PinyinIME")) {
                    c = 3;
                    break;
                }
                break;
            case -158919340:
                if (string.equals("com.jb.emoji.gokeyboard/com.jb.gokeyboard.GoKeyboard")) {
                    c = 6;
                    break;
                }
                break;
            case -142100592:
                if (string.equals("com.google.android.inputmethod.korean/.KoreanIme")) {
                    c = 0;
                    break;
                }
                break;
            case 170093862:
                if (string.equals("com.cootek.smartinputv5/com.cootek.smartinput5.TouchPalIME")) {
                    c = '\b';
                    break;
                }
                break;
            case 617167760:
                if (!string.equals("com.google.android.inputmethod.japanese/.MozcService")) {
                }
                break;
            case 833628043:
                if (string.equals("com.touchtype.swiftkey/com.touchtype.KeyboardService")) {
                    c = 5;
                    break;
                }
                break;
            case 961426403:
                if (string.equals("com.google.android.apps.inputmethod.hindi/.HindiInputMethodService")) {
                    c = 2;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                return 6;
            case 1:
                return 5;
            case 2:
                return 4;
            case 3:
                return 7;
            case 4:
                return 8;
            case 5:
                return 9;
            case 6:
                return 10;
            case 7:
                return 12;
            case '\b':
                return 11;
            default:
                return 2;
        }
    }
}
