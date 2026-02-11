package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Base64;
import java.io.IOException;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class duuj {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static SharedPreferences a(Context context, String str, ejwi ejwiVar) {
        return context.getSharedPreferences(d(str, ejwiVar), 0);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Type inference failed for: r1v4, types: [evuh, java.lang.Object] */
    public static evuh b(String str, evuo evuoVar) throws evtj {
        try {
            byte[] bArrDecode = Base64.decode(str, 3);
            evrr evrrVar = evrr.a;
            evuq evuqVar = evuq.a;
            return evuoVar.l(bArrDecode, evrr.a);
        } catch (IllegalArgumentException e) {
            throw new evtj("Unable to decode to byte array", new IOException(e));
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static evuh c(SharedPreferences sharedPreferences, String str, evuo evuoVar) {
        String string = sharedPreferences.getString(str, null);
        if (string == null) {
            return null;
        }
        try {
            return b(string, evuoVar);
        } catch (evtj unused) {
            return null;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static String d(String str, ejwi ejwiVar) {
        return (ejwiVar == null || !ejwiVar.g()) ? str : str.concat((String) ejwiVar.c());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static String e(evuh evuhVar) {
        return Base64.encodeToString(evuhVar.toByteArray(), 3);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void f(SharedPreferences.Editor editor, String str) {
        editor.remove(str);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void g(SharedPreferences.Editor editor, String str, evuh evuhVar) {
        editor.putString(str, e(evuhVar));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static boolean h(SharedPreferences sharedPreferences, String str) {
        return sharedPreferences.edit().remove(str).commit();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static boolean i(SharedPreferences sharedPreferences, String str, evuh evuhVar) {
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        g(editorEdit, str, evuhVar);
        return editorEdit.commit();
    }
}
