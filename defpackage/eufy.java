package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class eufy {
    public static final /* synthetic */ int a = 0;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        Pattern.compile("^[^|]*\\|([^|]*)\\|[^|]*$");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r1v4, resolved type: E */
    /* JADX WARN: Multi-variable type inference failed */
    public static String a(int i, List list) {
        list.getClass();
        ArrayList arrayList = new ArrayList();
        ekqh it = ((ekgb) list).iterator();
        while (it.hasNext()) {
            arrayList.add((String) ((ejwi) it.next()).b(new ejvr() { // from class: eufw
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.ejvr
                public final Object apply(Object obj) {
                    return ((eufx) obj).a;
                }
            }).e(""));
        }
        return String.format(Locale.US, "%s|%s|%d", "androidtc", new ejwc(";").b(arrayList), Integer.valueOf(i));
    }
}
