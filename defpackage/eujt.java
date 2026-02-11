package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Locale;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class eujt implements eujf {
    private final ekgb a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public eujt(ekgb ekgbVar) {
        this.a = ekgbVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eujf
    public final ejwi a() {
        return ejud.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r1v1, resolved type: E */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.eujf
    public final String b(CharSequence charSequence) {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (true) {
            ekgb ekgbVar = this.a;
            if (i >= ((ekoe) ekgbVar).c) {
                return TextUtils.join(",", arrayList);
            }
            arrayList.add(((Locale) ekgbVar.get(i)).getLanguage());
            i++;
        }
    }
}
