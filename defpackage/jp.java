package defpackage;

import android.content.res.Configuration;
import android.os.LocaleList;

/* compiled from: PG */
/* loaded from: classes.dex */
final class jp {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static lah a(Configuration configuration) {
        return lah.c(configuration.getLocales().toLanguageTags());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static void b(Configuration configuration, lah lahVar) {
        configuration.setLocales(LocaleList.forLanguageTags(lahVar.e()));
    }
}
