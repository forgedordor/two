package defpackage;

import android.text.TextUtils;
import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class rlf {
    private static final String b;
    private static final Map c;
    private boolean d = true;
    private Map e = c;
    public boolean a = true;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:14:0x002e  */
    static {
        String property = System.getProperty("http.agent");
        if (!TextUtils.isEmpty(property)) {
            int length = property.length();
            StringBuilder sb = new StringBuilder(property.length());
            for (int i = 0; i < length; i++) {
                char cCharAt = property.charAt(i);
                if (cCharAt <= 31) {
                    if (cCharAt == '\t') {
                        cCharAt = '\t';
                        if (cCharAt >= 127) {
                        }
                    }
                    sb.append('?');
                } else if (cCharAt >= 127) {
                    sb.append(cCharAt);
                } else {
                    sb.append('?');
                }
            }
            property = sb.toString();
        }
        b = property;
        HashMap map = new HashMap(2);
        if (!TextUtils.isEmpty(property)) {
            map.put("User-Agent", Collections.singletonList(new rlg(property)));
        }
        c = DesugarCollections.unmodifiableMap(map);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final rlh a() {
        this.d = true;
        return new rlh(this.e);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b() {
        if (this.d) {
            this.d = false;
            HashMap map = new HashMap(this.e.size());
            for (Map.Entry entry : this.e.entrySet()) {
                map.put((String) entry.getKey(), new ArrayList((Collection) entry.getValue()));
            }
            this.e = map;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final List c() {
        List list = (List) this.e.get("Authorization");
        if (list != null) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        this.e.put("Authorization", arrayList);
        return arrayList;
    }
}
