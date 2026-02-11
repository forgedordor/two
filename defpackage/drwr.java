package defpackage;

import android.content.res.Resources;
import j$.util.concurrent.ConcurrentHashMap;
import j$.util.concurrent.ConcurrentMap;
import j$.util.function.Function$CC;
import java.util.function.Function;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class drwr {
    public final Resources a;
    private final ConcurrentHashMap b = new ConcurrentHashMap();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public drwr(Resources resources) {
        this.a = resources;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String a(int i) {
        try {
            ConcurrentHashMap concurrentHashMap = this.b;
            Integer numValueOf = Integer.valueOf(i);
            final Resources resources = this.a;
            resources.getClass();
            return (String) ConcurrentMap.EL.computeIfAbsent(concurrentHashMap, numValueOf, new Function() { // from class: drwq
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                /* renamed from: andThen */
                public final /* synthetic */ Function mo536andThen(Function function) {
                    return Function$CC.$default$andThen(this, function);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    return resources.getString(((Integer) obj).intValue());
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Function compose(Function function) {
                    return Function$CC.$default$compose(this, function);
                }
            });
        } catch (Resources.NotFoundException | NullPointerException e) {
            ((eksl) ((eksl) ((eksl) drua.a.i()).g(e)).h("com/google/android/libraries/inputmethod/preferences/PreferenceKeyCache", "get", 37, "PreferenceKeyCache.java")).r("Failed to get key name from id %d: ", i);
            return "";
        }
    }
}
