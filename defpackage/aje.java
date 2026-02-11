package defpackage;

import android.app.appsearch.SearchSpec;
import java.util.List;
import java.util.Map;

/* compiled from: PG */
/* loaded from: classes.dex */
final class aje {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static void a(SearchSpec.Builder builder, Map<String, List<String>> map) {
        for (Map.Entry<String, List<String>> entry : map.entrySet()) {
            builder.addFilterProperties(entry.getKey(), entry.getValue());
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static void b(SearchSpec.Builder builder, agu aguVar) {
        if (aguVar.e()) {
            builder.setListFilterHasPropertyFunctionEnabled(true);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static void c(SearchSpec.Builder builder, String str) {
        builder.setSearchSourceLogTag(str);
    }
}
